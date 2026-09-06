package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

public record FilaDeSocio (int padron, String socio, int prestamos,
                          int diasDeAtraso, int multa, String estado) implements Comparable<FilaDeSocio> {
    private static final String SOCIO_VACIO = "socio no puede estar vacío |";
    private static final String ESTADO_VACIO = "estado no puede estar vacío |";
    private static final String PADRON_NEGATIVO = "padrón no puede ser negativo: %d |";
    private static final String PRESTAMOS_NEGATIVO = "prestamos no puede ser negativo: %d |";
    private static final String DIAS_DE_ATRASO_NEGATIVO = "días de atraso no puede ser negativo: %d |";
    private static final String MULTA_NEGATIVA = "multa no puede ser negativa: %d |";

    public FilaDeSocio {
        StringBuilder errores = new StringBuilder();

        if (socio == null || socio.isBlank()) {
            errores.append(SOCIO_VACIO);
        }
        if (estado == null || estado.isBlank()) {
            errores.append(ESTADO_VACIO);
        }
        if (padron < 0) {
            errores.append(String.format(PADRON_NEGATIVO, padron));
        }
        if (prestamos < 0) {
            errores.append(String.format(PRESTAMOS_NEGATIVO, padron));
        }
        if (diasDeAtraso < 0) {
            errores.append(String.format(DIAS_DE_ATRASO_NEGATIVO, padron));
        }
        if (multa < 0) {
            errores.append(String.format(MULTA_NEGATIVA, padron));
        }

        if (!errores.isEmpty()) {
            throw new IllegalArgumentException(errores.toString());
        }
    }

    @Override
    public int compareTo(FilaDeSocio otro) {
        int comparacion = Integer.compare(otro.multa, this.multa);
        if (comparacion == 0) {
            comparacion = this.socio.compareTo(otro.socio);
        }

        return comparacion;
    } // Compara multas de manera descendente y desempata por nombre alfabéticamente.
}
