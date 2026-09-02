package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LineaInvalidaExceptionTest {
    @Test
    void conservaNumeroYMotivo() {
        LineaInvalidaException exception = new LineaInvalidaException(7, "motivo");

        assertEquals(7, exception.numeroDeLinea());
        assertTrue(exception.getMessage().contains("7"));
        assertTrue(exception.getMessage().contains("motivo"));
    }
}
