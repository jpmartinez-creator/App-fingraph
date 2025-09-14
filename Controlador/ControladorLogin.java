package Controlador;

import Modelo.Usuario;
import Servicio.UsuarioServicio;

import java.util.Optional;

public class ControladorLogin {
    private final UsuarioServicio usuarioServicio;

    public ControladorLogin(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    public boolean registrar(Usuario u) {
        usuarioServicio.registrarUsuario(u);
        return true;
    }

    public Optional<Usuario> loginPorCorreo(String correo) {
        return usuarioServicio.buscarPorCorreo(correo);
    }
}
