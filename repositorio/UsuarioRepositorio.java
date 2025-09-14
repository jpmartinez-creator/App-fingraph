package repositorio;

import Modelo.Usuario;
import java.util.*;

public class UsuarioRepositorio implements Repositorio<Usuario, Integer> {
    private final Map<Integer, Usuario> store = new HashMap<>();

    @Override
    public void guardar(Usuario entidad) {
        store.put(entidad.getId(), entidad);
    }

    @Override
    public Optional<Usuario> buscarPorId(Integer id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Usuario> listar() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void eliminar(Integer id) {
        store.remove(id);
    }

    public Optional<Usuario> buscarPorCorreo(String correo) {
        return store.values().stream()
                .filter(u -> u.getCorreo().equalsIgnoreCase(correo))
                .findFirst();
    }
}