package util;

import Modelo.Reporte;

public class ExportadorExcel implements Exportador {
    @Override
    public void exportar(Reporte reporte, String ruta) {
        System.out.println("📊 Exportando reporte " + reporte.getTipo() + " a Excel en: " + ruta);
    }
}
