#set page(
  paper: "a4",
  margin: (top: 2.2cm, bottom: 2cm, left: 2.3cm, right: 2.3cm),
  header: context [
    #text(size: 8.5pt, weight: "bold")[TP1 · CRITERIOS DE LECTURA]
    #h(1fr)
    #text(size: 8.5pt)[Guía para evaluación]
  ],
  footer: context [
    #line(length: 100%, stroke: 0.5pt + luma(55%))
    #v(4pt)
    #align(center)[#text(size: 8.5pt)[#counter(page).display()]]
  ],
)
#set text(font: "Libertinus Serif", size: 9.5pt, fill: black)
#set par(justify: true, leading: 0.42em)
#show heading.where(level: 1): set text(size: 15pt, weight: "bold")
#show heading.where(level: 2): set text(size: 11.5pt, weight: "bold")
#show raw: set text(font: "DejaVu Sans Mono", size: 7.6pt)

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
= Objetivo de la revisión

El proyecto implementa un flujo completo de lectura, validación,
almacenamiento, agregación y exportación sin ocultar las decisiones centrales
del ejercicio. Esta guía permite contrastar el código con sus contratos y con
las pruebas, distinguiendo el requisito funcional de las extensiones.

= Recorrido funcional

```text
entrada de texto
  → LectorDePrestamos
  → ResultadoDeCarga
  → RegistroDePrestamos
  → Reporteador
  → ExportadorDeReporte
```

La ejecución estándar de `Tp1`:

1. toma la ruta y la fecha de corte, o sus valores por defecto;
2. carga el archivo y conserva los errores por línea;
3. informa líneas de datos, válidas y descartadas;
4. agrupa los préstamos por padrón;
5. escribe `reporte.txt` con `ExportadorTxt`.

El ranking de títulos y los exportadores CSV/XLSX están disponibles como API,
pero no forman parte de la salida estándar actual de `Tp1`.

= Puntos de comprobación

== Modelo `Prestamo`

- Es un `record` inmutable.
- Rechaza retiro nulo, textos nulos o vacíos, padrón no positivo y devolución
  anterior al retiro.
- Calcula vencimiento a 14 días.
- Calcula atraso contra devolución o fecha de corte.
- Nunca produce atraso negativo.
- Aplica \$150 diarios y un máximo de \$3000 por préstamo.

== TDA y arreglo dinámico

- `RegistroDePrestamos` separa el contrato de la implementación.
- `RegistroSobreArreglo` comienza con capacidad 8 y duplica el arreglo al
  llenarse.
- `cantidad()` representa elementos usados, no capacidad.
- `padrones()` no repite valores y conserva el orden de aparición.
- `prestamosDe` devuelve un arreglo vacío si no hay coincidencias.
- `titulosMasPedidos(n)` ordena por cantidad descendente y desempata por título.
- No se usan `ArrayList`, mapas, conjuntos ni streams.

== Entrada y errores

- Se usa `Files.readAllLines`.
- Se ignoran líneas vacías y comentarios que comienzan con `#`.
- Se usa `split(";", -1)` para conservar campos vacíos al final.
- Cada error de datos se asocia con el número físico de línea.
- Una línea inválida no detiene la carga.
- Una ruta inexistente propaga `IOException`.

== Reporte y exportadores

- `Reporteador.porSocio` agrupa, suma y ordena socios por multa descendente,
  con desempate por nombre.
- `ExportadorTxt` produce encabezado, tabla, separador y totales.
- `ExportadorCsv` produce encabezado y filas con `;`.
- `ExportadorXlsx` crea la hoja `Multas` y ajusta el ancho de columnas.
- La interfaz `ExportadorDeReporte` mantiene independiente el formato del
  cálculo.

= Datos de referencia

El archivo de ejemplo se encuentra en:

```text
app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv
```

Con la fecha de corte `2026-05-04`, la carga debe tener:

- 22 líneas de datos;
- 18 registros válidos;
- 4 registros descartados.

El texto exacto de los motivos puede variar, pero debe conservarse el número
de línea y la causa. El reporte debe contener una fila por padrón y los
totales deben sumar los valores de esas filas.

= Matriz de pruebas

Las pruebas se encuentran en
`app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/`:

- `PrestamoTest`: invariantes, vencimiento, atraso, préstamos pendientes y
  tope de multa.
- `RegistroSobreArregloTest`: alta, acceso, índices inválidos, crecimiento,
  padrones, búsquedas y ranking.
- `LectorDePrestamosTest`: archivo inválido, archivo de ejemplo, errores,
  cantidad de líneas y reinicio entre cargas.
- `ReporteadorTest`: agregación, estados, orden y ranking formateado.
- `ExportadorTxtTest` y `ExportadorCsvTest`: extensión, contenido, totales y
  escritura en archivos temporales.
- `Tp1Test`: rutas y fechas inválidas, además de errores de archivo.
- `FilaDeSocioTest`, `FilaDeTituloTest` y `LineaInvalidaExceptionTest`:
  contratos de valores y conservación del número de línea.

Comandos recomendados:

```bash
./gradlew :app:test
./gradlew :app:run
./gradlew build
```

= Diferencias que no deben confundirse

El enunciado describe el comportamiento esperado y ejemplos de salida; el
código actual agrega una interfaz de exportación con sobrecarga para ranking y
una implementación XLSX opcional. Sin embargo, `Tp1` está configurado con
`ExportadorTxt` y llama a la exportación sin ranking. Por lo tanto, no debe
considerarse un defecto que la ejecución estándar no incluya el ranking, salvo
que se cambie explícitamente esa configuración.

Los mensajes de error implementados tampoco necesitan coincidir literalmente
con los del enunciado: sí deben informar la línea, el motivo y continuar el
procesamiento.
