#set page(paper: "a4", margin: 1in,
  header: context [
    #text(size: 8.5pt, weight: "bold")[TP1 · DOCUMENTACIÓN TÉCNICA]
    #h(1fr)
    #text(size: 8.5pt)[Módulo de préstamos]
  ],
  footer: context [
    #line(length: 100%, stroke: 0.5pt + black)
    #v(4pt)
    #align(center)[#text(size: 8.5pt)[#counter(page).display()]]
  ])
#set text(font: "Libertinus Serif", size: 8pt, fill: black)
#set par(justify: true, leading: 0.2em)
#show heading.where(level: 1): set text(size: 12pt, weight: "bold")
#show heading.where(level: 2): set text(size: 10pt, weight: "bold")
#show raw: set text(font: "DejaVu Sans Mono", size: 6.5pt)

#align(center + horizon)[
  #v(1fr)
  #line(length: 72%, stroke: 1.5pt + black)
  #v(1.2em)
  #text(size: 25pt, weight: "bold")[Registro de préstamos]
  #v(0.5em)
  #text(size: 15pt)[Guía para desarrolladores]
  #v(1.4em)
  #text(size: 10pt, tracking: 1pt)[MÓDULO `tp1`]
  #v(1.5em)
  #line(length: 42%, stroke: 0.7pt + black)
  #v(1fr)
]

#pagebreak()
= Propósito y punto de entrada

El módulo procesa un archivo de préstamos bibliotecarios, conserva los datos
válidos, informa los descartes y produce un reporte de multas por socio. La
clase ejecutable es `Tp1`; el paquete completo está en
`ar.uba.fi.cb100.clases.a2026.c02.tps.tp1`.

La ejecución normal se realiza desde la raíz del proyecto:

```bash
./gradlew :app:run
```

También puede indicarse una ruta de entrada y una fecha de corte:

```bash
./gradlew :app:run --args="ruta/prestamos.csv 2026-06-01"
```

La ruta por defecto es `datos/prestamos.csv` dentro del módulo y la fecha de
corte por defecto es `2026-05-04`. El programa escribe `reporte.txt` en el
directorio de trabajo y muestra en consola el resumen de líneas válidas,
descartadas y sus motivos.

= Capas y contratos

- `Prestamo` es un `record` inmutable. Su constructor compacto concentra las
  invariantes: fechas, padrón positivo y campos textuales no vacíos.
- `RegistroDePrestamos` define el TDA; `RegistroSobreArreglo` lo implementa con
  arreglos redimensionables, sin colecciones ni streams.
- `LectorDePrestamos` transforma líneas en valores, ignora blancos y comentarios
  y devuelve un `ResultadoDeCarga` con registro, errores y cantidad de datos.
- `Reporteador` agrupa por padrón y ordena por multa descendente y, en empate,
  por nombre. También delega el ranking de títulos al registro.
- `ExportadorDeReporte` desacopla el formato. `ExportadorTxt` es el exportador
  usado por `Tp1`; `ExportadorCsv` ofrece la variante tabular.

Para extender el módulo, conviene depender de interfaces y records, no de la
representación concreta. Por ejemplo, un nuevo exportador solo debe
implementar `extension()` y las operaciones de exportación.

= Formato de datos y extensiones

Cada registro usa seis campos separados por punto y coma:

```text
retiro;padron;socio;isbn;titulo;devolucion
```

La devolución vacía representa un préstamo pendiente. Las fechas usan
`AAAA-MM-DD`. Una línea inválida produce `LineaInvalidaException`, se registra
con su número real y no interrumpe la carga.

Las reglas de negocio están centralizadas en `Prestamo`:

- vencimiento a los 14 días;
- atraso nunca negativo;
- multa de \$150 por día, con máximo de \$3000 por préstamo;
- estado `CON_DEUDA` si la multa acumulada es positiva.

El ranking está disponible mediante `RegistroDePrestamos.titulosMasPedidos(n)`
y `Reporteador.ranking(...)`. La CLI actual no lo incorpora al archivo
generado; esa integración puede hacerse seleccionando el método de exportación
que recibe un ranking.

= Criterios para cambios

Mantener la separación entre validación, almacenamiento, cálculo y salida.
Los arreglos deben conservar un tope lógico distinto de su capacidad física y
crecer mediante copias controladas. Las nuevas reglas de negocio deben tener
una única fuente de verdad y las entradas externas deben convertirse en
errores explícitos, nunca en valores silenciosos.

Al agregar funcionalidad, preservar el contrato de las interfaces, actualizar
las pruebas del paquete y comprobar tanto la ejecución sin argumentos como la
ejecución con archivo y fecha personalizados.

= Excepciones y contratos de error

Las operaciones de archivos declaran `IOException` y dejan que el llamador
decida cómo presentar un fallo de lectura o escritura. `LectorDePrestamos`
convierte los errores de una línea en `LineaInvalidaException`, una excepción
de ejecución propia que conserva `numeroDeLinea()` y permite continuar con el
resto del archivo. El constructor de `Prestamo` y los records de salida usan
`IllegalArgumentException` para rechazar valores imposibles.

`RegistroSobreArreglo` rechaza préstamos nulos, índices fuera de rango y
rankings solicitados con cantidad negativa. `Tp1` transforma rutas inválidas y
fechas de corte mal formadas en `RuntimeException` con mensajes específicos.
Los nulos del registro y de la fecha de corte se rechazan explícitamente en
`Reporteador`; no se reemplazan por valores por defecto.

= Convenciones y puntos de extensión

El código usa nombres de clases, métodos y mensajes en español; constantes
`private static final` en mayúsculas; variables locales descriptivas, con
guiones bajos en varios acumuladores; métodos breves y responsabilidades
separadas. Los textos mostrados, formatos, nombres de archivo y valores
numéricos importantes se declaran al comienzo de cada clase, en lugar de
quedar dispersos en los algoritmos. Entre ellos están la capacidad inicial,
los seis campos esperados, los 14 días de préstamo, los \$150 diarios y el
tope de \$3000.

La abstracción de `ExportadorDeReporte` permite reemplazar directamente
`ExportadorTxt` por `ExportadorCsv` o por una implementación futura, sin
modificar el procesamiento de `Tp1`: basta cambiar la instancia configurada.
La sobrecarga que recibe un ranking también permite evolucionar la salida sin
acoplar el cálculo al formato. En la versión actual, `ExportadorTxt` incorpora
ese ranking y `ExportadorCsv` conserva una salida tabular de filas.

Errores frecuentes a considerar al modificar el módulo son perder el campo
vacío final al usar `split` sin `-1`, contar mal las líneas por ignorar
comentarios, producir atrasos negativos, olvidar el tope de multa, confundir
capacidad con cantidad usada o usar colecciones y streams, que están fuera de
las restricciones del ejercicio.

= Pruebas del módulo

Las pruebas unitarias viven en
`app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/`. Se ejecutan
desde la raíz con:

```bash
./gradlew :app:test
```

También puede ejecutarse una clase concreta:

```bash
./gradlew :app:test --tests "*PrestamoTest"
```

El enunciado exigía al menos 12 pruebas y pedía cubrir el modelo de préstamo,
el registro sobre arreglo, la carga del archivo de ejemplo y la exportación
CSV. Actualmente hay 33 métodos `@Test` en diez clases. Además de esos casos,
la suite cubre:

- `Prestamo`: invariantes, fechas, atraso de devueltos y pendientes, atraso
  cero y tope de multa;
- `RegistroSobreArreglo`: alta, cantidad, acceso, índices inválidos,
  crecimiento más allá de 8 posiciones, padrones únicos, búsquedas sin
  resultados y ranking con límite, orden y validación;
- `LectorDePrestamos`: archivo inexistente, resultado no nulo, las 22 líneas de
  datos del ejemplo, 18 registros válidos, 4 errores y cargas consecutivas
  independientes;
- `Reporteador`, `FilaDeSocio` y `FilaDeTitulo`: agregación por socio,
  estados, ordenamientos, desempates y rechazo de valores inválidos;
- `ExportadorCsv` y `ExportadorTxt`: extensión, contenido, totales,
  escritura en directorios temporales y reutilización sin duplicar el reporte;
- `Tp1` y `LineaInvalidaException`: errores de ruta o fecha y conservación
  del número de línea junto con su motivo.

Hay dos diferencias útiles frente a los ejemplos del enunciado. El caso de
crecimiento registra 9 préstamos, que ya fuerza la ampliación desde la
capacidad inicial de 8, aunque el texto sugería registrar 20. Además, la
prueba CSV compara exactamente todas las líneas generadas, mientras que la
prueba TXT comprueba encabezado, datos, totales y alineación relevante sin
acoplarse a una igualdad textual completa. La suite también verifica
funcionalidades adicionales que no estaban listadas como mínimo, como la
integración de `Tp1`, los records de salida y el reinicio del estado del
lector.
