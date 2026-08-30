package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

public interface ExportadorDeReporte {
    void exportar(FilaDeSocio[] filas, Path destino) throws IOException;
    String extension();   // "txt", "csv", ...
}
