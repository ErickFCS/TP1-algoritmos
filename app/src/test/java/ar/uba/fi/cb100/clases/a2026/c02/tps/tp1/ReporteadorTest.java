package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ReporteadorTest {
    private static final String ENTRADA_POR_DEFECTO =
            "src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv";
    private static final LocalDate CORTE_POR_DEFECTO = LocalDate.parse("2026-05-04");

    @Test
    @DisplayName("porSocio debe devolver las estadisticas por socio")
    void estadisticasSocio() throws IOException {
        ResultadoDeCarga resultado = LectorDePrestamos.cargar(Path.of(ENTRADA_POR_DEFECTO));
        FilaDeSocio[] filas = Reporteador.porSocio(resultado.registro(), CORTE_POR_DEFECTO);
        // Fila 0: Bruno Ferrari
        assertEquals(39876, filas[0].padron());
        assertEquals("Bruno Ferrari", filas[0].socio());
        assertEquals(4, filas[0].prestamos());
        assertEquals(24, filas[0].diasDeAtraso());
        assertEquals(3600, filas[0].multa());
        assertEquals("CON_DEUDA", filas[0].estado());

        // Fila 1: Ana Gomez
        assertEquals(41234, filas[1].padron());
        assertEquals("Ana Gomez", filas[1].socio());
        assertEquals(4, filas[1].prestamos());
        assertEquals(23, filas[1].diasDeAtraso());
        assertEquals(3450, filas[1].multa());
        assertEquals("CON_DEUDA", filas[1].estado());

        // Fila 2: Diego Ruiz
        assertEquals(40555, filas[2].padron());
        assertEquals("Diego Ruiz", filas[2].socio());
        assertEquals(3, filas[2].prestamos());
        assertEquals(42, filas[2].diasDeAtraso());
        assertEquals(3300, filas[2].multa());
        assertEquals("CON_DEUDA", filas[2].estado());

        // Fila 3: Elena Sosa
        assertEquals(43310, filas[3].padron());
        assertEquals("Elena Sosa", filas[3].socio());
        assertEquals(3, filas[3].prestamos());
        assertEquals(10, filas[3].diasDeAtraso());
        assertEquals(1500, filas[3].multa());
        assertEquals("CON_DEUDA", filas[3].estado());

        // Fila 4: Carla Nunez
        assertEquals(42001, filas[4].padron());
        assertEquals("Carla Nunez", filas[4].socio());
        assertEquals(4, filas[4].prestamos());
        assertEquals(0, filas[4].diasDeAtraso());
        assertEquals(0, filas[4].multa());
        assertEquals("AL_DIA", filas[4].estado());
    }

    @Test
    @DisplayName("ranking debe devolver el ranking formateado")
    void rankingCorrecto() throws IOException {
        ResultadoDeCarga resultado = LectorDePrestamos.cargar(Path.of(ENTRADA_POR_DEFECTO));
        String[] ranking = Reporteador.ranking(resultado.registro(), 3);
        assertEquals("1. Estructuras de Datos             6", ranking[0]);
        assertEquals("2. Clean Code                       3", ranking[1]);
        assertEquals("3. Introduction to Algorithms       3", ranking[2]);
    }
}
