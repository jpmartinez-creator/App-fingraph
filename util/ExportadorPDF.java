package util;

import Modelo.Reporte;

public class ExportadorPDF implements Exportador {
    @Override
    public void exportar(Reporte reporte, String ruta) {
        System.out.println("📝 Exportando reporte " + reporte.getTipo() + " a PDF en: " + ruta);
    }
}
