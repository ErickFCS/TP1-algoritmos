package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

public record FilaDeTitulo(String titulo, int prestamos) implements Comparable<FilaDeTitulo> {
    private static final String TITULO_VACIO = "titulo no puede estar vacio |";
    private static final String PRESTAMOS_NEGATIVO = "prestamos no puede ser negativo: %d |";

    public FilaDeTitulo {
        StringBuilder errores = new StringBuilder();

        if (titulo == null || titulo.isBlank()) {
            errores.append(TITULO_VACIO);
        }
        if (prestamos < 0) {
            errores.append(String.format(PRESTAMOS_NEGATIVO, prestamos));
        }

        if (!errores.isEmpty()) {
            throw new IllegalArgumentException(errores.toString());
        }
    }

    @Override
    public int compareTo(FilaDeTitulo otro) {
        int comparacion = Integer.compare(otro.prestamos, this.prestamos);
        if (comparacion == 0) {
            comparacion = this.titulo.compareTo(otro.titulo);
        }

        return comparacion;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null ||
                getClass() != o.getClass()) return false;
        FilaDeTitulo otro = (FilaDeTitulo) o;
        return this.compareTo(otro) == 0;
    }
}
