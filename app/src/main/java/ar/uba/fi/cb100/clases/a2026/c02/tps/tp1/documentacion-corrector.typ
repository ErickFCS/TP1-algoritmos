#set page(paper: "a4", margin: 1in,
  header: context [
    #text(size: 8.5pt, weight: "bold")[TP1 · CRITERIOS DE LECTURA]
    #h(1fr)
    #text(size: 8.5pt)[Estructura del proyecto]
  ],
  footer: context [
    #line(length: 100%, stroke: 0.5pt + black)
    #v(4pt)
    #align(center)[#text(size: 8.5pt)[#counter(page).display()]]
  ])
#set text(font: "Libertinus Serif", size: 9pt, fill: black)
#set par(justify: true, leading: 0.3em)
#show heading.where(level: 1): set text(size: 13pt, weight: "bold")
#show heading.where(level: 2): set text(size: 11pt, weight: "bold")
#show raw: set text(font: "DejaVu Sans Mono", size: 7.5pt)

#align(center + horizon)[
  #v(1fr)
  #line(length: 72%, stroke: 1.5pt + black)
  #v(1.2em)
  #text(size: 25pt, weight: "bold")[Registro de préstamos]
  #v(0.5em)
  #text(size: 15pt)[Criterios de lectura del proyecto]
  #v(1.4em)
  #text(size: 10pt, tracking: 1pt)[DOCUMENTACIÓN PARA EVALUACIÓN]
  #v(1.5em)
  #line(length: 42%, stroke: 0.7pt + black)
  #v(1fr)
]

#pagebreak()
= Visión general

El módulo implementa un flujo completo: lectura tolerante a errores,
validación, almacenamiento, agregación y exportación. La estructura no es
accidental; cada decisión deja visible un concepto del problema y permite
evaluarlo de forma aislada.

== Modelo de dominio

`Prestamo` es un `record` porque representa un valor inmutable. El constructor
compacto impide que exista un préstamo con retiro ausente, padrón no positivo,
datos textuales vacíos o devolución anterior al retiro. Las operaciones
`vencimiento`, `diasDeAtraso` y `multa` encapsulan las reglas temporales y
económicas, incluyendo el límite de \$3000 por préstamo.

`FilaDeSocio` y `FilaDeTitulo` son valores de salida comparables. Sus
comparadores expresan directamente los desempates: multa o cantidad
descendente, y luego nombre o título alfabético.

== TDA y representación

`RegistroDePrestamos` expone el contrato sin revelar almacenamiento.
`RegistroSobreArreglo` mantiene un arreglo interno con capacidad inicial 8 y
lo duplica cuando se llena. El tope lógico se conserva separado de la
capacidad, por lo que `cantidad()` no depende del espacio reservado.

La implementación evita `ArrayList`, mapas, conjuntos y streams. Las consultas
`padrones`, `prestamosDe` y `titulosMasPedidos` construyen arreglos auxiliares,
eliminan repetidos por búsqueda lineal y ordenan con `Arrays.sort`. Esto hace
observable el manejo de arreglos dinámicos solicitado por el ejercicio.

= Entrada, errores y salida

`LectorDePrestamos.cargar` usa `Files.readAllLines`, conserva el número real de
línea y separa con `split(";", -1)` para no perder una devolución vacía.
Ignora comentarios y blancos, pero descarta cada dato inválido sin abortar la
carga. `ResultadoDeCarga` reúne el registro parcial, los mensajes y el total
de líneas de datos; por lo tanto, el diagnóstico está separado del resultado
válido.

`Reporteador.porSocio` agrupa por padrón, suma días y multas, determina el
estado y ordena las filas. `ExportadorDeReporte` representa la variación de
formato: `ExportadorTxt` produce un informe legible con totales y
`ExportadorCsv` produce campos separados por `;`, adecuados para planillas.

== Decisiones relevantes

- La fecha de corte solo afecta préstamos pendientes; los devueltos se
  calculan contra su fecha de devolución.
- Los días negativos se acotan a cero, evitando multas artificiales.
- Las excepciones de validación se convierten en mensajes asociados a líneas,
  de modo que un error local no pierde el resto del archivo.
- `Tp1` conoce la entrada y el exportador elegido, pero el cálculo se delega
  a `Reporteador` y el formato a la interfaz de exportación.

= Diferencias respecto del enunciado

La implementación conserva el contrato principal, pero agrega algunas decisiones
que conviene distinguir de lo estrictamente solicitado:

- `ExportadorDeReporte` incorpora una sobrecarga
  `exportar(filas, ranking, destino)`. Esto permite que un exportador reciba
  en una misma operación el resumen de socios y el ranking de títulos. El
  exportador de texto agrega las líneas recibidas; el CSV acepta la misma
  operación, pero actualmente delega en la variante que exporta únicamente
  las filas.
- `Tp1` mantiene un `ExportadorDeReporte` concreto configurado como
  `ExportadorTxt` y llama a la sobrecarga simple. Por eso la ejecución estándar
  genera el resumen de multas, pero no agrega automáticamente el ranking ni
  una línea de fecha de corte al archivo.
- El código usa `./gradlew :app:run` desde la raíz y configura el directorio de
  trabajo en la raíz del proyecto. Esto hace explícita la diferencia entre la
  ruta relativa del archivo de datos y el directorio desde el que Gradle
  ejecuta la aplicación.
- Los mensajes de error implementados pueden diferir literalmente de los
  ejemplos del enunciado, pero conservan la información esencial: número de
  línea, motivo y continuidad de la carga.
- Además de las validaciones del modelo, `FilaDeSocio` y `FilaDeTitulo`
  validan sus propios valores de salida. `Reporteador` rechaza registro o
  fecha de corte nulos mediante `Objects.requireNonNull`.

Estas diferencias no cambian el flujo central; hacen explícitos puntos de
extensión y responsabilidades que en el enunciado aparecen como sugerencias o
como salida esperada.

= Pruebas automatizadas

Las pruebas están en
`app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/` y se ejecutan
desde la raíz del proyecto con:

```bash
./gradlew :app:test
```

El enunciado pedía como mínimo 12 pruebas sobre `Prestamo`,
`RegistroSobreArreglo`, `LectorDePrestamos` y `ExportadorCsv`. La implementación
supera ese mínimo: actualmente contiene 33 métodos anotados con `@Test`,
distribuidos en diez clases:
`PrestamoTest`, `RegistroSobreArregloTest`, `LectorDePrestamosTest`,
`ReporteadorTest`, `ExportadorTxtTest`, `ExportadorCsvTest`, `Tp1Test`,
`FilaDeSocioTest`, `FilaDeTituloTest` y `LineaInvalidaExceptionTest`.

La cobertura efectivamente realizada incluye:

- invariantes, vencimiento, atraso, préstamos pendientes, multa cero y tope
  de \$3000;
- inserción, acceso, índices inválidos, crecimiento del arreglo, padrones sin
  repetición, búsquedas vacías y ranking con desempate alfabético;
- lectura del archivo de ejemplo, verificación de sus 22 líneas de datos,
  18 registros válidos y 4 errores, rutas inexistentes y reinicio del estado
  entre cargas;
- ordenamiento y agregación por socio, estados, ranking de títulos y
  validación de las filas de salida;
- contenido de los reportes TXT y CSV, extensión declarada y reutilización
  de un exportador sin duplicar contenido;
- propagación de errores de `Tp1` para rutas y fechas inválidas, y conservación
  del número y motivo en `LineaInvalidaException`.

Respecto de lo esperado, el crecimiento se prueba con 9 préstamos, suficiente
para superar la capacidad inicial de 8, en lugar de los 20 sugeridos como
ejemplo en el enunciado. La prueba CSV compara el archivo completo con el
contenido esperado; la prueba TXT verifica campos y totales relevantes, no una
igualdad textual completa. Además, se probaron componentes que el enunciado no
enumeraba como requisito independiente, como los records de salida, la
excepción propia y la integración de `Tp1`.

= Puntos de comprobación

Una evaluación funcional debería comprobar: crecimiento más allá de ocho
elementos, padrones sin repetición y en orden de aparición, ranking con
desempate alfabético, devoluciones pendientes, tope de multa, cuatro clases de
errores de entrada y contenido estable de los exportadores. La ejecución con
los datos de ejemplo debe informar 22 líneas de datos, 18 válidas y 4
descartadas.
