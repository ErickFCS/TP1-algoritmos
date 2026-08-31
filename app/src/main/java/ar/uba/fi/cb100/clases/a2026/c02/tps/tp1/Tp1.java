package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Tp1 {

    // Valores por defecto, para que `./gradlew run` sin argumentos
    // reproduzca exactamente la salida de la seccion 5.
    private static final String ENTRADA_POR_DEFECTO =
            "app/src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv";
    private static final LocalDate CORTE_POR_DEFECTO = LocalDate.parse("2026-05-04");
    private static final String NOMBRE_ARCHIVO_EXPORTADO = "reporte";

    private static final String FECHA_DE_CORTE_INVALIDA = "fecha de corte ingresada invalida, formato: YYYY-MM-DD";

    private static final ExportadorDeReporte exportador = new ExportadorTxt();

    static void main(String[] args) throws IOException {
        String archivoDeEntrada = ENTRADA_POR_DEFECTO;
        LocalDate fechaDeCorte = CORTE_POR_DEFECTO;
        if (args.length >= 1) {
            archivoDeEntrada = args[0];
        }
        if (args.length == 2) {
            try {
                fechaDeCorte = LocalDate.parse(args[1].trim());
            } catch (DateTimeParseException e) {
                throw new RuntimeException(FECHA_DE_CORTE_INVALIDA);
            }
        }

        Path rutaArchivoDeEntsrada = Path.of(archivoDeEntrada);

        ResultadoDeCarga resultadoDeCarga = LectorDePrestamos.cargar(rutaArchivoDeEntsrada);

        FilaDeSocio[] filaDeSocio = Reporteador.porSocio(resultadoDeCarga.registro(), fechaDeCorte);

        exportador.exportar(filaDeSocio, Path.of(String.format("%s.%s", NOMBRE_ARCHIVO_EXPORTADO, exportador.extension())));
    }
}
