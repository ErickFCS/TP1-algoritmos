package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

public interface RegistroDePrestamos {
    void registrar(Prestamo p);
    int cantidad();
    Prestamo obtener(int i);              // IndexOutOfBoundsException si i es invalido
    int[] padrones();                     // sin repetidos, en orden de aparición
    Prestamo[] prestamosDe(int padron);   // arreglo vacío si no hay ninguno
    String[] titulosMasPedidos(int n);    // los n mas pedidos, desempate alfabético
}
