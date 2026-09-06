package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.util.Arrays;
import java.util.Objects;

public class RegistroSobreArreglo implements RegistroDePrestamos {
    private static final String PRESTAMO_NULL = "el préstamo no puede ser null";
    private static final String INDICE_FUERA_DE_RANGO = "El indice: %d esta fuera de rango";
    private static final String TOP_NEGATIVO = "la cantidad solicitada no puede ser negativa";
    private static final String FORMATO_RANKING = "%d. %-33s%d";
    private static final int INDICE_NO_ENCONTRADO = -1;
    private static final int CAPACIDAD_INICIAL = 8;

    private Prestamo[] prestamos = new Prestamo[CAPACIDAD_INICIAL];
    private int tope_prestamos = 0;

    private int indicePadron(int padron, int[] padrones, int tope) {
        int indice = 0;

        while (indice < tope && padrones[indice] != padron) {
            indice++;
        }

        if (indice >= tope) {
            return INDICE_NO_ENCONTRADO;
        }

        return indice;
    } // Obtiene el primer índice en padrones con valor igual a padron. Si no hay retorna INDICE_NO_ENCONTRADO

    private int indiceTitulo(String titulo, String[] titulos, int tope) {
        int indice = 0;

        while (indice < tope && !titulos[indice].equals(titulo)) {
            indice++;
        }

        if (indice >= tope) {
            return INDICE_NO_ENCONTRADO;
        }

        return indice;
    } // Obtiene el primer índice en titulos con valor igual a título. Si no hay retorna INDICE_NO_ENCONTRADO

    private String[] registrarTitulo(String titulo, String[] titulos, int tope_padrones) {
        if (tope_padrones == titulos.length) {
            titulos = Arrays.copyOf(titulos, titulos.length * 2);
        }

        titulos[tope_padrones] = titulo;

        return titulos;
    } // Registra un título en titulos en la siguiente posición disponible, y lo agrande de ser necesario.
    // El tope se maneja externamente

    private int[] registrarPadron(int padron, int[] padrones, int tope_padrones) {
        if (tope_padrones == padrones.length) {
            padrones = Arrays.copyOf(padrones, padrones.length * 2);
        }

        padrones[tope_padrones] = padron;

        return padrones;
    } // Registra un padron en la siguiente posición disponible de padrones, y lo agranda ser necesario.
    // El tope se maneja externamente

    private Prestamo[] registrarPrestamo(Prestamo prestamo, Prestamo[] prestamos, int tope_prestamos) {
        if (tope_prestamos == prestamos.length) {
            prestamos = Arrays.copyOf(prestamos, prestamos.length * 2);
        }

        prestamos[tope_prestamos] = prestamo;

        return prestamos;
    } // Registra un préstamo en la siguiente posición disponible de préstamos, y lo agranda de ser necesario
    // El tope se maneja externamente

    public void registrar(Prestamo p) {
        Objects.requireNonNull(p, PRESTAMO_NULL);
        if (tope_prestamos == prestamos.length) {
            prestamos = Arrays.copyOf(prestamos, prestamos.length * 2);
        }

        prestamos[tope_prestamos] = p;
        tope_prestamos++;
    } // Registra un préstamo en la siguiente posición disponible, y lo agranda de ser necesario

    public int cantidad() {
        return tope_prestamos;
    }

    public Prestamo obtener(int i) throws IndexOutOfBoundsException {
        if (i < 0 || i >= tope_prestamos) {
            throw new IndexOutOfBoundsException(String.format(INDICE_FUERA_DE_RANGO, i));
        }
        return prestamos[i];
    } // Obtiene el prestamo en el indice i

    private String[] titulos() {
        String[] titulos = new String[CAPACIDAD_INICIAL];
        int tope_titulos = 0;

        for (int index = 0; index < tope_prestamos; index++) {
            boolean esta_presente = indiceTitulo(prestamos[index].titulo(), titulos, tope_titulos) != INDICE_NO_ENCONTRADO;

            if (!esta_presente) {
                titulos = registrarTitulo(prestamos[index].titulo(), titulos, tope_titulos);
                tope_titulos++;
            }
        }

        titulos = Arrays.copyOf(titulos, tope_titulos);

        return titulos;
    } // sin repetidos, en orden de aparición

    public int[] padrones() {
        int[] padrones = new int[CAPACIDAD_INICIAL];
        int tope_padrones = 0;

        for (int index = 0; index < tope_prestamos; index++) {
            boolean esta_presente = indicePadron(prestamos[index].padron(), padrones, tope_padrones) != INDICE_NO_ENCONTRADO;

            if (!esta_presente) {
                padrones = registrarPadron(prestamos[index].padron(), padrones, tope_padrones);
                tope_padrones++;
            }
        }

        padrones = Arrays.copyOf(padrones, tope_padrones);

        return padrones;
    } // sin repetidos, en orden de aparición

    private Prestamo[] prestamosDe(String titulo) {
        Prestamo[] prestamos = new Prestamo[CAPACIDAD_INICIAL];
        int tope_prestamos = 0;

        for (int indice = 0; indice < this.tope_prestamos; indice++) {
            Prestamo prestamo = this.prestamos[indice];

            if (prestamo.titulo().equals(titulo)) {
                prestamos = registrarPrestamo(prestamo, prestamos, tope_prestamos);
                tope_prestamos++;
            }
        }

        prestamos = Arrays.copyOf(prestamos, tope_prestamos);

        return prestamos;
    } // arreglo vacío si no hay ninguno

    public Prestamo[] prestamosDe(int padron) {
        Prestamo[] prestamos = new Prestamo[CAPACIDAD_INICIAL];
        int tope_prestamos = 0;

        for (int indice = 0; indice < this.tope_prestamos; indice++) {
            Prestamo prestamo = this.prestamos[indice];

            if (prestamo.padron() == padron) {
                prestamos = registrarPrestamo(prestamo, prestamos, tope_prestamos);
                tope_prestamos++;
            }
        }

        prestamos = Arrays.copyOf(prestamos, tope_prestamos);

        return prestamos;
    } // arreglo vacío si no hay ninguno

    public String[] titulosMasPedidos(int n) {
        if (n < 0) {
            throw new IllegalArgumentException(TOP_NEGATIVO);
        }
        String[] titulos = this.titulos();
        FilaDeTitulo[] filaDeTitulos = new FilaDeTitulo[titulos.length];
        Prestamo[] prestamos = null;
        int total_prestamos = 0;

        for (int i = 0; i < titulos.length; i++) {
            prestamos = this.prestamosDe(titulos[i]);
            total_prestamos = prestamos.length;
            filaDeTitulos[i] = new FilaDeTitulo(titulos[i], total_prestamos);
        }

        Arrays.sort(filaDeTitulos);
        int cantidadSolicitada = Math.min(n, filaDeTitulos.length);
        filaDeTitulos = Arrays.copyOf(filaDeTitulos, cantidadSolicitada);
        titulos = new String[cantidadSolicitada];

        for (int i = 0; i < filaDeTitulos.length; i++) {
            titulos[i] = String.format(FORMATO_RANKING, i + 1, filaDeTitulos[i].titulo(),
                    filaDeTitulos[i].prestamos());
        }

        return titulos;
    } // los n mas pedidos, desempate alfabético
}
