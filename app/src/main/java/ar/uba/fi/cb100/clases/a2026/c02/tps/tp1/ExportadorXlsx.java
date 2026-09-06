package ar.uba.fi.cb100.clases.a2026.c02.tps.tp1;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;

public class ExportadorXlsx implements ExportadorDeReporte{
    private static final String EXTENSION = "xlsx";

    private void construirResumen(FilaDeSocio[] filas, Workbook libro) {
        Sheet hoja = libro.createSheet("Multas");
        CellStyle negrita = libro.createCellStyle();
        Font f = libro.createFont();
        f.setBold(true);
        negrita.setFont(f);

        String[] encabezados = {"Padron", "Socio", "Prestamos", "DiasAtraso", "Multa", "Estado"};
        Row cab = hoja.createRow(0);
        for (int c = 0; c < encabezados.length; c++) {
            Cell celda = cab.createCell(c);
            celda.setCellValue(encabezados[c]);
            celda.setCellStyle(negrita);
        }

        Row linea = null;
        Cell celda = null;
        for (int c = 0; c < filas.length; c++) {
            FilaDeSocio fila = filas[c];
            linea = hoja.createRow(c + 1);
            celda = linea.createCell(0);
            celda.setCellValue(fila.padron());
            celda = linea.createCell(1);
            celda.setCellValue(fila.socio());
            celda = linea.createCell(2);
            celda.setCellValue(fila.prestamos());
            celda = linea.createCell(3);
            celda.setCellValue(fila.diasDeAtraso());
            celda = linea.createCell(4);
            celda.setCellValue(fila.multa());
            celda = linea.createCell(5);
            celda.setCellValue(fila.estado());
        }

        for (int c = 0; c < encabezados.length; c++) hoja.autoSizeColumn(c);
    }

    public void exportar(FilaDeSocio[] filas, Path destino) throws IOException {
        try (Workbook libro = new XSSFWorkbook()) {

            construirResumen(filas, libro);

            try (FileOutputStream out = new FileOutputStream(destino.toFile())) {
                libro.write(out);
            }
        }
    }

    public void exportar(FilaDeSocio[] filas, String[] ranking, Path destino) throws IOException {
        exportar(filas, destino);
    }

    public String extension() {
        return EXTENSION;
    }   // "txt", "csv", ...
}
