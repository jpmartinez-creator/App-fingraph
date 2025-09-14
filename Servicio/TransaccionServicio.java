package Servicio;

import Modelo.Transaccion;
import Observador.Sujeto;
import Observador.Observador;
import repositorio.TransaccionRepositorio;

import java.util.ArrayList;
import java.util.List;

public class TransaccionServicio implements Sujeto {
    private final List<Observador> observadores = new ArrayList<>();
    private final List<Transaccion> transacciones = new ArrayList<>();
    private final TransaccionRepositorio repositorio;

    public TransaccionServicio(TransaccionRepositorio repo) {
        this.repositorio = repo;
    }

    public void registrarTransaccion(Transaccion t) {
        transacciones.add(t);
        repositorio.guardar(t);
        notificarObservadores("Se registró transacción: " + t.getDescripcion() + " (" + t.getMonto() + ")");
    }

    public double calcularBalance() {
        return transacciones.stream().mapToDouble(Transaccion::getMonto).sum();
    }

    public List<Transaccion> listar() {
        return new ArrayList<>(transacciones);
    }

    // Métodos del patrón Sujeto
    @Override
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void eliminarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores(String mensaje) {
        for (Observador o : observadores) {
            o.actualizar(mensaje);
        }
    }
}
