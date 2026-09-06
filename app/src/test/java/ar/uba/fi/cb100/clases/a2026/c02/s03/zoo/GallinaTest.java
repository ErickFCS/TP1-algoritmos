package ar.uba.fi.cb100.clases.a2026.c02.s03.zoo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.animales.Gallina;
import ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.comida.ActaDeAlimentacion;
import ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.comida.ResultadoDeAlimentacion;
import ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.cuidadores.Cuidador;
import ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.cuidadores.CuidadorDeGallina;
import ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.infraestructura.Jaula;

class GallinaTest {

    private static final double PRECISION = 0.0001;

    @Test
    @DisplayName("la gallina es herbívora y conserva sus datos propios")
    void laGallinaExponeSusCaracteristicas() {
        Gallina gallina = new Gallina("Clara", 2.0, 2.5);

        assertEquals("Gallina", gallina.especie());
        assertFalse(gallina.esCarnivoro());
    }

    @Test
    @DisplayName("el cuidador de gallinas prepara una ración de granos")
    void elCuidadorAlimentaConGranos() {
        Gallina gallina = new Gallina("Clara", 2.0, 2.5);
        Cuidador cuidador = new CuidadorDeGallina("Ana", 4);

        ActaDeAlimentacion acta = cuidador.alimentar(gallina);

        assertEquals(ResultadoDeAlimentacion.ALIMENTADO, acta.resultado());
        assertEquals(2.25, gallina.getPeso(), PRECISION);
        assertTrue(String.join(" ", acta.pasos()).contains("granos"));
    }

    @Test
    @DisplayName("la gallina puede comer cuatro veces y la quinta se saltea")
    void respetaLaFrecuenciaDiaria() {
        Gallina gallina = new Gallina("Clara", 2.0, 2.5);
        Cuidador cuidador = new CuidadorDeGallina("Ana", 4);

        for (int i = 0; i < 4; i++) {
            assertEquals(ResultadoDeAlimentacion.ALIMENTADO, cuidador.alimentar(gallina).resultado());
        }

        assertEquals(ResultadoDeAlimentacion.SALTEADO_POR_FRECUENCIA,
                cuidador.alimentar(gallina).resultado());
        assertEquals(4, gallina.getCantidadDeRaciones(LocalDate.now()));
    }

    @Test
    @DisplayName("el cuidador de gallinas no alimenta otras especies")
    void respetaSuEspecialidad() {
        Cuidador cuidador = new CuidadorDeGallina("Ana", 4);
        ActaDeAlimentacion acta = cuidador.alimentar(
                new ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.animales.Oveja(
                        "Dolly", 60.0, 65.0));

        assertEquals(ResultadoDeAlimentacion.FUERA_DE_ESPECIALIDAD, acta.resultado());
    }

    @Test
    @DisplayName("una gallina puede alojarse con su cuidador")
    void laGallinaSeIntegraConLaJaula() {
        Jaula jaula = new Jaula(1, 2);
        Cuidador cuidador = new CuidadorDeGallina("Ana", 4);

        jaula.asignarCuidador(cuidador);
        jaula.alojar(new Gallina("Clara", 2.0, 2.5));

        assertEquals(1, jaula.getCantidadDeAnimales());
        assertSame(cuidador, jaula.getCuidador());
    }
}
