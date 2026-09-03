package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Tp1 {

    // Valores por defecto, para que `./gradlew run` sin argumentos
    // reproduzca exactamente la salida de la sección 5.
    private static final String ENTRADA_POR_DEFECTO =
            "app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv";
    private static final LocalDate CORTE_POR_DEFECTO = LocalDate.parse("2026-05-04");

    private static final String NOMBRE_ARCHIVO_EXPORTADO = "reporte";

    private static final String FECHA_DE_CORTE_INVALIDA = "fecha de corte ingresada invalida, formato: YYYY-MM-DD";
    private static final String RUTA_ARCHIVO_INVALIDA = "ruta de archivo ingresada invalida";

    private static final String IMPRESION_ERRORES = "Lineas de datos: %d | validas: %d | descartadas: %d";

    private static final int RANKING = 3;

    private static final ExportadorDeReporte exportador = new ExportadorTxt();
//    private static final ExportadorDeReporte exportador = new ExportadorCsv();
//    private static final ExportadorDeReporte exportador = new ExportadorXlsx();

    private static void imprimirErrores(ResultadoDeCarga resultadoDeCarga) {
        System.out.println(String.format(IMPRESION_ERRORES, resultadoDeCarga.lineasDeDatos(),
                resultadoDeCarga.registro().cantidad(), resultadoDeCarga.errores().length));
        for (int i = 0; i < resultadoDeCarga.errores().length; i++) {
            System.out.println("\t" + resultadoDeCarga.errores()[i]);
        }
    }

    static void main(String[] args) throws IOException {
        Path rutaArchivoDeEntrada = Path.of(ENTRADA_POR_DEFECTO);
        LocalDate fechaDeCorte = CORTE_POR_DEFECTO;
        if (args.length >= 1) {
            try {
                rutaArchivoDeEntrada = Path.of(args[0].trim());
            } catch (InvalidPathException e) {
                throw new RuntimeException(RUTA_ARCHIVO_INVALIDA);
            }
            if (args.length >= 2) {
                try {
                    fechaDeCorte = LocalDate.parse(args[1].trim());
                } catch (DateTimeParseException e) {
                    throw new RuntimeException(FECHA_DE_CORTE_INVALIDA);
                }
            }
        }

        ResultadoDeCarga resultadoDeCarga = LectorDePrestamos.cargar(rutaArchivoDeEntrada);

        imprimirErrores(resultadoDeCarga);

        FilaDeSocio[] filaDeSocio = Reporteador.porSocio(resultadoDeCarga.registro(), fechaDeCorte);

        exportador.exportar(filaDeSocio, Path.of(String.format("%s.%s", NOMBRE_ARCHIVO_EXPORTADO, exportador.extension())));
//        exportador.exportar(filaDeSocio, Reporteador.ranking(resultadoDeCarga.registro(), RANKING),
//                Path.of(String.format("%s.%s", NOMBRE_ARCHIVO_EXPORTADO, exportador.extension())));
    }
}
