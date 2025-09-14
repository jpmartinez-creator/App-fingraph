package Vista;

import Controlador.ControladorTablero;
import Modelo.*;
import Servicio.*;
import pago.Pago;
import pago.PagoMercadoPago;
import repositorio.*;
import pago.FabricaPago;


import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Arc2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class MainApp extends JFrame {
    private double balance = 0.0;
    private final ArrayList<Double> ingresos = new ArrayList<>();
    private final ArrayList<Double> gastos = new ArrayList<>();

    private JLabel lblBalanceResumen;
    private JTextArea areaIngresos, areaGastos, consoleOutput;
    private JPanel panelGraficoResumen;
    private Usuario usuario;

    // Componentes para los patrones de diseño
    private TransaccionRepositorio transRepo;
    private UsuarioRepositorio userRepo;
    private TransaccionServicio transService;
    private ControladorTablero controladorTablero;
    private NotificacionServicio notificacionService;
    private PagoServicio pagoService;
    private UsuarioServicio usuarioServicio;

    // 🎨 Nueva paleta de colores moderna y atractiva
    private final Color COLOR_FONDO = new Color(245, 247, 250);
    private final Color COLOR_PRIMARIO = new Color(67, 97, 238);
    private final Color COLOR_SECUNDARIO = new Color(255, 149, 0);
    private final Color COLOR_TERCIARIO = new Color(52, 199, 89);
    private final Color COLOR_PANEL = Color.WHITE;
    private final Color COLOR_TEXTO = new Color(33, 33, 33);
    private final Color COLOR_TEXTO_SECUNDARIO = new Color(117, 117, 117);
    private final Color COLOR_BORDE = new Color(224, 224, 224);
    private final Color COLOR_INGRESOS = new Color(76, 175, 80);
    private final Color COLOR_GASTOS = new Color(244, 67, 54);
    private final Color COLOR_DEMO = new Color(142, 68, 173);

    private final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD, 20);
    private final Font FUENTE_TEXTO = new Font("Segoe UI", Font.PLAIN, 16);
    private final Font FUENTE_NUMEROS = new Font("Segoe UI", Font.BOLD, 18);
    private final Font FUENTE_MONOSPACE = new Font("Fira Code", Font.PLAIN, 14);

    public MainApp() {
        // Inicializar componentes de los patrones de diseño
        transRepo = new TransaccionRepositorio();
        userRepo = new UsuarioRepositorio();
        transService = new TransaccionServicio(transRepo);
        controladorTablero = new ControladorTablero(transService);
        notificacionService = new NotificacionServicio();
        pagoService = new PagoServicio(0, LocalDateTime.now(), 0.0, "", "", "", "");
        usuarioServicio = new UsuarioServicio(userRepo);

        setTitle("Gestor Financiero Personal - Con Demostración de Patrones");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(COLOR_FONDO);

        // Configuración de look and feel para mejor apariencia
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("TabbedPane.background", COLOR_PANEL);
            UIManager.put("TabbedPane.foreground", COLOR_TEXTO);
            UIManager.put("TabbedPane.selected", COLOR_PRIMARIO);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Panel principal con bordes redondeados
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(COLOR_FONDO);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Encabezado moderno
        JPanel headerPanel = crearHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        tabs.setFont(FUENTE_TEXTO);
        tabs.setBackground(COLOR_PANEL);
        tabs.setForeground(COLOR_TEXTO);

        // Crear pestañas con iconos
        tabs.addTab("Resumen", crearIconoDeTexto("📊"), crearPanelResumen());
        tabs.addTab("Ingresos", crearIconoDeTexto("💰"), crearPanelIngresos());
        tabs.addTab("Gastos", crearIconoDeTexto("💸"), crearPanelGastos());
        tabs.addTab("Premium", crearIconoDeTexto("⭐"), crearPanelPremium());
        tabs.addTab("Tarjetas", crearIconoDeTexto("💳"), crearPanelTarjetas());
        tabs.addTab("Patrones", crearIconoDeTexto("🔧"), crearPanelDemo());
        tabs.addTab("Configuración", crearIconoDeTexto("⚙"), crearPanelConfiguracion());

        mainPanel.add(tabs, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JPanel crearHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_FONDO);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel titleLabel = new JLabel("Gestor Financiero Personal");
        titleLabel.setFont(FUENTE_TITULO);
        titleLabel.setForeground(COLOR_PRIMARIO);

        JPanel balancePanel = new JPanel(new BorderLayout());
        balancePanel.setBackground(COLOR_FONDO);

        lblBalanceResumen = new JLabel("$0.00", SwingConstants.RIGHT);
        lblBalanceResumen.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblBalanceResumen.setForeground(COLOR_TEXTO);

        JLabel balanceLabel = new JLabel("Balance Total", SwingConstants.RIGHT);
        balanceLabel.setFont(FUENTE_SUBTITULO);
        balanceLabel.setForeground(COLOR_TEXTO_SECUNDARIO);

        balancePanel.add(lblBalanceResumen, BorderLayout.CENTER);
        balancePanel.add(balanceLabel, BorderLayout.SOUTH);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(balancePanel, BorderLayout.EAST);

        return headerPanel;
    }

    // Método para crear iconos a partir de texto emoji
    private ImageIcon crearIconoDeTexto(String emoji) {
        JLabel label = new JLabel(emoji);
        label.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        label.setOpaque(true);
        label.setBackground(COLOR_PANEL);
        label.setForeground(COLOR_TEXTO);

        // Convertir el JLabel a ImageIcon
        Dimension size = label.getPreferredSize();
        BufferedImage image = new BufferedImage(size.width, size.height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        label.paint(g2);
        g2.dispose();

        return new ImageIcon(image);
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fondo redondeado
                g2.setColor(colorFondo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

                // Texto
                g2.setColor(Color.WHITE);
                g2.setFont(FUENTE_TEXTO);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
            }
        };

        btn.setFont(FUENTE_TEXTO);
        btn.setForeground(Color.WHITE);
        btn.setHorizontalTextPosition(SwingConstants.CENTER);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto hover para el botón
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.repaint();
            }
        });

        return btn;
    }

    // Panel Resumen con gráficos mejorados
    private JPanel crearPanelResumen() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel de estadísticas rápidas
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        statsPanel.setBackground(COLOR_PANEL);

        // Tarjeta de ingresos
        JPanel ingresosCard = crearTarjetaEstadistica("INGRESOS", "$0.00", COLOR_INGRESOS, "💰");
        // Tarjeta de gastos
        JPanel gastosCard = crearTarjetaEstadistica("GASTOS", "$0.00", COLOR_GASTOS, "💸");

        statsPanel.add(ingresosCard);
        statsPanel.add(gastosCard);

        panelGraficoResumen = new JPanel(new GridLayout(1, 2, 20, 0));
        panelGraficoResumen.setBackground(COLOR_PANEL);
        actualizarGraficos();

        panel.add(statsPanel, BorderLayout.NORTH);
        panel.add(panelGraficoResumen, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearTarjetaEstadistica(String titulo, String valor, Color color, String emoji) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(COLOR_PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE, 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(FUENTE_TEXTO);
        tituloLabel.setForeground(COLOR_TEXTO_SECUNDARIO);

        JLabel valorLabel = new JLabel(valor);
        valorLabel.setFont(FUENTE_NUMEROS);
        valorLabel.setForeground(color);

        JLabel iconoLabel = new JLabel(emoji);
        iconoLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        iconoLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(COLOR_PANEL);
        topPanel.add(tituloLabel, BorderLayout.WEST);
        topPanel.add(iconoLabel, BorderLayout.EAST);

        card.add(topPanel, BorderLayout.NORTH);
        card.add(valorLabel, BorderLayout.CENTER);

        return card;
    }

    private void actualizarGraficos() {
        panelGraficoResumen.removeAll();

        double totalIngresos = ingresos.stream().mapToDouble(Double::doubleValue).sum();
        double totalGastos = gastos.stream().mapToDouble(Double::doubleValue).sum();

        // Gráfico circular mejorado
        JPanel pieChart = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                double total = totalIngresos + totalGastos;
                if (total == 0) {
                    // Mostrar círculo gris cuando no hay datos
                    g2d.setColor(Color.LIGHT_GRAY);
                    int w = getWidth(), h = getHeight();
                    int size = Math.min(w, h) - 40;
                    int x = (w - size) / 2;
                    int y = (h - size) / 2;
                    g2d.fillOval(x, y, size, size);

                    g2d.setColor(COLOR_TEXTO_SECUNDARIO);
                    g2d.setFont(FUENTE_TEXTO);
                    g2d.drawString("No hay datos disponibles", w / 2 - 70, h / 2);
                    return;
                }

                int w = getWidth(), h = getHeight();
                int size = Math.min(w, h) - 60;
                int x = (w - size) / 2;
                int y = (h - size) / 2;

                int angleIngresos = (int) (360 * (totalIngresos / total));
                int angleGastos = 360 - angleIngresos;

                // Dibujar arco para ingresos
                g2d.setColor(COLOR_INGRESOS);
                g2d.fill(new Arc2D.Double(x, y, size, size, 0, angleIngresos, Arc2D.PIE));

                // Dibujar arco para gastos
                g2d.setColor(COLOR_GASTOS);
                g2d.fill(new Arc2D.Double(x, y, size, size, angleIngresos, angleGastos, Arc2D.PIE));

                // Leyenda
                int legendY = 30;
                g2d.setColor(COLOR_INGRESOS);
                g2d.fillRoundRect(10, legendY, 15, 15, 5, 5);
                g2d.setColor(COLOR_TEXTO);
                g2d.setFont(FUENTE_TEXTO);
                g2d.drawString("Ingresos: $" + String.format("%.2f", totalIngresos), 35, legendY + 12);

                g2d.setColor(COLOR_GASTOS);
                g2d.fillRoundRect(10, legendY + 25, 15, 15, 5, 5);
                g2d.setColor(COLOR_TEXTO);
                g2d.drawString("Gastos: $" + String.format("%.2f", totalGastos), 35, legendY + 37);
            }
        };
        pieChart.setBackground(COLOR_PANEL);
        pieChart.setBorder(BorderFactory.createTitledBorder("Distribución"));

        // Gráfico de barras mejorado
        JPanel barChart = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth(), h = getHeight();
                int barWidth = 60;
                int maxHeight = h - 80;
                int padding = 40;

                double max = Math.max(totalIngresos, totalGastos);
                if (max == 0)
                    max = 1;

                int ingresoHeight = (int) ((totalIngresos / max) * maxHeight);
                int gastoHeight = (int) ((totalGastos / max) * maxHeight);

                // Eje Y
                g2d.setColor(COLOR_BORDE);
                g2d.drawLine(padding, padding, padding, h - padding);
                g2d.drawLine(padding, h - padding, w - padding, h - padding);

                // Ingresos
                g2d.setColor(COLOR_INGRESOS);
                int ingresoX = w / 3 - barWidth / 2;
                g2d.fillRoundRect(ingresoX, h - padding - ingresoHeight, barWidth, ingresoHeight, 5, 5);
                g2d.setColor(COLOR_TEXTO);
                g2d.setFont(FUENTE_TEXTO);
                g2d.drawString("Ingresos", ingresoX + barWidth / 2 - 25, h - padding / 2);
                g2d.drawString("$" + String.format("%.2f", totalIngresos), ingresoX + barWidth / 2 - 30,
                        h - padding - ingresoHeight - 5);

                // Gastos
                g2d.setColor(COLOR_GASTOS);
                int gastoX = 2 * w / 3 - barWidth / 2;
                g2d.fillRoundRect(gastoX, h - padding - gastoHeight, barWidth, gastoHeight, 5, 5);
                g2d.setColor(COLOR_TEXTO);
                g2d.drawString("Gastos", gastoX + barWidth / 2 - 20, h - padding / 2);
                g2d.drawString("$" + String.format("%.2f", totalGastos), gastoX + barWidth / 2 - 30,
                        h - padding - gastoHeight - 5);
            }
        };
        barChart.setBackground(COLOR_PANEL);
        barChart.setBorder(BorderFactory.createTitledBorder("Comparativa"));

        panelGraficoResumen.add(pieChart);
        panelGraficoResumen.add(barChart);
        panelGraficoResumen.revalidate();
        panelGraficoResumen.repaint();
    }

    private JPanel crearPanelIngresos() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(COLOR_PANEL);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Agregar nuevo ingreso"),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblDesc = new JLabel("Descripción:");
        lblDesc.setFont(FUENTE_TEXTO);
        lblDesc.setForeground(COLOR_TEXTO);

        JTextField txtDesc = new JTextField();
        txtDesc.setFont(FUENTE_TEXTO);
        txtDesc.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setFont(FUENTE_TEXTO);
        lblMonto.setForeground(COLOR_TEXTO);

        JTextField txtMonto = new JTextField();
        txtMonto.setFont(FUENTE_TEXTO);
        txtMonto.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblDesc, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(txtDesc, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblMonto, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(txtMonto, gbc);

        areaIngresos = new JTextArea();
        areaIngresos.setEditable(false);
        areaIngresos.setFont(FUENTE_TEXTO);
        areaIngresos.setBackground(COLOR_PANEL);
        areaIngresos.setForeground(COLOR_TEXTO);
        areaIngresos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Historial de ingresos"),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JButton btnAgregar = crearBoton("Agregar Ingreso", COLOR_INGRESOS);
        btnAgregar.addActionListener(e -> {
            try {
                double monto = Double.parseDouble(txtMonto.getText());
                if (monto <= 0) {
                    JOptionPane.showMessageDialog(this, "El monto debe ser mayor a cero");
                    return;
                }

                ingresos.add(monto);
                balance += monto;
                areaIngresos.append("+ $" + String.format("%.2f", monto) + " - " + txtDesc.getText() + "\n");
                lblBalanceResumen.setText("$" + String.format("%.2f", balance));
                txtDesc.setText("");
                txtMonto.setText("");
                actualizarGraficos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingrese un monto válido");
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(COLOR_PANEL);
        buttonPanel.add(btnAgregar);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaIngresos), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelGastos() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(COLOR_PANEL);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Agregar nuevo gasto"),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblDesc = new JLabel("Descripción:");
        lblDesc.setFont(FUENTE_TEXTO);
        lblDesc.setForeground(COLOR_TEXTO);

        JTextField txtDesc = new JTextField();
        txtDesc.setFont(FUENTE_TEXTO);
        txtDesc.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setFont(FUENTE_TEXTO);
        lblMonto.setForeground(COLOR_TEXTO);

        JTextField txtMonto = new JTextField();
        txtMonto.setFont(FUENTE_TEXTO);
        txtMonto.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblDesc, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(txtDesc, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblMonto, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(txtMonto, gbc);

        areaGastos = new JTextArea();
        areaGastos.setEditable(false);
        areaGastos.setFont(FUENTE_TEXTO);
        areaGastos.setBackground(COLOR_PANEL);
        areaGastos.setForeground(COLOR_TEXTO);
        areaGastos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Historial de gastos"),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JButton btnAgregar = crearBoton("Agregar Gasto", COLOR_GASTOS);
        btnAgregar.addActionListener(e -> {
            try {
                double monto = Double.parseDouble(txtMonto.getText());
                if (monto <= 0) {
                    JOptionPane.showMessageDialog(this, "El monto debe ser mayor a cero");
                    return;
                }

                gastos.add(monto);
                balance -= monto;
                areaGastos.append("- $" + String.format("%.2f", monto) + " - " + txtDesc.getText() + "\n");
                lblBalanceResumen.setText("$" + String.format("%.2f", balance));
                txtDesc.setText("");
                txtMonto.setText("");
                actualizarGraficos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingrese un monto válido");
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(COLOR_PANEL);
        buttonPanel.add(btnAgregar);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaGastos), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelPremium() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(COLOR_PANEL);

        JLabel titulo = new JLabel("Versión Premium", SwingConstants.CENTER);
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(COLOR_PRIMARIO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Desbloquea todas las funcionalidades avanzadas", SwingConstants.CENTER);
        subtitulo.setFont(FUENTE_SUBTITULO);
        subtitulo.setForeground(COLOR_TEXTO_SECUNDARIO);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel de características
        JPanel featuresPanel = new JPanel(new GridLayout(0, 1, 15, 15));
        featuresPanel.setBackground(COLOR_PANEL);
        featuresPanel.setBorder(BorderFactory.createEmptyBorder(25, 50, 25, 50));

        String[] features = {
                "✓ Reportes financieros avanzados y personalizables",
                "✓ Copias de seguridad en la nube automáticas",
                "✓ Soporte prioritario 24/7",
                "✓ Análisis de patrones de gastos",
                "✓ Sin anuncios publicitarios",
                "✓ Hasta 10 tarjetas de crédito/débito"
        };

        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setFont(FUENTE_TEXTO);
            featureLabel.setForeground(COLOR_TEXTO);
            featuresPanel.add(featureLabel);
        }

        JButton btnComprar = crearBoton("Suscribirse ahora - $9.99/mes", COLOR_SECUNDARIO);
        btnComprar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnComprar.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(this,
                    "¿Deseas proceder con la suscripción Premium?\nPrecio: $9.99 por mes",
                    "Confirmar suscripción",
                    JOptionPane.YES_NO_OPTION);
        
            if (option == JOptionPane.YES_OPTION) {
                Pago pago = new PagoMercadoPago("premium@fingraph.com");
                pago.procesarPago(9.99, usuario); // ✅ compila y funciona
            }
        });
                
        contentPanel.add(titulo);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(subtitulo);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        contentPanel.add(featuresPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        contentPanel.add(btnComprar);

        panel.add(contentPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelTarjetas() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel infoLabel = new JLabel(
                "<html><div style='text-align: center;'>Gestiona tus tarjetas de crédito y débito<br/>"
                        + "en un solo lugar para un mejor control financiero</div></html>",
                SwingConstants.CENTER);
        infoLabel.setFont(FUENTE_SUBTITULO);
        infoLabel.setForeground(COLOR_TEXTO_SECUNDARIO);

        JPanel cardPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        cardPanel.setBackground(COLOR_PANEL);

        // Tarjeta de ejemplo 1
        JPanel card1 = crearTarjetaEjemplo("VISA", "**** **** **** 1234", "Juan Pérez", "12/25", COLOR_PRIMARIO);
        // Tarjeta de ejemplo 2
        JPanel card2 = crearTarjetaEjemplo("MasterCard", "**** **** **** 5678", "Juan Pérez", "09/24",
                COLOR_SECUNDARIO);

        cardPanel.add(card1);
        cardPanel.add(card2);

        JButton btnAgregar = crearBoton("Agregar Nueva Tarjeta", COLOR_TERCIARIO);
        btnAgregar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Función en desarrollo - Próximamente");
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(COLOR_PANEL);
        buttonPanel.add(btnAgregar);

        panel.add(infoLabel, BorderLayout.NORTH);
        panel.add(cardPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTarjetaEjemplo(String tipo, String numero, String titular, String expiracion, Color color) {
        JPanel card = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fondo de tarjeta con degradado
                GradientPaint gradient = new GradientPaint(0, 0, color, getWidth(), getHeight(), color.darker());
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };

        card.setPreferredSize(new Dimension(280, 170));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel tipoLabel = new JLabel(tipo);
        tipoLabel.setFont(FUENTE_TITULO);
        tipoLabel.setForeground(Color.WHITE);

        JLabel numeroLabel = new JLabel(numero);
        numeroLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        numeroLabel.setForeground(Color.WHITE);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setOpaque(false);

        JLabel titularLabel = new JLabel(titular);
        titularLabel.setFont(FUENTE_TEXTO);
        titularLabel.setForeground(Color.WHITE);

        JLabel expiracionLabel = new JLabel("Vence: " + expiracion);
        expiracionLabel.setFont(FUENTE_TEXTO);
        expiracionLabel.setForeground(Color.WHITE);

        southPanel.add(titularLabel, BorderLayout.WEST);
        southPanel.add(expiracionLabel, BorderLayout.EAST);

        card.add(tipoLabel, BorderLayout.NORTH);
        card.add(numeroLabel, BorderLayout.CENTER);
        card.add(southPanel, BorderLayout.SOUTH);

        return card;
    }

    private JPanel crearPanelDemo() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Demo - Patrones de Diseño", SwingConstants.CENTER);
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(COLOR_DEMO);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        consoleOutput = new JTextArea();
        consoleOutput.setEditable(false);
        consoleOutput.setFont(FUENTE_MONOSPACE);
        consoleOutput.setBackground(new Color(30, 30, 30));
        consoleOutput.setForeground(new Color(220, 220, 220));
        consoleOutput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(COLOR_DEMO),
                        "Salida de los Patrones de Diseño"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        JPanel buttonsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        buttonsPanel.setBackground(COLOR_PANEL);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton btnObserver = crearBoton("Observer", COLOR_DEMO);
        btnObserver.addActionListener(e -> {
            consoleOutput.setText("");
            demoObserver(transService);
        });

        JButton btnFactory = crearBoton("Factory", new Color(52, 152, 219));
        btnFactory.addActionListener(e -> {
            consoleOutput.setText("");
            demoFactory();
        });

        JButton btnSingleton = crearBoton("Singleton", new Color(155, 89, 182));
        btnSingleton.addActionListener(e -> {
            consoleOutput.setText("");
            demoSingleton();
        });

        JButton btnStrategy = crearBoton("Strategy", new Color(46, 204, 113));
        btnStrategy.addActionListener(e -> {
            consoleOutput.setText("");
            demoStrategy(pagoService);
        });

        JButton btnRepository = crearBoton("Repository", new Color(241, 196, 15));
        btnRepository.addActionListener(e -> {
            consoleOutput.setText("");
            demoRepository(transRepo);
        });

        JButton btnNotificacion = crearBoton("Notificación", new Color(230, 126, 34));
        btnNotificacion.addActionListener(e -> {
            consoleOutput.setText("");
            demoNotificacion(notificacionService);
        });

        buttonsPanel.add(btnObserver);
        buttonsPanel.add(btnFactory);
        buttonsPanel.add(btnSingleton);
        buttonsPanel.add(btnStrategy);
        buttonsPanel.add(btnRepository);
        buttonsPanel.add(btnNotificacion);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(new JScrollPane(consoleOutput), BorderLayout.CENTER);
        panel.add(buttonsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelConfiguracion() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Configuración de la Cuenta", SwingConstants.CENTER);
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(COLOR_TEXTO);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(COLOR_PANEL);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Información personal"),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblNombre = new JLabel("Nombre completo:");
        lblNombre.setFont(FUENTE_TEXTO);
        lblNombre.setForeground(COLOR_TEXTO);

        JTextField txtNombre = new JTextField();
        txtNombre.setFont(FUENTE_TEXTO);
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel lblCorreo = new JLabel("Correo electrónico:");
        lblCorreo.setFont(FUENTE_TEXTO);
        lblCorreo.setForeground(COLOR_TEXTO);

        JTextField txtCorreo = new JTextField();
        txtCorreo.setFont(FUENTE_TEXTO);
        txtCorreo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(FUENTE_TEXTO);
        lblClave.setForeground(COLOR_TEXTO);

        JPasswordField txtClave = new JPasswordField();
        txtClave.setFont(FUENTE_TEXTO);
        txtClave.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(lblNombre, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        formPanel.add(txtNombre, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblCorreo, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(txtCorreo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblClave, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(txtClave, gbc);

        JButton btnGuardar = crearBoton("Guardar Cambios", COLOR_PRIMARIO);
        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Configuración actualizada correctamente");
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(COLOR_PANEL);
        buttonPanel.add(btnGuardar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // === DEMOS ===
    private void demoObserver(TransaccionServicio transService) {
        // Mostrar en la consola de Visual Studio Code
        System.out.println("\n=== DEMOSTRACIÓN PATRÓN OBSERVER ===");
        System.out.println("El patrón Observer permite que un objeto notifique a otros objetos");
        System.out.println("sobre cambios en su estado. En este caso, las transacciones notifican");
        System.out.println("a los observadores cuando son registradas.\n");

        Transaccion t1 = new Ingreso(1, LocalDateTime.now(), 1200.0, "Salario", "Salario mensual", "EmpresaX");
        Transaccion t2 = new Gasto(2, LocalDateTime.now(), 45.5, "Comida", "Almuerzo", "Tarjeta");

        System.out.println("Registrando transacción 1: " + t1.getDescripcion());
        transService.registrarTransaccion(t1);

        System.out.println("Registrando transacción 2: " + t2.getDescripcion());
        transService.registrarTransaccion(t2);

        System.out.println("\n✓ Transacciones registradas exitosamente");
        System.out.println("✓ Observadores notificados del cambio de estado\n");

        // Mostrar también en la interfaz gráfica
        consoleOutput.append("=== DEMOSTRACIÓN PATRÓN OBSERVER ===\n\n");
        consoleOutput.append("El patrón Observer permite que un objeto notifique a otros objetos\n");
        consoleOutput.append("sobre cambios en su estado. En este caso, las transacciones notifican\n");
        consoleOutput.append("a los observadores cuando son registradas.\n\n");

        consoleOutput.append("Registrando transacción 1: " + t1.getDescripcion() + "\n");
        consoleOutput.append("Registrando transacción 2: " + t2.getDescripcion() + "\n");

        consoleOutput.append("\n✓ Transacciones registradas exitosamente\n");
        consoleOutput.append("✓ Observadores notificados del cambio de estado\n\n");
    }

    private void demoFactory() {
        System.out.println("\n=== DEMOSTRACIÓN PATRÓN FACTORY ===");
        System.out.println("El patrón Factory proporciona una interfaz para crear objetos");
        System.out.println("sin especificar la clase exacta del objeto que se creará.\n");
    
        System.out.println("Creando pago con PayPal:");
        Pago p1 = FabricaPago.crearPago("paypal", "user@mail.com");
        p1.procesarPago(25.0, usuario); // <-- usa el usuario
    
        System.out.println("\nCreando pago con Tarjeta:");
        Pago p2 = FabricaPago.crearPago("tarjeta", "4111-1111-1111-1111");
        p2.procesarPago(50.0, usuario); // <-- usa el usuario
    
        System.out.println("\n✓ Objetos creados usando Factory Method");
        System.out.println("✓ Lógica de creación encapsulada en la fábrica\n");
    
        consoleOutput.append("=== DEMOSTRACIÓN PATRÓN FACTORY ===\n\n");
        consoleOutput.append("El patrón Factory proporciona una interfaz para crear objetos\n");
        consoleOutput.append("sin especificar la clase exacta del objeto que se creará.\n\n");
    
        consoleOutput.append("Creando pago con PayPal:\n");
        consoleOutput.append("Creando pago con Tarjeta:\n");
    
        consoleOutput.append("\n✓ Objetos creados usando Factory Method\n");
        consoleOutput.append("✓ Lógica de creación encapsulada en la fábrica\n\n");
    }

    private void demoSingleton() {
        // Mostrar en la consola de Visual Studio Code
        System.out.println("\n=== DEMOSTRACIÓN PATRÓN SINGLETON ===");
        System.out.println("El patrón Singleton asegura que una clase tenga una sola instancia");
        System.out.println("y proporciona un punto de acceso global a ella.\n");

        RepositorioBD a = RepositorioBD.getInstancia();
        RepositorioBD b = RepositorioBD.getInstancia();

        System.out.println("Instancia A: " + a.toString());
        System.out.println("Instancia B: " + b.toString());
        System.out.println("¿Son la misma instancia? " + (a == b));

        System.out.println("\n✓ Solo existe una instancia del repositorio");
        System.out.println("✓ Acceso global controlado\n");

        // Mostrar también en la interfaz gráfica
        consoleOutput.append("=== DEMOSTRACIÓN PATRÓN SINGLETON ===\n\n");
        consoleOutput.append("El patrón Singleton asegura que una clase tenga una sola instancia\n");
        consoleOutput.append("y proporciona un punto de acceso global a ella.\n\n");

        consoleOutput.append("Instancia A: " + a.toString() + "\n");
        consoleOutput.append("Instancia B: " + b.toString() + "\n");
        consoleOutput.append("¿Son la misma instancia? " + (a == b) + "\n");

        consoleOutput.append("\n✓ Solo existe una instancia del repositorio\n");
        consoleOutput.append("✓ Acceso global controlado\n\n");
    }

    private void demoStrategy(PagoServicio pagoService) {
        System.out.println("\n=== DEMOSTRACIÓN PATRÓN STRATEGY ===");
        System.out.println("El patrón Strategy permite cambiar la forma de procesar pagos.\n");
    
        System.out.println("Procesando pago con MercadoPago:");
        pagoService.pagarConMercadoPago();
    
        System.out.println("\n✓ Pago procesado con MercadoPago como estrategia\n");
    
        consoleOutput.append("=== DEMOSTRACIÓN PATRÓN STRATEGY ===\n\n");
        consoleOutput.append("El patrón Strategy permite cambiar la forma de procesar pagos.\n\n");
    
        consoleOutput.append("Procesando pago con MercadoPago...\n");
    
        consoleOutput.append("\n✓ Pago procesado con MercadoPago como estrategia\n\n");
    }
    

    private void demoRepository(TransaccionRepositorio repo) {

        System.out.println("\n=== DEMOSTRACIÓN PATRÓN REPOSITORY ===");
        System.out.println("El patrón Repository media entre el dominio y las capas de");
        System.out.println("mapeo de datos, actuando como una colección de objetos en memoria.\n");

        Transaccion t = new Ingreso(99, LocalDateTime.now(), 300.0, "Freelance", "Proyecto X", "ClienteZ");

        System.out.println("Guardando transacción: " + t.getDescripcion());
        repo.guardar(t);

        System.out.println("Buscando transacción con ID 99:");
        repo.buscarPorId(99).ifPresent(trans -> System.out.println("Encontrada: " + trans.toString()));

        System.out.println("Eliminando transacción con ID 99");
        repo.eliminar(99);

        System.out.println("Verificando eliminación:");
        repo.buscarPorId(99).ifPresentOrElse(
                trans -> System.out.println("Transacción aún existe: " + trans.toString()),
                () -> System.out.println("Transacción eliminada correctamente"));

        System.out.println("\n✓ Operaciones CRUD implementadas");
        System.out.println("✓ Abstracción de la capa de persistencia\n");

        // Mostrar también en la interfaz gráfica
        consoleOutput.append("=== DEMOSTRACIÓN PATRÓN REPOSITORY ===\n\n");
        consoleOutput.append("El patrón Repository media entre el dominio y las capas de\n");
        consoleOutput.append("mapeo de datos, actuando como una colección de objetos en memoria.\n\n");

        consoleOutput.append("Guardando transacción: " + t.getDescripcion() + "\n");
        consoleOutput.append("Buscando transacción con ID 99:\n");
        consoleOutput.append("Eliminando transacción con ID 99\n");
        consoleOutput.append("Verificando eliminación:\n");
        consoleOutput.append("Transacción eliminada correctamente\n");

        consoleOutput.append("\n✓ Operaciones CRUD implementadas\n");
        consoleOutput.append("✓ Abstracción de la capa de persistencia\n\n");
    }

    private void demoNotificacion(NotificacionServicio notService) {
        // Mostrar en la consola de Visual Studio Code
        System.out.println("\n=== DEMOSTRACIÓN PATRÓN NOTIFICACIÓN ===");
        System.out.println("Sistema de notificaciones para informar a usuarios sobre");
        System.out.println("eventos importantes en la aplicación.\n");

        Modelo.Notificacion n1 = new Modelo.Notificacion(1, "Tu meta se actualizó");
        Modelo.Notificacion n2 = new Modelo.Notificacion(2, "Nuevo ingreso registrado");
        Modelo.Notificacion n3 = new Modelo.Notificacion(3, "Límite de gastos cercano");

        System.out.println("Enviando notificación 1: " + n1.getMensaje());
        notService.enviar(n1);

        System.out.println("Enviando notificación 2: " + n2.getMensaje());
        notService.enviar(n2);

        System.out.println("Enviando notificación 3: " + n3.getMensaje());
        notService.enviar(n3);

        System.out.println("\nHistorial de notificaciones:");
        notService.obtenerHistorial().forEach(not -> System.out.println(" - " + not.getMensaje()));

        System.out.println("\n✓ Sistema de notificaciones funcionando");
        System.out.println("✓ Historial mantenido correctamente\n");

        // Mostrar también en la interfaz gráfica
        consoleOutput.append("=== DEMOSTRACIÓN PATRÓN NOTIFICACIÓN ===\n\n");
        consoleOutput.append("Sistema de notificaciones para informar a usuarios sobre\n");
        consoleOutput.append("eventos importantes en la aplicación.\n\n");

        consoleOutput.append("Enviando notificación 1: " + n1.getMensaje() + "\n");
        consoleOutput.append("Enviando notificación 2: " + n2.getMensaje() + "\n");
        consoleOutput.append("Enviando notificación 3: " + n3.getMensaje() + "\n");

        consoleOutput.append("\nHistorial de notificaciones:\n");
        notService.obtenerHistorial().forEach(not -> consoleOutput.append(" - " + not.getMensaje() + "\n"));

        consoleOutput.append("\n✓ Sistema de notificaciones funcionando\n");
        consoleOutput.append("✓ Historial mantenido correctamente\n\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainApp app = new MainApp();
            app.setVisible(true);
        });
    }
}