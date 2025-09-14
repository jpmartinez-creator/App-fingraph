package pago;

public class FabricaPago {
    public static Pago crearPago(String tipo, String dato) {
        return switch (tipo.toLowerCase()) {
            case "Mercado Pago" -> new PagoMercadoPago(dato);
            default -> throw new IllegalArgumentException("Método de pago no soportado");
        };
    }
}
