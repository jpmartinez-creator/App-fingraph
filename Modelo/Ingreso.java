package Modelo;

import java.time.LocalDateTime;

public class Ingreso extends Transaccion {
    private String fuente;

    public Ingreso(int id, LocalDateTime fecha, double monto, String categoria, String descripcion, String fuente) {
        super(id, fecha, Math.abs(monto), categoria, descripcion);
        this.fuente = fuente;
    }

    @Override
    public String tipo() {
        return "Ingreso";
    }

    public String getFuente() {
        return fuente;
    }
}
