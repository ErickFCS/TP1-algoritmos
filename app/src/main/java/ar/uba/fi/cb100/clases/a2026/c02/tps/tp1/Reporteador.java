package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

public class Reporteador {
    private static final String REGISTRO_NULL = "el registro no puede ser null";
    private static final String CORTE_NULL = "la fecha de corte no puede ser null";
    private static final String SIN_DEUDA = "AL_DIA";
    private static final String CON_DEUDA = "CON_DEUDA";

    private static String estado(int multa_total) {
        if (multa_total > 0) {
            return CON_DEUDA;
        }

        return SIN_DEUDA;
    }

    private static FilaDeSocio unSocio(RegistroDePrestamos r, int padron, LocalDate corte) {
        Prestamo[] prestamos = r.prestamosDe(padron);
        int multa_total = 0;
        int dias_atraso_total = 0;
        for (Prestamo prestamo : prestamos) {
            multa_total += prestamo.multa(corte);
            dias_atraso_total += prestamo.diasDeAtraso(corte);
        }

        return new FilaDeSocio(prestamos[0].padron(), prestamos[0].socio(), prestamos.length, dias_atraso_total,
                multa_total, estado(multa_total));
    } // Obtiene el reporte de un socio

    public static FilaDeSocio[] porSocio(RegistroDePrestamos r, LocalDate corte) {
        Objects.requireNonNull(r, REGISTRO_NULL);
        Objects.requireNonNull(corte, CORTE_NULL);
        int[] padrones = r.padrones();
        FilaDeSocio[] filaDeSocios = new FilaDeSocio[padrones.length];

        for (int i = 0; i < padrones.length; i++) {
            filaDeSocios[i] = unSocio(r, padrones[i], corte);
        }

        Arrays.sort(filaDeSocios);

        return filaDeSocios;
    } // Obtiene los reportes por socio

    public static String[] ranking(RegistroDePrestamos r, int n) {
        return r.titulosMasPedidos(n);
    } // Obtienen el ranking de los n titulos más pedidos
}
