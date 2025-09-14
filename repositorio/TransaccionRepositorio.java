package repositorio;

import Modelo.Transaccion;
import java.util.*;

public class TransaccionRepositorio {
    private Map<Integer, Transaccion> transacciones = new HashMap<>();

    public void guardar(Transaccion transaccion) {
        transacciones.put(transaccion.getId(), transaccion);
    }

    public Optional<Transaccion> buscarPorId(int id) {
        return Optional.ofNullable(transacciones.get(id));
    }

    public void eliminar(int id) {
        transacciones.remove(id);
    }
}