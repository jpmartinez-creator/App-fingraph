package Vista;

import Modelo.Usuario;
import javax.swing.*;
import java.awt.*;

public class VistaPremium extends JFrame {

    public VistaPremium(Usuario usuario) {
        setTitle("Contenido Premium - Fingraph");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblBienvenida = new JLabel("Bienvenido a Premium, " + usuario.getNombre() + "!");
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        lblBienvenida.setHorizontalAlignment(SwingConstants.CENTER);

        JTextArea txtContenido = new JTextArea(
                "✅ Acceso completo a la Academia\n" +
                "✅ Cursos exclusivos\n" +
                "✅ Simulador de inversiones\n" +
                "✅ Planificador financiero\n");
        txtContenido.setEditable(false);

        add(lblBienvenida, BorderLayout.NORTH);
        add(new JScrollPane(txtContenido), BorderLayout.CENTER);
    }
}
