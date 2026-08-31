package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExportadorTxt implements ExportadorDeReporte {
    private final String EXTENSION = "txt";
    private final String CABECERA = "BIBLIOTECA FIUBA - REPORTE DE MULTAS\n";
    private final String SEPARADOR = "--------------------------------------------------------------------\n";
    private final String FORMATO_FILA = "%-8s %-16s  %10s  %10s  %8s  %-10s\n";

    private final StringBuilder contenido = new StringBuilder();
    private int total_prestamos = 0;
    private int total_dias_atraso = 0;
    private int total_multas = 0;

    public void exportar(FilaDeSocio[] filas, Path destino) throws IOException {
        contenido.append(CABECERA);
        contenido.append(String.format(FORMATO_FILA, "Padron", "Socio", "Prestamos", "DiasAtraso", "Multa", "Estado"));
        contenido.append(SEPARADOR);
        for (int i = 0; i < filas.length; i++) {
            FilaDeSocio fila = filas[i];
            contenido.append(String.format(FORMATO_FILA, fila.padron(), fila.socio(), fila.prestamos(),
                    fila.diasDeAtraso(), fila.multa(), fila.estado()));
            total_prestamos += fila.prestamos();
            total_dias_atraso += fila.diasDeAtraso();
            total_multas += fila.multa();
        }
        contenido.append(SEPARADOR);
        contenido.append(String.format(FORMATO_FILA, "TOTAL", "", total_prestamos, total_dias_atraso, total_multas, ""));

        Files.writeString(destino, contenido);
    }

    public String extension() {
        return EXTENSION;
    }   // "txt", "csv", ...
}
