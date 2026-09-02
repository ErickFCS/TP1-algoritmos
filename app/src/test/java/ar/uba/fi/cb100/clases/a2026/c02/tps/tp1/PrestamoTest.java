package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PrestamoTest {
    private static final LocalDate RETIRO = LocalDate.of(2026, 3, 1);
    private static final LocalDate CORTE = LocalDate.of(2026, 4, 1);

    @Test
    @DisplayName("Un préstamo válido conserva sus datos")
    void prestamoValido() {
        Prestamo prestamo = new Prestamo(RETIRO, 12345, "Ada Lovelace",
                "isbn", "Algoritmos", RETIRO.plusDays(14));

        assertEquals(RETIRO, prestamo.retiro());
        assertEquals(12345, prestamo.padron());
        assertEquals("Ada Lovelace", prestamo.socio());
        assertFalse(prestamo.estaPendiente());
    }

    @Test
    @DisplayName("El constructor rechaza cada dato inválido")
    void datosInvalidos() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Prestamo(null, 12345, "socio", "isbn", "titulo", null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Prestamo(RETIRO, -1, "socio", "isbn", "titulo", null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Prestamo(RETIRO, 12345, "", "isbn", "titulo", null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Prestamo(RETIRO, 12345, "socio", "", "titulo", null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Prestamo(RETIRO, 12345, "socio", "isbn", "", null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Prestamo(RETIRO, 12345, "socio", "isbn", "titulo",
                                RETIRO.minusDays(1)))
        );
    }

    @Test
    @DisplayName("Calcula vencimiento, atraso y multa")
    void calculos() {
        Prestamo devuelto = new Prestamo(RETIRO, 12345, "socio", "isbn", "titulo",
                RETIRO.plusDays(20));
        Prestamo pendiente = new Prestamo(RETIRO, 12345, "socio", "isbn", "titulo", null);

        assertEquals(RETIRO.plusDays(14), devuelto.vencimiento());
        assertEquals(6, devuelto.diasDeAtraso(CORTE));
        assertEquals(900, devuelto.multa(CORTE));
        assertTrue(pendiente.estaPendiente());
        assertEquals(17, pendiente.diasDeAtraso(CORTE));
        assertEquals(2550, pendiente.multa(CORTE));
    }

    @Test
    @DisplayName("La multa no es negativa y tiene un tope")
    void limitesDeMulta() {
        Prestamo aTiempo = new Prestamo(RETIRO, 12345, "socio", "isbn", "titulo",
                RETIRO.plusDays(14));
        Prestamo muyAtrasado = new Prestamo(RETIRO, 12345, "socio", "isbn", "titulo",
                RETIRO.plusDays(100));

        assertEquals(0, aTiempo.diasDeAtraso(CORTE));
        assertEquals(0, aTiempo.multa(CORTE));
        assertEquals(3000, muyAtrasado.multa(CORTE));
    }
}
