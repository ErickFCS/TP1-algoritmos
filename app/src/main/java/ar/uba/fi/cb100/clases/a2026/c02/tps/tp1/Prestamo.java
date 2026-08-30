package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Prestamo(LocalDate retiro, int padron, String socio,
                       String isbn, String titulo, LocalDate devolucion) {

    // Valida en el constructor compacto. Un Prestamo mal formado NO debe existir.
    // - socio, isbn y titulo no pueden ser null ni vacios
    // - padron debe ser positivo
    // - devolucion puede ser null (pendiente), pero si no lo es,
    //   no puede ser anterior a retiro

    private static final int DIAS_PARA_VENCER = 14;
    private static final int MULTA_POR_DIA = 150;
    private static final int MULTA_MAXIMA = 3000;

    public Prestamo {
        if (socio.isBlank()) {
            throw new IllegalArgumentException("socio no puede estar vacio");
        }
        if (isbn.isBlank()) {
            throw new IllegalArgumentException("isdb no puede estar vacio");
        }
        if (titulo.isBlank()) {
            throw new IllegalArgumentException("titulo no puede estar vacio");
        }
        if (padron < 0) {
            throw new IllegalArgumentException("padron no puede ser negativo");
        }
        if (devolucion != null && devolucion.isBefore(retiro)) {
            throw new IllegalArgumentException("devolucion no puede ser anterior al retiro");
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

        return dias_de_atrazo;
    } // >= 0

    public int multa(LocalDate corte) {
        int multa = MULTA_POR_DIA * diasDeAtraso(corte);

        if (multa > MULTA_MAXIMA) {
            return MULTA_MAXIMA;
        }

        return multa;
    } // 150/dia, tope 3000
}
