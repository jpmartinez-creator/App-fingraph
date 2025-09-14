package repositorio;

import Modelo.Reporte;
import java.util.*;

public class ReporteRepositorio implements Repositorio<Reporte, Integer> {
    private final Map<Integer, Reporte> tabla = new HashMap<>();

    @Override public void guardar(Reporte entidad) { tabla.put(entidad.getId(), entidad); }
    @Override public Optional<Reporte> buscarPorId(Integer id) { return Optional.ofNullable(tabla.get(id)); }
    @Override public List<Reporte> listar() { return new ArrayList<>(tabla.values()); }
    @Override public void eliminar(Integer id) { tabla.remove(id); }
}
