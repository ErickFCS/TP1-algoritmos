package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class RegistroSobreArregloTest {
    @Test
    @DisplayName("registrar debe agregar un Prestamo")
    void registraCorrectamente() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        Prestamo prestamo = new Prestamo(LocalDate.parse("2026-09-02"), 999999, "test.user",
                "1234", "test.titulo", LocalDate.parse("2026-09-03"));
        registro.registrar(prestamo);
        assertEquals(prestamo, registro.obtener(0));
    }

    @Test
    @DisplayName("La cantidad es correcta")
    void cantidadCorrecta() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        Prestamo prestamo = new Prestamo(LocalDate.parse("2026-09-02"), 999999, "test.user",
                "1234", "test.titulo", LocalDate.parse("2026-09-03"));
        registro.registrar(prestamo);
        assertEquals(1, registro.cantidad());
        registro.registrar(prestamo);
        assertEquals(2, registro.cantidad());
        registro.registrar(prestamo);
        assertEquals(3, registro.cantidad());
    }

    @Test
    @DisplayName("Obtener devuelve el prestamo correcto")
    void obtenerCorrecto() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        Prestamo prestamo1 = new Prestamo(LocalDate.parse("2026-09-02"), 999999, "test.user1",
                "1234", "test.tituloA", LocalDate.parse("2026-09-03"));
        Prestamo prestamo2 = new Prestamo(LocalDate.parse("2026-09-02"), 999998, "test.user2",
                "1235", "test.tituloB", LocalDate.parse("2026-09-03"));
        Prestamo prestamo3 = new Prestamo(LocalDate.parse("2026-09-02"), 999997, "test.user3",
                "1236", "test.tituloC", LocalDate.parse("2026-09-03"));
        registro.registrar(prestamo1);
        registro.registrar(prestamo2);
        registro.registrar(prestamo3);
        assertEquals(prestamo1, registro.obtener(0));
        assertEquals(prestamo2, registro.obtener(1));
        assertEquals(prestamo3, registro.obtener(2));
    }

    @Test
    @DisplayName("padrones retorna todos los padrones")
    void todosLosPadrones() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        Prestamo prestamo1 = new Prestamo(LocalDate.parse("2026-09-02"), 999999, "test.user1",
                "1234", "test.tituloA", LocalDate.parse("2026-09-03"));
        Prestamo prestamo2 = new Prestamo(LocalDate.parse("2026-09-02"), 999998, "test.user2",
                "1235", "test.tituloB", LocalDate.parse("2026-09-03"));
        Prestamo prestamo3 = new Prestamo(LocalDate.parse("2026-09-02"), 999997, "test.user3",
                "1236", "test.tituloC", LocalDate.parse("2026-09-03"));
        registro.registrar(prestamo1);
        registro.registrar(prestamo2);
        registro.registrar(prestamo3);
        int[] padrones = registro.padrones();
        assertEquals(3, padrones.length);
        assertEquals(999999, padrones[0]);
        assertEquals(999998, padrones[1]);
        assertEquals(999997, padrones[2]);
    }

    @Test
    @DisplayName("padronesDe retorna todos los prestamos de un padron")
    void todosLosPrestamosDeUnPadron() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        Prestamo prestamo1 = new Prestamo(LocalDate.parse("2026-09-02"), 999999, "test.user1",
                "1234", "test.tituloA", LocalDate.parse("2026-09-03"));
        Prestamo prestamo2 = new Prestamo(LocalDate.parse("2026-09-02"), 999998, "test.user2",
                "1235", "test.tituloB", LocalDate.parse("2026-09-03"));
        Prestamo prestamo3 = new Prestamo(LocalDate.parse("2026-09-02"), 999997, "test.user3",
                "1236", "test.tituloC", LocalDate.parse("2026-09-03"));
        Prestamo prestamo4 = new Prestamo(LocalDate.parse("2026-09-04"), 999999, "test.user1",
                "1236", "test.tituloD", LocalDate.parse("2026-09-05"));
        registro.registrar(prestamo1);
        registro.registrar(prestamo2);
        registro.registrar(prestamo3);
        registro.registrar(prestamo4);
        Prestamo[] prestamos = registro.prestamosDe(999999);
        assertEquals(2, prestamos.length);
        assertEquals(prestamo1, prestamos[0]);
        assertEquals(prestamo4, prestamos[1]);
    }

    @Test
    @DisplayName("obtener rechaza índices fuera del rango")
    void obtenerIndiceInvalido() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();

        assertAll(
                () -> assertThrows(IndexOutOfBoundsException.class, () -> registro.obtener(-1)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> registro.obtener(0))
        );
    }

    @Test
    @DisplayName("El arreglo crece cuando supera su capacidad inicial")
    void creceAlRegistrarMuchosPrestamos() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        Prestamo ultimo = null;

        for (int i = 0; i < 9; i++) {
            ultimo = new Prestamo(LocalDate.of(2026, 9, 2), 1000 + i, "socio" + i,
                    "isbn" + i, "titulo" + i, null);
            registro.registrar(ultimo);
        }

        assertEquals(9, registro.cantidad());
        assertEquals(ultimo, registro.obtener(8));
    }

    @Test
    @DisplayName("padrones no repite valores y mantiene el orden")
    void padronesSinRepetir() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        registro.registrar(prestamo(1, "B"));
        registro.registrar(prestamo(2, "A"));
        registro.registrar(prestamo(1, "C"));

        assertArrayEquals(new int[]{1, 2}, registro.padrones());
    }

    @Test
    @DisplayName("prestamosDe devuelve un arreglo vacío si no encuentra el padrón")
    void padronSinPrestamos() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();

        assertArrayEquals(new Prestamo[0], registro.prestamosDe(999));
    }

    @Test
    @DisplayName("titulosMasPedidos ordena por cantidad y desempata alfabéticamente")
    void titulosMasPedidos() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        registro.registrar(prestamo(1, "Z"));
        registro.registrar(prestamo(2, "A"));
        registro.registrar(prestamo(3, "A"));
        registro.registrar(prestamo(4, "B"));
        registro.registrar(prestamo(5, "B"));

        assertArrayEquals(new String[]{String.format("%d. %-33s%d", 1, "A", 2),
                String.format("%d. %-33s%d", 2, "B", 2),
                String.format("%d. %-33s%d", 3, "Z", 1)}, registro.titulosMasPedidos(3));
    }

    @Test
    @DisplayName("El ranking limita la cantidad al número de títulos disponibles")
    void rankingConCantidadMayor() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();
        registro.registrar(prestamo(1, "A"));

        assertArrayEquals(new String[]{String.format("%d. %-33s%d", 1, "A", 1)},
                registro.titulosMasPedidos(5));
    }

    @Test
    @DisplayName("El ranking rechaza una cantidad negativa")
    void rankingConCantidadNegativa() {
        RegistroDePrestamos registro = new RegistroSobreArreglo();

        assertThrows(IllegalArgumentException.class, () -> registro.titulosMasPedidos(-1));
    }

    private Prestamo prestamo(int padron, String titulo) {
        return new Prestamo(LocalDate.of(2026, 9, 2), padron, "socio" + padron,
                "isbn" + padron, titulo, null);
    }
}
