package Observador;


public class NotificacionPush implements Observador {
    private final String dispositivo;
    public NotificacionPush(String dispositivo) { this.dispositivo = dispositivo; }
    @Override public void actualizar(String mensaje) {
        System.out.println("🔔 Push a " + dispositivo + ": " + mensaje);
    }
}
