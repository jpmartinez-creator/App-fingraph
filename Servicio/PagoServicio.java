package Servicio;

import Modelo.Transaccion;
import java.time.LocalDateTime;
import java.util.Scanner;

public class PagoServicio extends Transaccion {
    private String empresa;
    private String numeroReferencia;

    public PagoServicio(int id, LocalDateTime fecha, double monto, String categoria, String descripcion,
            String empresa, String numeroReferencia) {
        super(id, fecha, monto, categoria, descripcion);
        this.empresa = empresa;
        this.numeroReferencia = numeroReferencia;
    }

    public String getEmpresa() {
        return empresa;
    }

    public String getNumeroReferencia() {
        return numeroReferencia;
    }

    // Método para iniciar pago con MercadoPago
    public void pagarConMercadoPago() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== FORMULARIO DE PAGO MERCADO PAGO ===");
        System.out.print("Ingrese correo de MercadoPago: ");
        String correo = sc.nextLine();

        System.out.print("Ingrese número de celular asociado: ");
        String celular = sc.nextLine();

        System.out.print("Ingrese monto a pagar: ");
        double monto = sc.nextDouble();
        sc.nextLine();

        // Simulación del procesamiento
        System.out.println("\nProcesando pago con MercadoPago...");
        System.out.println("Correo: " + correo);
        System.out.println("Celular: " + celular);
        System.out.println("Monto: $" + monto);

        // Generar un código QR simulado
        String qrCode = generarCodigoQR();
        System.out.println("\nEscanee este código QR para completar el pago:");
        System.out.println(qrCode);

        System.out.println("✅ Pago procesado exitosamente con MercadoPago");
    }

    // Método para simular un QR en texto
    private String generarCodigoQR() {
        return "[ QR-" + System.currentTimeMillis() + " ]";
    }

    @Override
    public String tipo() {
        return "PAGO_MERCADOPAGO";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Empresa: " + empresa +
                ", Ref: " + numeroReferencia;
    }
}
