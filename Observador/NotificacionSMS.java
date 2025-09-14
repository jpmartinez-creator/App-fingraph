package Observador;


public class NotificacionSMS implements Observador {
    private final String numero;
    public NotificacionSMS(String numero) { this.numero = numero; }
    @Override public void actualizar(String mensaje) {
        System.out.println("📱 SMS a " + numero + ": " + mensaje);
    }
}
