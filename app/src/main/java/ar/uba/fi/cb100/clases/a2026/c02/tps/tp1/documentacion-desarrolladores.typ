#set page(
  paper: "a4",
  margin: (top: 2.2cm, bottom: 2cm, left: 2.3cm, right: 2.3cm),
  header: context [
    #text(size: 8.5pt, weight: "bold")[TP1 · DOCUMENTACIÓN TÉCNICA]
    #h(1fr)
    #text(size: 8.5pt)[Módulo de préstamos]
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
  #text(size: 15pt)[Guía para desarrolladores]
  #v(1.4em)
  #text(size: 10pt, tracking: 1pt)[MÓDULO `tp1`]
  #v(1.5em)
  #line(length: 42%, stroke: 0.7pt + black)
  #v(1fr)
]

#pagebreak()
= Alcance y entrada

El módulo está en el paquete
`ar.uba.fi.cb100.clases.a2026.c02.tps.tp1`. Su punto de entrada es `Tp1` y
su flujo principal es:

```text
archivo → LectorDePrestamos → RegistroDePrestamos
        → Reporteador → ExportadorDeReporte
```

La ejecución habitual se inicia desde la raíz:

```bash
./gradlew :app:run
./gradlew :app:run --args="ruta/prestamos.csv 2026-06-01"
```

`app/build.gradle` configura la raíz del repositorio como directorio de
trabajo. La ruta por defecto y la fecha por defecto (`2026-05-04`) están
declaradas en `Tp1`.

= Modelo de dominio

`Prestamo` es un `record` inmutable. Su constructor compacto concentra las
invariantes: retiro no nulo, padrón positivo, textos no vacíos y devolución no
anterior al retiro. La devolución nula representa un préstamo pendiente.

Sus operaciones encapsulan las reglas de negocio:

- `vencimiento()` suma 14 días al retiro;
- `diasDeAtraso(corte)` usa la devolución o la fecha de corte y nunca devuelve
  un número negativo;
- `multa(corte)` aplica \$150 por día y un tope de \$3000.

`FilaDeSocio` y `FilaDeTitulo` son records de salida con validación propia.
Ambos implementan `Comparable`: socios por multa descendente y nombre; títulos
por cantidad descendente y título alfabético.

= TDA y almacenamiento

`RegistroDePrestamos` define el contrato sin exponer la representación:

```java
void registrar(Prestamo p);
int cantidad();
Prestamo obtener(int i);
int[] padrones();
Prestamo[] prestamosDe(int padron);
String[] titulosMasPedidos(int n);
```

`RegistroSobreArreglo` implementa el contrato mediante un arreglo redimensionable
con capacidad inicial de 8. Cuando se llena, duplica su capacidad con
`Arrays.copyOf`; `tope_prestamos` representa la cantidad usada y no la
capacidad reservada.

Las consultas devuelven arreglos nuevos. `padrones()` elimina repetidos y
conserva el orden de aparición. `prestamosDe` devuelve un arreglo vacío si no
encuentra el padrón. El ranking limita el resultado a `min(n, títulos
disponibles)` y rechaza cantidades negativas.

La implementación no usa colecciones ni streams, de acuerdo con las
restricciones del trabajo.

= Lectura y manejo de errores

`LectorDePrestamos.cargar` lee todas las líneas con `Files.readAllLines`.
Ignora blancos y comentarios, cuenta las líneas de datos y separa cada
registro con `split(";", -1)` para conservar una devolución vacía.

Cada error de una línea se convierte en `LineaInvalidaException`, que conserva
el número real de línea y el motivo. El lector captura esa excepción, la
acumula en un arreglo redimensionable y continúa. Al finalizar devuelve:

```java
new ResultadoDeCarga(registro, errores, lineasDeDatos)
```

El estado interno del lector se reinicia al comenzar cada carga. Un error de
archivo, como una ruta inexistente, se propaga como `IOException` y no se
confunde con un dato inválido.

= Reporte y exportación

`Reporteador.porSocio` obtiene los padrones, agrupa sus préstamos, suma días de
atraso y multas, calcula el estado y ordena las filas. `Reporteador.ranking`
delegará en `RegistroDePrestamos.titulosMasPedidos`.

`ExportadorDeReporte` desacopla el formato:

```java
void exportar(FilaDeSocio[] filas, Path destino) throws IOException;
void exportar(FilaDeSocio[] filas, String[] ranking, Path destino)
        throws IOException;
String extension();
```

Implementaciones disponibles:

- `ExportadorTxt`: reporte legible con encabezado, filas y totales; la
  sobrecarga con ranking agrega las entradas recibidas.
- `ExportadorCsv`: encabezado y filas separadas por `;`; la sobrecarga con
  ranking conserva únicamente el resumen tabular.
- `ExportadorXlsx`: planilla `Multas` mediante Apache POI; la sobrecarga con
  ranking conserva únicamente el resumen tabular.

`Tp1` selecciona actualmente `ExportadorTxt` y llama a la sobrecarga sin
ranking, por lo que la ejecución estándar no agrega el ranking al archivo.

= Contratos de error

- `Prestamo`, `FilaDeSocio` y `FilaDeTitulo` rechazan valores imposibles con
  `IllegalArgumentException`.
- `RegistroSobreArreglo` rechaza préstamos nulos, índices inválidos y un
  límite de ranking negativo.
- `Reporteador` rechaza un registro o una fecha de corte nulos mediante
  `Objects.requireNonNull`.
- `Tp1` transforma una ruta sintácticamente inválida o una fecha mal formada
  en `RuntimeException` con un mensaje específico.
- Las operaciones de archivo propagan `IOException`.

= Pautas para extender

Mantener separadas validación, almacenamiento, cálculo y presentación. Las
nuevas reglas de negocio deben agregarse en el modelo y no duplicarse en los
exportadores. Las nuevas salidas deben implementar `ExportadorDeReporte` y
declarar su extensión.

Al cambiar la lectura, conservar el número físico de línea, el separador `;` y
el `-1` de `split`. Al cambiar el almacenamiento, conservar la diferencia entre
cantidad lógica y capacidad física. Evitar colecciones, streams y valores
silenciosos ante errores.

= Pruebas y comandos

Las pruebas están en
`app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/`. Para ejecutar
todo el módulo:

```bash
./gradlew :app:test
```

Para ejecutar una clase:

```bash
./gradlew :app:test --tests "*PrestamoTest"
```

La suite cubre el modelo, el crecimiento del arreglo, consultas por padrón,
ranking, carga del archivo de ejemplo, reportes, exportadores, integración de
`Tp1` y conservación del número de línea en los errores.
