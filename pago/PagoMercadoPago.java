package pago;

import Modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import Vista.VistaPremium;

public class PagoMercadoPago implements Pago {

    private String dato;

    public PagoMercadoPago(String dato) {
        this.dato = dato;
    }

    @Override
    public void procesarPago(double monto, Usuario usuario) {
        JFrame frame = new JFrame("Pago con MercadoPago");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();

        JLabel lblCorreo = new JLabel("Correo:");
        JTextField txtCorreo = new JTextField();

        JLabel lblMonto = new JLabel("Monto:");
        JTextField txtMonto = new JTextField(String.valueOf(monto));
        txtMonto.setEditable(false);

        JButton btnPagar = new JButton("Generar QR");

        btnPagar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (nombre.isEmpty() || correo.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Por favor complete todos los campos",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String qrCode = generarQR(nombre, correo, monto);

            JOptionPane.showMessageDialog(frame,
                    "✅ Pago generado\n\n" + qrCode,
                    "MercadoPago", JOptionPane.INFORMATION_MESSAGE);

            // 👉 Marcar usuario como Premium
            usuario.setPremium(true);

            frame.dispose();

            // 👉 Abrir vista premium
            SwingUtilities.invokeLater(() -> new VistaPremium(usuario).setVisible(true));
        });

        frame.add(lblNombre);
        frame.add(txtNombre);
        frame.add(lblCorreo);
        frame.add(txtCorreo);
        frame.add(lblMonto);
        frame.add(txtMonto);
        frame.add(new JLabel(""));
        frame.add(btnPagar);

        frame.setVisible(true);
    }

    private String generarQR(String nombre, String correo, double monto) {
        return "###########\n" +
                "#  MP QR  #\n" +
                "# Nombre: " + nombre + "\n" +
                "# Correo: " + correo + "\n" +
                "# Monto: $" + monto + "\n" +
                "###########";
    }
}
