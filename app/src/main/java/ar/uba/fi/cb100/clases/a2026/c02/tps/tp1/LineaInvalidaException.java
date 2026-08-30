package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

public class LineaInvalidaException extends RuntimeException {
    private static final String FORMATO = "\tlinea: %d: %s";

    private final int numeroDeLinea;

    public LineaInvalidaException(int numeroDeLinea, String motivo) {
        super(String.format(FORMATO, numeroDeLinea, motivo));
        this.numeroDeLinea = numeroDeLinea;
    }

    public int numeroDeLinea() {
        return numeroDeLinea;
    }
}
