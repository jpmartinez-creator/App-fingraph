package Observador;


public class NotificacionEmail implements Observador {
    private final String correo;
    public NotificacionEmail(String correo) { this.correo = correo; }
    @Override public void actualizar(String mensaje) {
        System.out.println("📧 Email a " + correo + ": " + mensaje);
    }
}
