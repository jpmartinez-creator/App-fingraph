package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Usuario {
    private int id;
    private String nombre;
    private String correo;
    private String contrasena;
    private List<MetaAhorro> metas = new ArrayList<>();
    private boolean premium; // 👈 nuevo atributo

    // Constructor actualizado con todos los campos necesarios
    public Usuario(int id, String nombre, String correo, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.premium = false; // por defecto, no es premium
    }

    // ✅ NUEVOS MÉTODOS
    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    // Métodos existentes...
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getContrasena() { return contrasena; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    // Métodos de metas...
    public void agregarMeta(MetaAhorro meta) {
        metas.add(meta);
    }

    public List<MetaAhorro> getMetas() {
        return new ArrayList<>(metas);
    }

    public boolean eliminarMeta(int idMeta) {
        return metas.removeIf(meta -> meta.getId() == idMeta);
    }

    public Optional<MetaAhorro> buscarMetaPorId(int idMeta) {
        return metas.stream()
                .filter(meta -> meta.getId() == idMeta)
                .findFirst();
    }

    public double getTotalAhorrado() {
        return metas.stream()
                .mapToDouble(MetaAhorro::getMontoActual)
                .sum();
    }

    public double getTotalObjetivo() {
        return metas.stream()
                .mapToDouble(MetaAhorro::getMontoObjetivo)
                .sum();
    }

    public int getMetasCompletadas() {
        return (int) metas.stream()
                .filter(MetaAhorro::estaCompletada)
                .count();
    }

    @Override
    public String toString() {
        return "Usuario [id=" + id +
                ", nombre=" + nombre +
                ", correo=" + correo +
                ", premium=" + premium +
                ", totalMetas=" + metas.size() +
                ", metasCompletadas=" + getMetasCompletadas() +
                ", totalAhorrado=$" + getTotalAhorrado() + "]";
    }
}
