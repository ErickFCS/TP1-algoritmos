package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class LectorDePrestamosTest {
    private static final String ENTRADA_POR_DEFECTO =
            "src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv";

    @Test
    @DisplayName("Cargar debe arrojar IOException con path invalido")
    void pathInvalido() {
        assertThrows(IOException.class, () -> LectorDePrestamos.cargar(Path.of("ArchivoInexistente.txt")));
    }

    @Test
    @DisplayName("Cargar debe devolver un ResultadoDeCarga sin errores")
    void devuelveResultadoDeCarga() throws IOException {
        Path ruta = Path.of(ENTRADA_POR_DEFECTO);
        ResultadoDeCarga resultado = LectorDePrestamos.cargar(ruta);
        assertNotNull(resultado, "El resultado no debe ser null");
    }

    @Test
    @DisplayName("Cargar debe leer correctamente")
    void leidaCorrecta() throws IOException {
        ResultadoDeCarga resultado = LectorDePrestamos.cargar (Path.of(ENTRADA_POR_DEFECTO));
        assertEquals(22, resultado.lineasDeDatos());
        assertEquals(18, resultado.registro().cantidad());
        assertEquals(4, resultado.errores().length);

        // Registro 0
        Prestamo p0 = resultado.registro().obtener(0);
        assertEquals(LocalDate.parse("2026-03-02"), p0.retiro());
        assertEquals(41234, p0.padron());
        assertEquals("Ana Gomez", p0.socio());
        assertEquals("9789871234567", p0.isbn());
        assertEquals("Estructuras de Datos", p0.titulo());
        assertEquals(LocalDate.parse("2026-03-16"), p0.devolucion());

        // Registro 1
        Prestamo p1 = resultado.registro().obtener(1);
        assertEquals(LocalDate.parse("2026-03-05"), p1.retiro());
        assertEquals(39876, p1.padron());
        assertEquals("Bruno Ferrari", p1.socio());
        assertEquals("9780262033848", p1.isbn());
        assertEquals("Introduction to Algorithms", p1.titulo());
        assertEquals(LocalDate.parse("2026-03-30"), p1.devolucion());

        // Registro 2
        Prestamo p2 = resultado.registro().obtener(2);
        assertEquals(LocalDate.parse("2026-03-09"), p2.retiro());
        assertEquals(42001, p2.padron());
        assertEquals("Carla Nunez", p2.socio());
        assertEquals("9789871234567", p2.isbn());
        assertEquals("Estructuras de Datos", p2.titulo());
        assertEquals(LocalDate.parse("2026-03-20"), p2.devolucion());

        // Registro 3
        Prestamo p3 = resultado.registro().obtener(3);
        assertEquals(LocalDate.parse("2026-03-11"), p3.retiro());
        assertEquals(40555, p3.padron());
        assertEquals("Diego Ruiz", p3.socio());
        assertEquals("9788478290499", p3.isbn());
        assertEquals("El Lenguaje de Programacion C", p3.titulo());
        assertNull(p3.devolucion());

        // Registro 4
        Prestamo p4 = resultado.registro().obtener(4);
        assertEquals(LocalDate.parse("2026-03-15"), p4.retiro());
        assertEquals(41234, p4.padron());
        assertEquals("Ana Gomez", p4.socio());
        assertEquals("9780132350884", p4.isbn());
        assertEquals("Clean Code", p4.titulo());
        assertEquals(LocalDate.parse("2026-04-02"), p4.devolucion());

        // Registro 5
        Prestamo p5 = resultado.registro().obtener(5);
        assertEquals(LocalDate.parse("2026-03-18"), p5.retiro());
        assertEquals(43310, p5.padron());
        assertEquals("Elena Sosa", p5.socio());
        assertEquals("9789875703216", p5.isbn());
        assertEquals("Analisis Matematico I", p5.titulo());
        assertEquals(LocalDate.parse("2026-03-31"), p5.devolucion());

        // Registro 6
        Prestamo p6 = resultado.registro().obtener(6);
        assertEquals(LocalDate.parse("2026-03-22"), p6.retiro());
        assertEquals(39876, p6.padron());
        assertEquals("Bruno Ferrari", p6.socio());
        assertEquals("9789871234567", p6.isbn());
        assertEquals("Estructuras de Datos", p6.titulo());
        assertEquals(LocalDate.parse("2026-04-06"), p6.devolucion());

        // Registro 7
        Prestamo p7 = resultado.registro().obtener(7);
        assertEquals(LocalDate.parse("2026-03-25"), p7.retiro());
        assertEquals(42001, p7.padron());
        assertEquals("Carla Nunez", p7.socio());
        assertEquals("9788441532106", p7.isbn());
        assertEquals("Java, como programar", p7.titulo());
        assertEquals(LocalDate.parse("2026-04-08"), p7.devolucion());

        // Registro 8
        Prestamo p8 = resultado.registro().obtener(8);
        assertEquals(LocalDate.parse("2026-04-01"), p8.retiro());
        assertEquals(41234, p8.padron());
        assertEquals("Ana Gomez", p8.socio());
        assertEquals("9789871234567", p8.isbn());
        assertEquals("Estructuras de Datos", p8.titulo());
        assertNull(p8.devolucion());

        // Registro 9
        Prestamo p9 = resultado.registro().obtener(9);
        assertEquals(LocalDate.parse("2026-04-03"), p9.retiro());
        assertEquals(40555, p9.padron());
        assertEquals("Diego Ruiz", p9.socio());
        assertEquals("9780262033848", p9.isbn());
        assertEquals("Introduction to Algorithms", p9.titulo());
        assertEquals(LocalDate.parse("2026-04-17"), p9.devolucion());

        // Registro 10
        Prestamo p10 = resultado.registro().obtener(10);
        assertEquals(LocalDate.parse("2026-04-06"), p10.retiro());
        assertEquals(43310, p10.padron());
        assertEquals("Elena Sosa", p10.socio());
        assertEquals("9780132350884", p10.isbn());
        assertEquals("Clean Code", p10.titulo());
        assertEquals(LocalDate.parse("2026-04-30"), p10.devolucion());

        // Registro 11
        Prestamo p11 = resultado.registro().obtener(11);
        assertEquals(LocalDate.parse("2026-04-08"), p11.retiro());
        assertEquals(39876, p11.padron());
        assertEquals("Bruno Ferrari", p11.socio());
        assertEquals("9789875703216", p11.isbn());
        assertEquals("Analisis Matematico I", p11.titulo());
        assertNull(p11.devolucion());

        // Registro 12
        Prestamo p12 = resultado.registro().obtener(12);
        assertEquals(LocalDate.parse("2026-04-10"), p12.retiro());
        assertEquals(42001, p12.padron());
        assertEquals("Carla Nunez", p12.socio());
        assertEquals("9780262033848", p12.isbn());
        assertEquals("Introduction to Algorithms", p12.titulo());
        assertEquals(LocalDate.parse("2026-04-21"), p12.devolucion());

        // Registro 13
        Prestamo p13 = resultado.registro().obtener(13);
        assertEquals(LocalDate.parse("2026-04-13"), p13.retiro());
        assertEquals(41234, p13.padron());
        assertEquals("Ana Gomez", p13.socio());
        assertEquals("9788441532106", p13.isbn());
        assertEquals("Java, como programar", p13.titulo());
        assertEquals(LocalDate.parse("2026-04-27"), p13.devolucion());

        // Registro 14
        Prestamo p14 = resultado.registro().obtener(14);
        assertEquals(LocalDate.parse("2026-04-16"), p14.retiro());
        assertEquals(40555, p14.padron());
        assertEquals("Diego Ruiz", p14.socio());
        assertEquals("9789871234567", p14.isbn());
        assertEquals("Estructuras de Datos", p14.titulo());
        assertEquals(LocalDate.parse("2026-05-02"), p14.devolucion());

        // Registro 15
        Prestamo p15 = resultado.registro().obtener(15);
        assertEquals(LocalDate.parse("2026-04-20"), p15.retiro());
        assertEquals(43310, p15.padron());
        assertEquals("Elena Sosa", p15.socio());
        assertEquals("9788478290499", p15.isbn());
        assertEquals("El Lenguaje de Programacion C", p15.titulo());
        assertNull(p15.devolucion());

        // Registro 16
        Prestamo p16 = resultado.registro().obtener(16);
        assertEquals(LocalDate.parse("2026-04-22"), p16.retiro());
        assertEquals(39876, p16.padron());
        assertEquals("Bruno Ferrari", p16.socio());
        assertEquals("9780132350884", p16.isbn());
        assertEquals("Clean Code", p16.titulo());
        assertEquals(LocalDate.parse("2026-05-01"), p16.devolucion());

        // Registro 17
        Prestamo p17 = resultado.registro().obtener(17);
        assertEquals(LocalDate.parse("2026-04-27"), p17.retiro());
        assertEquals(42001, p17.padron());
        assertEquals("Carla Nunez", p17.socio());
        assertEquals("9789871234567", p17.isbn());
        assertEquals("Estructuras de Datos", p17.titulo());
        assertNull(p17.devolucion());
    }

    @Test
    @DisplayName("Cargar reinicia el estado entre archivos")
    void cargaIndependiente() throws IOException {
        ResultadoDeCarga primeraCarga = LectorDePrestamos.cargar(Path.of(ENTRADA_POR_DEFECTO));
        ResultadoDeCarga segundaCarga = LectorDePrestamos.cargar(Path.of(ENTRADA_POR_DEFECTO));

        assertEquals(primeraCarga.lineasDeDatos(), segundaCarga.lineasDeDatos());
        assertEquals(primeraCarga.registro().cantidad(), segundaCarga.registro().cantidad());
        assertEquals(primeraCarga.errores().length, segundaCarga.errores().length);
    }
}
