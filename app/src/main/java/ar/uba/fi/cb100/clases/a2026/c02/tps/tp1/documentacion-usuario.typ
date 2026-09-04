#set page(paper: "a4", margin: 1in,
  header: context [
    #text(size: 8.5pt, weight: "bold")[TP1 · GUÍA DE USO]
    #h(1fr)
    #text(size: 8.5pt)[Aplicación de préstamos]
  ],
  footer: context [
    #line(length: 100%, stroke: 0.5pt + black)
    #v(4pt)
    #align(center)[#text(size: 8.5pt)[#counter(page).display()]]
  ])
#set text(font: "Libertinus Serif", size: 10pt, fill: black)
#set par(justify: true, leading: 0.52em)
#show heading.where(level: 1): set text(size: 15pt, weight: "bold")
#show heading.where(level: 2): set text(size: 12pt, weight: "bold")
#show raw: set text(font: "DejaVu Sans Mono", size: 8.5pt)

#align(center + horizon)[
  #v(1fr)
  #line(length: 72%, stroke: 1.5pt + black)
  #v(1.2em)
  #text(size: 25pt, weight: "bold")[Registro de préstamos]
  #v(0.5em)
  #text(size: 15pt)[Guía de uso]
  #v(1.4em)
  #text(size: 10pt, tracking: 1pt)[APLICACIÓN DE LÍNEA DE COMANDOS]
  #v(1.5em)
  #line(length: 42%, stroke: 0.7pt + black)
  #v(1fr)
]

#pagebreak()
= Inicio rápido

La aplicación lee un archivo de préstamos, valida cada registro, calcula el
estado de cada socio y escribe un reporte de multas. Las líneas vacías y las
que comienzan con `#` se ignoran. Los datos inválidos se informan y se
descartan sin detener el procesamiento de las demás líneas.

== Ejecución

Sin argumentos, utiliza el archivo de ejemplo y la fecha de corte configurada:

```bash
./gradlew :app:run
```

Para usar otro archivo y otra fecha:

```bash
./gradlew :app:run --args="ruta/prestamos.csv 2026-06-01"
```

El primer argumento es una ruta de archivo. El segundo es opcional y debe
tener formato ISO `AAAA-MM-DD`. Si la ruta o la fecha no son válidas, la
aplicación informa el error correspondiente.

= Archivo de entrada

Debe existir un préstamo por línea, con seis campos separados por `;`:

```text
fechaRetiro;padron;socio;isbn;titulo;fechaDevolucion
```

Ejemplo:

```text
2026-03-02;41234;Ana Gomez;9789871234567;Estructuras de Datos;2026-03-16
2026-03-11;40555;Diego Ruiz;9788478290499;El Lenguaje de Programacion C;
```

La fecha de devolución vacía significa que el préstamo sigue pendiente. El
programa valida fechas, padrón, campos obligatorios y la relación entre retiro
y devolución.

= Resultado

La consola muestra un resumen con líneas de datos, registros válidos y
descartados, seguido de los motivos y números de línea. Luego se genera
`reporte.txt` en el directorio de trabajo. Incluye, para cada socio, padrón,
nombre, cantidad de préstamos, días de atraso, multa y estado:

- `AL_DIA` cuando la multa acumulada es cero;
- `CON_DEUDA` cuando existe una multa.

El vencimiento ocurre 14 días después del retiro. La multa es de \$150 por día
de atraso y no supera \$3000 por préstamo. Para préstamos pendientes se usa la
fecha de corte; para préstamos devueltos se usa la fecha de devolución.

La biblioteca también incluye un exportador CSV y operaciones de ranking para
ser utilizadas desde código. La ejecución estándar, sin embargo, selecciona
el formato de texto y genera únicamente `reporte.txt`.

= Configuración avanzada

Los valores centrales del cálculo están declarados como constantes en
`Prestamo`: duración del préstamo, multa diaria y multa máxima. Para cambiar
las reglas, es necesario editar esos valores en el código fuente, recompilar
el proyecto y volver a ejecutar la aplicación. No forman parte de los
argumentos de la CLI estándar.

También puede cambiarse el exportador configurado en `Tp1`: la abstracción
`ExportadorDeReporte` permite reemplazar `ExportadorTxt` por `ExportadorCsv`
o por otra implementación compatible sin modificar la lectura ni el cálculo.
La variante avanzada de exportación puede recibir además un ranking de
títulos. Este ajuste requiere conocimiento de Java y del ciclo de compilación
de Gradle; la ejecución habitual no necesita realizarlo.
