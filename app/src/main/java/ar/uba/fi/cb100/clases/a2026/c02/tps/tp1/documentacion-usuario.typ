#set page(
  paper: "a4",
  margin: (top: 2.2cm, bottom: 2cm, left: 2.3cm, right: 2.3cm),
  header: context [
    #text(size: 8.5pt, weight: "bold")[TP1 · GUÍA DE USO]
    #h(1fr)
    #text(size: 8.5pt)[Registro de préstamos]
  ],
  footer: context [
    #line(length: 100%, stroke: 0.5pt + luma(55%))
    #v(4pt)
    #align(center)[#text(size: 8.5pt)[#counter(page).display()]]
  ],
)
#set text(font: "Libertinus Serif", size: 10.5pt, fill: black)
#set par(justify: true, leading: 0.55em)
#show heading.where(level: 1): set text(size: 16pt, weight: "bold")
#show heading.where(level: 2): set text(size: 12.5pt, weight: "bold")
#show raw: set text(font: "DejaVu Sans Mono", size: 8.7pt)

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
= Para qué sirve

La aplicación procesa un archivo de préstamos de la biblioteca. Lee cada
registro, descarta las líneas inválidas sin interrumpir la carga, calcula las
multas acumuladas por socio y genera un reporte.

Las líneas vacías y las que comienzan con `#` se ignoran. Los errores se
informan en la consola junto con el número real de línea del archivo.

= Inicio rápido

Desde la raíz del repositorio:

```bash
./gradlew :app:run
```

Sin argumentos se utiliza el archivo incluido en
`app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv`
y la fecha de corte `2026-05-04`.

Para indicar otro archivo y otra fecha:

```bash
./gradlew :app:run --args="ruta/prestamos.csv 2026-06-01"
```

El primer argumento es la ruta del archivo de entrada. El segundo es opcional y
debe usar el formato ISO `AAAA-MM-DD`. La ruta se interpreta desde la raíz del
repositorio, que es el directorio de trabajo configurado para la tarea
`run`.

= Archivo de entrada

Cada préstamo ocupa una línea con seis campos separados por `;`:

```text
fechaRetiro;padron;socio;isbn;titulo;fechaDevolucion
```

Por ejemplo:

```text
2026-03-02;41234;Ana Gomez;9789871234567;Estructuras de Datos;2026-03-16
2026-03-11;40555;Diego Ruiz;9788478290499;El Lenguaje de Programacion C;
```

Las fechas deben ser válidas y estar en formato ISO. El padrón debe ser
positivo; socio, ISBN y título no pueden estar vacíos. La devolución puede
quedar vacía para representar un préstamo pendiente, pero nunca puede ser
anterior al retiro.

El separador final vacío es significativo: una devolución pendiente debe
conservarse como el sexto campo.

= Reglas de cálculo

- El préstamo vence 14 días después del retiro.
- Los días de atraso se cuentan hasta la devolución o, si sigue pendiente,
  hasta la fecha de corte.
- Un resultado negativo se convierte en cero.
- La multa es de \$150 por día, con un máximo de \$3000 por préstamo.
- Un socio queda `CON_DEUDA` si su multa acumulada es mayor que cero; en otro
  caso queda `AL_DIA`.

= Salida

La consola muestra primero un resumen con la cantidad de líneas de datos,
registros válidos y registros descartados. Luego lista cada error con su línea.

La ejecución estándar escribe `reporte.txt` en el directorio de trabajo. El
archivo contiene una tabla de socios ordenada por multa descendente y, en caso
de empate, por nombre. Incluye padrón, socio, cantidad de préstamos, días de
atraso, multa y estado.

La aplicación también ofrece exportadores CSV y XLSX para ser usados desde
código. No se seleccionan desde los argumentos actuales de la línea de
comandos: `Tp1` está configurado para usar `ExportadorTxt`.

= Uso desde código

El paquete permite calcular un ranking de títulos mediante
`Reporteador.ranking(registro, n)`. El resultado contiene entradas formateadas
con número, título y cantidad de préstamos, ordenadas por cantidad descendente
y con desempate alfabético.

Para cambiar el formato de salida en la aplicación hay que seleccionar otra
implementación de `ExportadorDeReporte` en `Tp1`, recompilar y ejecutar
nuevamente. Esa modificación requiere conocimientos de Java y no es necesaria
para el uso habitual.

= Errores frecuentes

- Ejecutar el comando desde una carpeta distinta de la raíz del repositorio.
- Escribir fechas como `02/06/2026` en lugar de `2026-06-02`.
- Eliminar el campo vacío final de un préstamo pendiente.
- Esperar que un registro inválido detenga toda la carga: se descarta y se
  continúa con las demás líneas.
