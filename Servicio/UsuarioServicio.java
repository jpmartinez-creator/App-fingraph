package Servicio;

import Modelo.Usuario;
import repositorio.UsuarioRepositorio;
import java.util.Optional;

public class UsuarioServicio {

    private final UsuarioRepositorio repo;

    public UsuarioServicio(UsuarioRepositorio repo) {
        this.repo = repo;
    }

    public void registrarUsuario(Usuario u) {
        repo.guardar(u);
    }

    public Optional<Usuario> buscarPorCorreo(String correo) {
        return repo.buscarPorCorreo(correo);
    }
}
