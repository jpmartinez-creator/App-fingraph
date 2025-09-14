package Modelo;

import java.time.LocalDate;

public class Suscripcion {
    private int id;
    private String nombreServicio;
    private double costoMensual;
    private LocalDate fechaInicio;
    private Usuario usuario;

    public Suscripcion(int id, String nombreServicio, double costoMensual, LocalDate fechaInicio, Usuario usuario) {
        this.id = id;
        this.nombreServicio = nombreServicio;
        this.costoMensual = costoMensual;
        this.fechaInicio = fechaInicio;
        this.usuario = usuario;
    }

    public double calcularCostoAnual() {
        return costoMensual * 12;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }

    public double getCostoMensual() { return costoMensual; }
    public void setCostoMensual(double costoMensual) { this.costoMensual = costoMensual; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
