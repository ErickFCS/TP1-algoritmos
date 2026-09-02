package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FilaDeSocioTest {
    @Test
    void rechazaDatosInvalidos() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FilaDeSocio(1, "", 1, 0, 0, "AL_DIA")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FilaDeSocio(1, "socio", -1, 0, 0, "AL_DIA")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FilaDeSocio(-1, "socio", 1, 0, 0, "AL_DIA")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FilaDeSocio(1, "socio", 1, -1, 0, "AL_DIA")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FilaDeSocio(1, "socio", 1, 0, -1, "AL_DIA")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FilaDeSocio(1, "socio", 1, 0, 0, ""))
        );
    }

    @Test
    void ordenaPorMultaYLuegoPorNombre() {
        FilaDeSocio mayorMulta = new FilaDeSocio(1, "Zoe", 1, 1, 300, "CON_DEUDA");
        FilaDeSocio menorMulta = new FilaDeSocio(2, "Ana", 1, 1, 150, "CON_DEUDA");
        FilaDeSocio mismoMonto = new FilaDeSocio(3, "Ana", 1, 1, 300, "CON_DEUDA");

        assertTrue(mayorMulta.compareTo(menorMulta) < 0);
        assertTrue(mismoMonto.compareTo(mayorMulta) < 0);
    }
}
