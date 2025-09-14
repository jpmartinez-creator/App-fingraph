package Modelo;

import java.time.LocalDateTime;

public abstract class Transaccion {
    private int id;
    private LocalDateTime fecha;
    private double monto;
    private String categoria;
    private String descripcion;

    public Transaccion(int id, LocalDateTime fecha, double monto, String categoria, String descripcion) {
        this.id = id;
        this.fecha = fecha;
        this.monto = monto;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    public abstract String tipo();

    public int getId() {
        return id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public double getMonto() {
        return monto;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return tipo() + " [ID=" + id +
                ", Fecha=" + fecha +
                ", Monto=" + monto +
                ", Categoria=" + categoria +
                ", Descripción=" + descripcion + "]";
    }
}
