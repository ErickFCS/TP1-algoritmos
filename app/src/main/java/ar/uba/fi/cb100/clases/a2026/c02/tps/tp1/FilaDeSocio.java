package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

public record FilaDeSocio (int padron, String socio, int prestamos,
                          int diasDeAtraso, int multa, String estado) implements Comparable<FilaDeSocio> {
    private static final String SOCIO_VACIO = "socio no puede estar vacio |";
    private static final String ESTADO_VACIO = "socio no puede estar vacio |";
    private static final String PADRON_NEGATIVO = "padron no puede ser negativo: %d |";
    private static final String PRESTAMOS_NEGATIVO = "padron no puede ser negativo: %d |";
    private static final String DIAS_DE_ATRAZO_NEGATIVO = "padron no puede ser negativo: %d |";
    private static final String MULTA_NEGATIVA = "padron no puede ser negativo: %d |";

    private static final String FORMATO_STRING = "%d\t%s\t%d\t%d\t%d\t%s";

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
            errores.append(String.format(DIAS_DE_ATRAZO_NEGATIVO, padron));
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
    }

    @Override
    public boolean equals(Object o) {
        if (o == null ||
                getClass() != o.getClass()) return false;
        FilaDeSocio otro = (FilaDeSocio) o;
        return this.compareTo(otro) == 0;
    }

    @Override
    public String toString() {
        return String.format(FORMATO_STRING, padron, socio, prestamos, diasDeAtraso, multa, estado);
    }
}
