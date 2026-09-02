package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FilaDeTituloTest {
    @Test
    void rechazaDatosInvalidos() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new FilaDeTitulo("", 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new FilaDeTitulo("titulo", -1))
        );
    }

    @Test
    void ordenaPorCantidadYLuegoPorTitulo() {
        FilaDeTitulo masPedidos = new FilaDeTitulo("Z", 3);
        FilaDeTitulo menosPedidos = new FilaDeTitulo("A", 2);
        FilaDeTitulo desempate = new FilaDeTitulo("A", 3);

        assertTrue(masPedidos.compareTo(menosPedidos) < 0);
        assertTrue(desempate.compareTo(masPedidos) < 0);
    }
}
