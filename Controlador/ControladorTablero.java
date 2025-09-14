package Controlador;

import Modelo.Transaccion;
import Modelo.Usuario;
import Servicio.TransaccionServicio;

public class ControladorTablero {
    private final TransaccionServicio transaccionServicio;

    public ControladorTablero(TransaccionServicio transaccionServicio) {
        this.transaccionServicio = transaccionServicio;
    }

    public void agregarTransaccion(Usuario usuario, Transaccion t) {
        transaccionServicio.registrarTransaccion(t);
    }

    public double obtenerBalance(Usuario usuario) {
        return transaccionServicio.calcularBalance();
    }
}
