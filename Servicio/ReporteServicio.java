package Servicio;

import Modelo.Reporte;
import util.Exportador;

import repositorio.ReporteRepositorio;

public class ReporteServicio {
    private final ReporteRepositorio repositorio;

    public ReporteServicio(ReporteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Reporte generarReporte(int id, String tipo, String formato) {
        Reporte r = new Reporte(id, tipo, formato);
        repositorio.guardar(r);
        return r;
    }

    public void exportar(Reporte r, Exportador exportador, String ruta) {
        exportador.exportar(r, ruta);
    }
}
