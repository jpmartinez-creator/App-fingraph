package Modelo;

import java.time.LocalDateTime;

public class Gasto extends Transaccion {
    private String metodoPago;

    public Gasto(int id, LocalDateTime fecha, double monto, String categoria, String descripcion, String metodoPago) {
        super(id, fecha, -Math.abs(monto), categoria, descripcion);
        this.metodoPago = metodoPago;
    }

    @Override
    public String tipo() {
        return "Gasto";
    }

    public String getMetodoPago() {
        return metodoPago;
    }
}
