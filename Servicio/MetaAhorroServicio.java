package Servicio;

import Modelo.MetaAhorro;
import Modelo.Usuario;
import repositorio.MetaAhorroRepositorio;

public class MetaAhorroServicio {
    private final MetaAhorroRepositorio repositorio;

    public MetaAhorroServicio(MetaAhorroRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void crearMeta(Usuario usuario, MetaAhorro meta) {
        usuario.agregarMeta(meta);
        repositorio.guardar(meta);
    }

    public void aportarAhorro(MetaAhorro meta, double monto) {
        meta.agregarAhorro(monto);
    }
}
