package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class Tp1Test {
    private static final String ENTRADA_POR_DEFECTO =
            "src/main/java/ar/uba/fi/cb100/clases/a2026/c02/tps/tp1/datos/prestamos.csv";

    @Test
    @DisplayName("Main debe arrojar RuntimeException con ruta de archivo de entrada invalida")
    void archivoDeEntradaInvalido(){
        String[] args = new String[2];
        args[0] = "ruta\0invalida";
        args[1] = "2026-09-02";
        assertThrows(RuntimeException.class, () -> Tp1.main(args));
    }

    @Test
    @DisplayName("Main debe arrojar RuntimeException con fecha de corte invalida")
    void fechaDeCorteInvalida(){
        String[] args = new String[2];
        args[0] = ENTRADA_POR_DEFECTO;
        args[1] = "2026-13-02";
        assertThrows(RuntimeException.class, () -> Tp1.main(args));
    }

    @Test
    @DisplayName("Main debe arrojar IOException con error de archivo")
    void errorDeArchivo(){
        String[] args = new String[2];
        args[0] = "archivoinexsistente.csv";
        args[1] = "2026-09-02";
        assertThrows(IOException.class, () -> Tp1.main(args));
    }
}
