package repositorio;

import Modelo.MetaAhorro;
import java.util.*;

public class MetaAhorroRepositorio implements Repositorio<MetaAhorro, Integer> {
    private final Map<Integer, MetaAhorro> tabla = new HashMap<>();

    @Override
    public void guardar(MetaAhorro entidad) {
        tabla.put(entidad.getId(), entidad);
    }

    @Override
    public Optional<MetaAhorro> buscarPorId(Integer id) {
        return Optional.ofNullable(tabla.get(id));
    }

    @Override
    public List<MetaAhorro> listar() {
        return new ArrayList<>(tabla.values());
    }

    @Override
    public void eliminar(Integer id) {
        tabla.remove(id);
    }
}