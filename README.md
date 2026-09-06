# CB100 — Proyectos del repositorio

Este repositorio reúne dos proyectos Java que viven en rutas concretas del módulo `app` y que corresponden a entregas de la materia.

## 1. TP 1: Registro de préstamos de la biblioteca

Ubicación principal:
- `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1`
- `app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1`

Es el proyecto principal del repositorio. Aquí se implementa la lógica para leer un archivo de préstamos, validar cada línea, calcular multas por socio y generar un ranking de títulos más pedidos. La idea central es modelar un préstamo como un valor, separar el contrato de la implementación y exportar reports en distintos formatos.

### Documentación

La documentación del TP está en:
- Consigna: `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/enunciado.md`
- Guia usuario: `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/documentacion-usuario.pdf`
- Guia devs: `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/documentacion-desarrolladores.pdf`
- Guia corrección: `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/documentacion-corrector.pdf`

Estos PDFs cumplen distintos roles:
- `TP 1 - 2026 2C.pdf`: enunciado del trabajo práctico, orientado a la cátedra y a los estudiantes; explica el objetivo, la consigna y las reglas de negocio del TP.
- `documentacion-usuario.pdf`: guía de uso para quien ejecuta la aplicación; explica cómo correrla, qué formato acepta el archivo de entrada y qué produce el programa.
- `documentacion-desarrolladores.pdf`: documentación técnica para quien implementa o mantiene el código; describe el flujo del módulo, el diseño por TDA y las decisiones internas del proyecto.
- `documentacion-corrector.pdf`: guía de evaluación para quien corrige el ejercicio; indica qué revisar en cada parte del código y cómo contrastar la solución con los requisitos.

### Ejecución

Desde la raíz del repositorio se puede correr la suite con Gradle:

```bash
./gradlew run
```

### Tests

En `app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1` hay pruebas con JUnit 5 para validar los distintos componentes: lectura de archivos, préstamos, filas de socios, ranking, exportadores y el comportamiento general del TP.

## 2. Zoo: proyecto extra secundario

Ubicación:
- `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/s03/zoo`
- `app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/s03/zoo`

Este es un proyecto adicional, secundario y extra, solicitado como complemento de la práctica. Se modela un zoológico con jaulas, animales, cuidadores y reglas de alimentación. El foco está en TDA, herencia, polimorfismo, encapsulamiento y validación de invariantes.

### Documentación

La documentación del zoológico está en:
- `app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/s03/zoo/reglas-de-negocio.md`

Además, las clases del dominio tienen comentarios descriptivos y `ZoologicoMain` sirve como ejemplo de ejecución de la simulación del día de alimentación.

### Tests

En `app/src/test/java/ar/uba/fi/cb100/clases/a2026/c02/s03/zoo` existen pruebas JUnit 5 para verificar la lógica del zoológico y del historial de alimentación de los animales, por ejemplo:
- `ZooTest.java`
- `GallinaTest.java`
- `AnimalHistorialTest.java`

## Cómo ejecutar la validación

Desde la raíz del repositorio se puede correr la suite con Gradle:

```bash
./gradlew test
```

Esto ejecuta las pruebas de ambos proyectos contenidos en las rutas mencionadas anteriormente.
