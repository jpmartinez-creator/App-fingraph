package repositorio;

import java.util.List;
import java.util.Optional;

public interface Repositorio<T, ID> {
    void guardar(T entidad);

    Optional<T> buscarPorId(ID id);

    List<T> listar();

    void eliminar(ID id);
}