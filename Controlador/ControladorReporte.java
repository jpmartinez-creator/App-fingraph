package Controlador;

import Modelo.Reporte;
import Servicio.ReporteServicio;
import util.Exportador;

public class ControladorReporte {
    private final ReporteServicio reporteServicio;

    public ControladorReporte(ReporteServicio reporteServicio) {
        this.reporteServicio = reporteServicio;
    }

    public Reporte generar(int id, String tipo, String formato) {
        return reporteServicio.generarReporte(id, tipo, formato);
    }

    public void exportar(Reporte r, Exportador exportador, String ruta) {
        reporteServicio.exportar(r, exportador, ruta);
    }
}

