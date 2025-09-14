package Modelo;

import java.time.LocalDate;

public class MetaAhorro {
    private int id;
    private String nombre;
    private double montoObjetivo;
    private double montoActual;
    private LocalDate fechaLimite;
    private String descripcion;

    public MetaAhorro(int id, String nombre, double montoObjetivo, double montoActual,
            LocalDate fechaLimite, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.montoObjetivo = montoObjetivo;
        this.montoActual = montoActual;
        this.fechaLimite = fechaLimite;
        this.descripcion = descripcion;
    }

    // GETTERS necesarios
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getMontoObjetivo() {
        return montoObjetivo;
    }

    public double getMontoActual() {
        return montoActual;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // SETTERS si son necesarios
    public void setMontoActual(double montoActual) {
        this.montoActual = montoActual;
    }

    public void agregarAhorro(double cantidad) {
        this.montoActual += cantidad;
    }

    public double getProgreso() {
        return (montoActual / montoObjetivo) * 100;
    }

    public boolean estaCompletada() {
        return montoActual >= montoObjetivo;
    }

    @Override
    public String toString() {
        return "MetaAhorro [id=" + id + ", nombre=" + nombre + ", montoObjetivo=" + montoObjetivo +
                ", montoActual=" + montoActual + ", fechaLimite=" + fechaLimite +
                ", descripcion=" + descripcion + "]";
    }
}
