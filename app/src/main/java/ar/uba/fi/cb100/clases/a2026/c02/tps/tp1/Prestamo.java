package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import java.time.LocalDate;

public record Prestamo(LocalDate retiro, int padron, String socio,
                       String isbn, String titulo, LocalDate devolucion) {

    // Valida en el constructor compacto. Un Prestamo mal formado NO debe existir.
    // - socio, isbn y titulo no pueden ser null ni vacios
    // - padron debe ser positivo
    // - devolucion puede ser null (pendiente), pero si no lo es,
    //   no puede ser anterior a retiro

    public boolean estaPendiente() { ... }
    public LocalDate vencimiento() { ... }           // retiro + 14 dias
    public int diasDeAtraso(LocalDate corte) { ... } // >= 0
    public int multa(LocalDate corte) { ... }        // 150/dia, tope 3000
}
