package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.util.Arrays;

public class RegistroSobreArreglo implements RegistroDePrestamos {
    private static final String FORMATO = "El indice: %d esta fuera de rango";
    private static final int INDICE_NO_ENCONTRADO = -1;
    private static final int CAPACIDAD_INICIAL = 8;

    private Prestamo[] prestamos = new Prestamo[CAPACIDAD_INICIAL];
    private int tope_prestamos = 0;

    public void registrar(Prestamo p) {
        if (tope_prestamos == prestamos.length) {
            prestamos = Arrays.copyOf(prestamos, prestamos.length * 2);
        }

        prestamos[tope_prestamos] = p;
        tope_prestamos++;
    }

    public int cantidad() {
        return tope_prestamos;
    }

    public Prestamo obtener(int i) {
        if (i < 0 || i >= tope_prestamos) {
            throw new IndexOutOfBoundsException(String.format(FORMATO, i));
        }
        return prestamos[i];
    }// IndexOutOfBoundsException si i es invalido

    private int indicePadron(int padron, int[] padrones) {
        int indice = 0;

        while (indice < padrones.length && padrones[indice] != padron) {
            indice++;
        }

        if (indice >= padrones.length) {
            return INDICE_NO_ENCONTRADO;
        }

        return indice;
    }

    private int[] registrarPadron(int padron, int[] padrones, int tope_padrones) {
        if (tope_padrones == padrones.length) {
            padrones = Arrays.copyOf(padrones, padrones.length * 2);
        }

        padrones[tope_padrones] = padron;

        return padrones;
    }

    public int[] padrones() {
        int[] padrones = new int[CAPACIDAD_INICIAL];
        int tope_padrones = 0;

        for (int index = 0; index < tope_prestamos; index++) {
            boolean esta_presente = indicePadron(prestamos[index].padron(), padrones) != INDICE_NO_ENCONTRADO;

            if (!esta_presente) {
                padrones = registrarPadron(prestamos[index].padron(), padrones, tope_padrones);
                tope_padrones++;
            }
        }

        padrones = Arrays.copyOf(padrones, tope_padrones);

        return padrones;
    } // sin repetidos, en orden de aparicion

    private Prestamo[] registrarPrestamo(Prestamo prestamo, Prestamo[] prestamos, int tope_prestamos) {
        if (tope_prestamos == prestamos.length) {
            prestamos = Arrays.copyOf(prestamos, prestamos.length * 2);
        }

        prestamos[tope_prestamos] = prestamo;

        return prestamos;
    }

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
    } // arreglo vacio si no hay ninguno

    public String[] titulosMasPedidos(int n) {
        return new String[0];
    } // los n mas pedidos, desempate alfabetico
}
