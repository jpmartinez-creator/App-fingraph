package Modelo;

import java.time.LocalDateTime;

public class Notificacion {
    private int id;
    private String mensaje;
    private LocalDateTime fecha;
    private boolean leida;

    public Notificacion(int id, String mensaje) {
        this.id = id;
        this.mensaje = mensaje;
        this.fecha = LocalDateTime.now();
        this.leida = false;
    }

    public void marcarComoLeida() {
        leida = true;
    }

    public String getMensaje() {
        return mensaje;
    }

    @Override
    public String toString() {
        return "[" + fecha + "] " + mensaje + (leida ? " (leída)" : "");
    }
}
