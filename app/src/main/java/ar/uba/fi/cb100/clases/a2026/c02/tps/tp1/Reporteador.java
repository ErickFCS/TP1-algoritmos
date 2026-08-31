package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.time.LocalDate;
import java.util.Arrays;

public class Reporteador {
    private static final String SIN_DEUDA = "AL_DIA";
    private static final String CON_DEUDA = "CON_DEUDA";

    private static String estado(int multa_total) {
        if (multa_total > 0) {
            return CON_DEUDA;
        }

        return SIN_DEUDA;
    }

    public static FilaDeSocio[] porSocio(RegistroDePrestamos r, LocalDate corte) {
        int[] padrones = r.padrones();
        FilaDeSocio[] filaDeSocios = new FilaDeSocio[padrones.length];
        Prestamo[] prestamos = null;
        int multa_total = 0;
        int dias_atraso_total = 0;

        for (int i = 0; i < padrones.length; i++) {
            prestamos = r.prestamosDe(padrones[i]);
            multa_total = 0;
            dias_atraso_total = 0;
            for (int j = 0; j < prestamos.length; j++) {
                multa_total += prestamos[j].multa(corte);
                dias_atraso_total += prestamos[j].diasDeAtraso(corte);
            }
            filaDeSocios[i] = new FilaDeSocio(prestamos[0].padron(), prestamos[0].socio(), prestamos.length,
                    dias_atraso_total, multa_total, estado(multa_total));
        }

        Arrays.sort(filaDeSocios);

        return filaDeSocios;
    }

    public static String[] ranking(RegistroDePrestamos r, int n) {
        return r.titulosMasPedidos(n);
    }
}
