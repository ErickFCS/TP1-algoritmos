package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExportadorCsv implements ExportadorDeReporte {
    private static final String EXTENSION = "csv";
    private static final String FORMATO_FILA = "%s;%s;%s;%s;%s;%s\n";

    private final StringBuilder contenido = new StringBuilder();

    private void construirResumen(FilaDeSocio[] filas) {
        contenido.setLength(0);
        contenido.append(String.format(FORMATO_FILA, "Padron", "Socio", "Prestamos", "DiasAtraso", "Multa", "Estado"));
        for (int i = 0; i < filas.length; i++) {
            FilaDeSocio fila = filas[i];
            contenido.append(String.format(FORMATO_FILA, fila.padron(), fila.socio(), fila.prestamos(),
                    fila.diasDeAtraso(), fila.multa(), fila.estado()));
        }
    }

    public void exportar(FilaDeSocio[] filas, Path destino) throws IOException {
        construirResumen(filas);
        Files.writeString(destino, contenido);
    }

    public void exportar(FilaDeSocio[] filas, String[] ranking, Path destino) throws IOException {
        exportar(filas, destino);
    }

    public String extension() {
        return EXTENSION;
    }   // "txt", "csv", ...
}
