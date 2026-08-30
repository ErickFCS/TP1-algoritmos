package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class LectorDePrestamos {
    private static final int CAPACIDAD_INICIAL = 8;
    private static final int CANTIDAD_VALORES = 6;
    private static final String CARACTER_SEPARADOR = ";";
    private static final String CARACTER_COMENTARIO = "#";
    private static final int INDICE_RETIRO = 0;
    private static final int INDICE_PADRON = 1;
    private static final int INDICE_SOCIO = 2;
    private static final int INDICE_ISBN = 3;
    private static final int INDICE_TITULO = 4;
    private static final int INDICE_DEVOLUCION = 5;
    private static final String FORMATO_CANTIDAD_VALORES_INVALIDA =
            "cantidad de valores invalida: se esperaban %d y se recibieron %d";
    private static final String FORMATO_RETIRO_INVALIDO = "fecha de retiro invalida: %s |";
    private static final String FORMATO_PADRON_INVALIDO = "padron no numerico: %s |";
    private static final String FORMATO_DEVOLUCION_INVALIDO = "fecha de devulucion invalida: %s |";

    private static RegistroDePrestamos prestamos = new RegistroSobreArreglo();
    private static String[] errores = new String[CAPACIDAD_INICIAL];
    private static int tope_errores = 0;
    private static int lineasDeDatos = 0;

    private static final StringBuilder errores_linea = new StringBuilder();

    private static void registrarError(String mensaje) {
        if (tope_errores == errores.length) {
            errores = Arrays.copyOf(errores, errores.length * 2);
        }

        errores[tope_errores] = mensaje;
        tope_errores++;
    }

    private static LocalDate validarRetiro(String retiro) {
        try {
            return LocalDate.parse(retiro.trim());
        } catch (DateTimeParseException e) {
            errores_linea.append(String.format(FORMATO_RETIRO_INVALIDO, retiro));
        }

        return null;
    }

    private static int validarPadron(String padron) {
        try {
            return Integer.parseInt(padron.trim());
        } catch (NumberFormatException e) {
            errores_linea.append(String.format(FORMATO_PADRON_INVALIDO, padron));
        }

        return 0;
    }

    private static String validarSocio(String socio) {
        return socio.trim();
    }

    private static String validarIsbn(String isbn) {
        return isbn.trim();
    }

    private static String validarTitulo(String titulo) {
        return titulo.trim();
    }

    private static LocalDate validarDevolucion(String devolucion) {
        if (!devolucion.isBlank()) {
            try {
                return LocalDate.parse(devolucion.trim());
            } catch (DateTimeParseException e) {
                errores_linea.append(String.format(FORMATO_DEVOLUCION_INVALIDO, devolucion));
            }
        }

        return null;
    }

    private static Prestamo cargarLinea(String[] valores) {
        if (valores.length != CANTIDAD_VALORES) {
            throw new LineaInvalidaException(lineasDeDatos + 1, String.format(FORMATO_CANTIDAD_VALORES_INVALIDA,
                    CANTIDAD_VALORES, valores.length));
        }

        errores_linea.delete(0, errores_linea.length());

        LocalDate retiro = validarRetiro(valores[INDICE_RETIRO]);
        int padron = validarPadron(valores[INDICE_PADRON]);
        String socio = validarSocio(valores[INDICE_SOCIO]);
        String isbn = validarIsbn(valores[INDICE_ISBN]);
        String titulo = validarTitulo(valores[INDICE_TITULO]);
        LocalDate devolucion = validarDevolucion(valores[INDICE_DEVOLUCION]);

        if (!errores_linea.isEmpty()) {
            throw new LineaInvalidaException(lineasDeDatos + 1, errores_linea.toString());
        }

        try {
            return new Prestamo(retiro, padron, socio, isbn, titulo, devolucion);
        } catch (IllegalArgumentException e) {
            throw new LineaInvalidaException(lineasDeDatos + 1, e.getMessage());
        }

    }

    public static ResultadoDeCarga cargar(Path archivo) throws IOException {
        List<String> lineas = Files.readAllLines(archivo);
        String[] valores = null;

        while (lineasDeDatos < lineas.size()) {
            String linea = lineas.get(lineasDeDatos).trim();
            if (!linea.isEmpty() && !linea.startsWith(CARACTER_COMENTARIO)) {
                valores = linea.split(CARACTER_SEPARADOR, -1);
                try {
                    prestamos.registrar(cargarLinea(valores));
                } catch (LineaInvalidaException e) {
                    registrarError(e.getMessage());
                }
            }

            lineasDeDatos++;
        }

        errores = Arrays.copyOf(errores, tope_errores);

        return new ResultadoDeCarga(prestamos, errores, lineasDeDatos);
    }
}
