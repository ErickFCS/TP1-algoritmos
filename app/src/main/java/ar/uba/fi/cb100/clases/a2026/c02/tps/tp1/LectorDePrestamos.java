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
    private static final String FORMATO_PADRON_INVALIDO = "padrón no numérico: %s |";
    private static final String FORMATO_DEVOLUCION_INVALIDO = "fecha de devolución invalida: %s |";

    private static String[] errores = new String[CAPACIDAD_INICIAL];
    private static int tope_errores = 0;
    private static int numeroDeLinea = 0;

    private static final StringBuilder errores_linea = new StringBuilder();

    private static void registrarError(String mensaje) {
        if (tope_errores == errores.length) {
            errores = Arrays.copyOf(errores, errores.length * 2);
        }

        errores[tope_errores] = mensaje;
        tope_errores++;
    } // Agrega al array de errores un nuevo string de error, y lo agranda de ser necesario

    private static LocalDate validarRetiro(String retiro) {
        try {
            return LocalDate.parse(retiro.trim());
        } catch (DateTimeParseException e) {
            errores_linea.append(String.format(FORMATO_RETIRO_INVALIDO, retiro));
        }

        return null;
    } // Se asegura de que la fecha de retiro sea válida

    private static int validarPadron(String padron) {
        try {
            return Integer.parseInt(padron.trim());
        } catch (NumberFormatException e) {
            errores_linea.append(String.format(FORMATO_PADRON_INVALIDO, padron));
        }

        return 0;
    } // Se asegura de que el padrón sea válido

    private static String validarSocio(String socio) {
        return socio.trim();
    } // Elimina caracteres vacíos rodeando el valor de socio

    private static String validarIsbn(String isbn) {
        return isbn.trim();
    } // Elimina caracteres vacíos rodeando el valor de isbn

    private static String validarTitulo(String titulo) {
        return titulo.trim();
    } // Elimina caracteres vacíos rodeando el valor de título

    private static LocalDate validarDevolucion(String devolucion) {
        if (!devolucion.isBlank()) {
            try {
                return LocalDate.parse(devolucion.trim());
            } catch (DateTimeParseException e) {
                errores_linea.append(String.format(FORMATO_DEVOLUCION_INVALIDO, devolucion));
            }
        }

        return null;
    } // Si la fecha de devolución está data, la verifica

    private static Prestamo cargarLinea(String[] valores) {
        if (valores.length != CANTIDAD_VALORES) {
            throw new LineaInvalidaException(numeroDeLinea + 1, String.format(FORMATO_CANTIDAD_VALORES_INVALIDA,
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
            throw new LineaInvalidaException(numeroDeLinea + 1, errores_linea.toString());
        }

        try {
            return new Prestamo(retiro, padron, socio, isbn, titulo, devolucion);
        } catch (IllegalArgumentException e) {
            throw new LineaInvalidaException(numeroDeLinea + 1, e.getMessage());
        }

    } // Crea un prestamo si los valores son válidos

    public static ResultadoDeCarga cargar(Path archivo) throws IOException {
        RegistroDePrestamos prestamos = new RegistroSobreArreglo();
        int lineasDeDatos = 0;
        List<String> lineas = Files.readAllLines(archivo);
        String[] valores = null;

        errores = new String[CAPACIDAD_INICIAL];
        tope_errores = 0;
        numeroDeLinea = 0;

        while (numeroDeLinea < lineas.size()) {
            String linea = lineas.get(numeroDeLinea).trim();
            if (!linea.isEmpty() && !linea.startsWith(CARACTER_COMENTARIO)) {
                lineasDeDatos++;
                valores = linea.split(CARACTER_SEPARADOR, -1);
                try {
                    prestamos.registrar(cargarLinea(valores));
                } catch (LineaInvalidaException e) {
                    registrarError(e.getMessage());
                }
            }

            numeroDeLinea++;
        }

        errores = Arrays.copyOf(errores, tope_errores);

        return new ResultadoDeCarga(prestamos, errores, lineasDeDatos);
    } // Carga todas las líneas válidas en el archivo si existe
}
