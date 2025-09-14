package Modelo;

import java.time.LocalDateTime;

public class Reporte {
    private int id;
    private String tipo;     // p.ej. "Mensual", "PorCategoria"
    private String formato;  // p.ej. "PDF", "XLSX", "CSV"
    private LocalDateTime fechaGeneracion;

    public Reporte(int id, String tipo, String formato) {
        this.id = id;
        this.tipo = tipo;
        this.formato = formato;
        this.fechaGeneracion = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getFormato() { return formato; }
    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
    public void setFormato(String formato) { this.formato = formato; }
}
