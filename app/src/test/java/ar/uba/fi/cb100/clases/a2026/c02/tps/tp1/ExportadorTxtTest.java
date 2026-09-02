package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ExportadorTxtTest {
    @TempDir
    Path directorioTemporal;

    @Test
    void exportaResumenTxt() throws IOException {
        Path destino = directorioTemporal.resolve("reporte.txt");
        FilaDeSocio[] filas = {
                new FilaDeSocio(12345, "Ada Lovelace", 2, 3, 450, "CON_DEUDA")
        };

        ExportadorTxt exportador = new ExportadorTxt();
        exportador.exportar(filas, destino);
        String contenido = Files.readString(destino);

        assertEquals("txt", exportador.extension());
        assertTrue(contenido.startsWith("BIBLIOTECA FIUBA - REPORTE DE MULTAS\n"));
        assertTrue(contenido.contains("Ada Lovelace"));
        assertTrue(contenido.contains("TOTAL"));
        assertTrue(contenido.contains("         2"));
        assertTrue(contenido.contains("       450"));
    }

    @Test
    void reutilizarExportadorNoDuplicaTotalesNiContenido() throws IOException {
        Path primerDestino = directorioTemporal.resolve("primer-reporte.txt");
        Path segundoDestino = directorioTemporal.resolve("segundo-reporte.txt");
        FilaDeSocio[] filas = {
                new FilaDeSocio(12345, "Ada Lovelace", 2, 3, 450, "CON_DEUDA")
        };
        ExportadorTxt exportador = new ExportadorTxt();

        exportador.exportar(filas, primerDestino);
        exportador.exportar(filas, segundoDestino);

        assertEquals(Files.readString(primerDestino), Files.readString(segundoDestino));
    }
}
