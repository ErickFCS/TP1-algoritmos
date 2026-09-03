package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Prestamo(LocalDate retiro, int padron, String socio,
                       String isbn, String titulo, LocalDate devolucion) {

    private static final String SOCIO_VACIO = "socio no puede estar vacio |";
    private static final String RETIRO_VACIO = "retiro no puede estar vacio |";
    private static final String ISBN_VACIO = "isbn no puede estar vacio |";
    private static final String TITULO_VACIO = "titulo no puede estar vacio |";
    private static final String PADRON_NO_POSITIVO = "padron debe ser positivo: %d |";
    private static final String DEVOLUCION_SIN_RETIRO = "la devolucion no puede ser anterior al retiro: %s < %s |";

    private static final int DIAS_PARA_VENCER = 14;
    private static final int MULTA_POR_DIA = 150;
    private static final int MULTA_MAXIMA = 3000;

    public Prestamo {
        StringBuilder errores = new StringBuilder();

        if (retiro == null) {
            errores.append(RETIRO_VACIO);
        }
        if (socio == null || socio.isBlank()) {
            errores.append(SOCIO_VACIO);
        }
        if (isbn == null || isbn.isBlank()) {
            errores.append(ISBN_VACIO);
        }
        if (titulo == null || titulo.isBlank()) {
            errores.append(TITULO_VACIO);
        }
        if (padron <= 0) {
            errores.append(String.format(PADRON_NO_POSITIVO, padron));
        }
        if (retiro != null && devolucion != null && devolucion.isBefore(retiro)) {
            errores.append(String.format(DEVOLUCION_SIN_RETIRO, devolucion, retiro));
        }

        if (!errores.isEmpty()) {
            throw new IllegalArgumentException(errores.toString());
        }
    }

    public boolean estaPendiente() {
        return devolucion == null;
    }

    public LocalDate vencimiento() {
        return retiro.plusDays(DIAS_PARA_VENCER);
    }

    public int diasDeAtraso(LocalDate corte) {
        int dias_de_atrazo = 0;
        if (estaPendiente()) {
            dias_de_atrazo = (int) ChronoUnit.DAYS.between(vencimiento(), corte);
        } else {
            dias_de_atrazo = (int) ChronoUnit.DAYS.between(vencimiento(), devolucion);
        }

        return Math.max(dias_de_atrazo, 0);
    } // >= 0

    public int multa(LocalDate corte) {
        int multa = MULTA_POR_DIA * diasDeAtraso(corte);

        return Math.min(multa, MULTA_MAXIMA);
    } // 150/dia, tope 3000
}
