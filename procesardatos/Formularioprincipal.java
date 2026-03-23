import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Formularioprincipal extends JFrame {

    //  Instancia del procesador de datos 
    private ProcesarDatos procesador;

    //  Componentes de la interfaz 
    private JTextField txtMatricula;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtCuatrimestre;

    private JButton btnCapturar;
    private JButton btnPresentar;
    private JButton btnLimpiar;

    private JLabel lblEstado;   // barra de estado inferior

    //  Constructor 
    public Formularioprincipal() {
        procesador = new ProcesarDatos();   // instancia del procesador
        initComponents();
        configurarVentana();
    }

    //  Construcción de componentes 
    private void initComponents() {

        //  Panel principal con GridBagLayout 
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        panelPrincipal.setBackground(new Color(245, 247, 250));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(8, 8, 8, 8);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.anchor  = GridBagConstraints.WEST;

        //  Título del formulario 
        JLabel lblTitulo = new JLabel("Registro de Participante");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(30, 60, 120));

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelPrincipal.add(lblTitulo, gbc);

        //  Separador visual 
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(30, 60, 120));
        gbc.gridy = 1; gbc.insets = new Insets(0, 8, 12, 8);
        panelPrincipal.add(sep, gbc);

        // Restablecer insets normales
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridwidth = 1;
        gbc.anchor    = GridBagConstraints.WEST;

        //  Campo: Matrícula 
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        panelPrincipal.add(crearEtiqueta("Matrícula:"), gbc);

        txtMatricula = crearCampoTexto("Ej. 20231234");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPrincipal.add(txtMatricula, gbc);

        //  Campo: Nombres 
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        panelPrincipal.add(crearEtiqueta("Nombres:"), gbc);

        txtNombres = crearCampoTexto("Ej. Juan Carlos");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPrincipal.add(txtNombres, gbc);

        //  Campo: Apellidos 
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.3;
        panelPrincipal.add(crearEtiqueta("Apellidos:"), gbc);

        txtApellidos = crearCampoTexto("Ej. García López");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPrincipal.add(txtApellidos, gbc);

        //  Campo: Cuatrimestre 
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.3;
        panelPrincipal.add(crearEtiqueta("Cuatrimestre:"), gbc);

        txtCuatrimestre = crearCampoTexto("Ej. 3er Cuatrimestre");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPrincipal.add(txtCuatrimestre, gbc);

        //  Panel de botones 
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotones.setOpaque(false);

        btnCapturar  = crearBoton("Capturar",  new Color(30, 90, 180));
        btnPresentar = crearBoton("Presentar", new Color(20, 140, 80));
        btnLimpiar   = crearBoton("Limpiar",   new Color(160, 50, 50));

        panelBotones.add(btnCapturar);
        panelBotones.add(btnPresentar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(18, 8, 8, 8);
        panelPrincipal.add(panelBotones, gbc);

        //  Barra de estado 
        lblEstado = new JLabel("  Listo. Ingrese los datos del participante.");
        lblEstado.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblEstado.setForeground(Color.GRAY);
        lblEstado.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

        //  Ensamblar la ventana 
        setLayout(new BorderLayout());
        add(panelPrincipal, BorderLayout.CENTER);
        add(lblEstado,       BorderLayout.SOUTH);

        //  Registrar eventos de botones 
        btnCapturar .addActionListener(e -> accionCapturar());
        btnPresentar.addActionListener(e -> accionPresentar());
        btnLimpiar  .addActionListener(e -> accionLimpiar());
    }

    //  Configuración general de la ventana 
    private void configurarVentana() {
        setTitle("Registro de Participante — v1.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 360);
        setMinimumSize(new Dimension(400, 320));
        setLocationRelativeTo(null);   // centrar en pantalla
        setVisible(true);
    }

    //  Acción del botón "Capturar" 
    /**
     * Toma los textos de los JTextField y los envía a ProcesarDatos.capturarDatos().
     */
    private void accionCapturar() {
        String matricula    = txtMatricula   .getText();
        String nombres      = txtNombres     .getText();
        String apellidos    = txtApellidos   .getText();
        String cuatrimestre = txtCuatrimestre.getText();

        // Validación simple: ningún campo vacío
        if (matricula.trim().isEmpty() || nombres.trim().isEmpty()
                || apellidos.trim().isEmpty() || cuatrimestre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "⚠ Por favor, complete todos los campos antes de capturar.",
                "Campos incompletos",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Delegar al procesador
        procesador.capturarDatos(matricula, nombres, apellidos, cuatrimestre);

        lblEstado.setText("  Datos capturados correctamente.");
        lblEstado.setForeground(new Color(20, 140, 80));
    }

    //  Acción del botón Presentar 
    /**
     * Solicita al procesador los datos formateados y los muestra en un JOptionPane.
     */
    private void accionPresentar() {
        if (!procesador.datosCompletos()) {
            JOptionPane.showMessageDialog(this,
                "⚠ Primero capture los datos usando el botón 'Capturar'.",
                "Sin datos",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Obtener el String formateado desde ProcesarDatos
        String resultado = procesador.presentarDatos();

        JOptionPane.showMessageDialog(
            this,
            resultado,
            "Datos del Participante",
            JOptionPane.INFORMATION_MESSAGE
        );

        lblEstado.setText("  Datos presentados correctamente.");
        lblEstado.setForeground(new Color(30, 90, 180));
    }

    //  Acción del botón "Limpiar" 
    private void accionLimpiar() {
        txtMatricula   .setText("");
        txtNombres     .setText("");
        txtApellidos   .setText("");
        txtCuatrimestre.setText("");
        procesador = new ProcesarDatos();   // reiniciar el procesador
        lblEstado.setText("  Listo. Ingrese los datos del participante.");
        lblEstado.setForeground(Color.GRAY);
        txtMatricula.requestFocus();
    }

    //  Métodos auxiliares de construcción de componentes 
    /** Crea un JLabel con estilo uniforme. */
    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(50, 50, 80));
        return lbl;
    }

    /** Crea un JTextField con placeholder (hint) y estilo uniforme. */
    private JTextField crearCampoTexto(String placeholder) {
        JTextField txt = new JTextField(20);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setToolTipText(placeholder);
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 190, 210), 1, true),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        return txt;
    }

    /** Crea un JButton con color de fondo personalizado y estilo uniforme. */
    private JButton crearBoton(String texto, Color colorFondo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);

        // Efecto hover
        Color hover = colorFondo.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited (MouseEvent e) { btn.setBackground(colorFondo); }
        });
        return btn;
    }

    //  Punto de entrada 
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }

        SwingUtilities.invokeLater(() -> new Formularioprincipal());
    }
}