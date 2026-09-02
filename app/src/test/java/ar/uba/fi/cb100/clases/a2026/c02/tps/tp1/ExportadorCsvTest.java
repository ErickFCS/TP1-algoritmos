package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ExportadorCsvTest {
    @TempDir
    Path directorioTemporal;

    @Test
    void exportaResumenCsv() throws IOException {
        Path destino = directorioTemporal.resolve("reporte.csv");
        FilaDeSocio[] filas = {
                new FilaDeSocio(12345, "Ada Lovelace", 2, 3, 450, "CON_DEUDA")
        };

        ExportadorCsv exportador = new ExportadorCsv();
        exportador.exportar(filas, destino);

        assertEquals("csv", exportador.extension());
        assertEquals("""
                Padron;Socio;Prestamos;DiasAtraso;Multa;Estado
                12345;Ada Lovelace;2;3;450;CON_DEUDA
                """, Files.readString(destino));
    }
}
