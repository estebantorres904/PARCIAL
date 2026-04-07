import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class FrmEnvios extends JFrame {

    // variables globales
    private GestorEnvios gestor = new GestorEnvios();

    private JTextField txtCliente;
    private JTextField txtCodigo;
    private JTextField txtPeso;
    private JTextField txtDistancia;
    private JComboBox<String> cmbMedio;
    private JTable tblEnvios;
    private JLabel lblTotal;

    public FrmEnvios() {

        // configuracion de la ventana
        setTitle("Sistema de Envios");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // organizacion de paneles
        add(crearPanelSuperior(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
        add(crearPanelInferior(), BorderLayout.SOUTH);

        listarEnvios();
    }

    private JPanel crearPanelSuperior() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panel.add(crearToolBar(), BorderLayout.NORTH);
        panel.add(crearFormulario(), BorderLayout.CENTER);
        return panel;
    }

    private JToolBar crearToolBar() {

        JToolBar tlbOpciones = new JToolBar();
        tlbOpciones.setFloatable(false);

        JButton btnAgregar = new JButton("Agregar", cargarIcono("src/imagenes/agregar.png"));
        JButton btnRetirar = new JButton("Retirar", cargarIcono("src/imagenes/retirar.png"));
        JButton btnListar = new JButton("Listar", cargarIcono("src/imagenes/listar.png"));
        JButton btnLimpiar = new JButton("Limpiar");

        tlbOpciones.add(btnAgregar);
        tlbOpciones.add(btnRetirar);
        tlbOpciones.add(btnListar);
        tlbOpciones.addSeparator();
        tlbOpciones.add(btnLimpiar);

        // eventos de la barra
        btnAgregar.addActionListener(e -> agregarEnvio());
        btnRetirar.addActionListener(e -> retirarEnvio());
        btnListar.addActionListener(e -> listarEnvios());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        return tlbOpciones;
    }

    private ImageIcon cargarIcono(String ruta) {

        ImageIcon icono = new ImageIcon(ruta);
        Image imagen = icono.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }

    private JPanel crearFormulario() {

        JPanel pnlFormulario = new JPanel(new GridBagLayout());
        pnlFormulario.setBorder(BorderFactory.createTitledBorder("Datos del envio"));

        txtCliente = new JTextField();
        txtCodigo = new JTextField();
        txtPeso = new JTextField();
        txtDistancia = new JTextField();
        cmbMedio = new JComboBox<>(new String[] {"Terrestre", "Aereo", "Maritimo"});

        agregarComponente(pnlFormulario, new JLabel("Cliente:"), 0, 0, 1);
        agregarComponente(pnlFormulario, txtCliente, 1, 0, 1);
        agregarComponente(pnlFormulario, new JLabel("Codigo:"), 2, 0, 1);
        agregarComponente(pnlFormulario, txtCodigo, 3, 0, 1);
        agregarComponente(pnlFormulario, new JLabel("Medio:"), 4, 0, 1);
        agregarComponente(pnlFormulario, cmbMedio, 5, 0, 1);

        agregarComponente(pnlFormulario, new JLabel("Peso (Kg):"), 0, 1, 1);
        agregarComponente(pnlFormulario, txtPeso, 1, 1, 1);
        agregarComponente(pnlFormulario, new JLabel("Distancia (Km):"), 2, 1, 1);
        agregarComponente(pnlFormulario, txtDistancia, 3, 1, 1);

        JPanel pnlAyuda = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pnlAyuda.add(new JLabel("Use la barra de herramientas para registrar, retirar y listar envios."));
        agregarComponente(pnlFormulario, pnlAyuda, 4, 1, 2);

        return pnlFormulario;
    }

    private JScrollPane crearTabla() {

        tblEnvios = new JTable();
        tblEnvios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(tblEnvios);
        sp.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        return sp;
    }

    private JPanel crearPanelInferior() {

        JPanel pnlInferior = new JPanel(new BorderLayout());
        pnlInferior.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        lblTotal = new JLabel("Total tarifas: $ 0");
        pnlInferior.add(lblTotal, BorderLayout.EAST);
        return pnlInferior;
    }

    private void agregarComponente(JPanel panel, Component componente, int x, int y, int ancho) {

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = ancho;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        if (componente instanceof JTextField || componente instanceof JComboBox<?>) {
            gbc.weightx = 1.0;
        }

        panel.add(componente, gbc);
    }

    private void agregarEnvio() {

        try {
            String cliente = txtCliente.getText().trim();
            String codigo = txtCodigo.getText().trim();
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double distancia = Double.parseDouble(txtDistancia.getText().trim());
            String medio = cmbMedio.getSelectedItem().toString();

            validarDatos(cliente, codigo, peso, distancia);

            Envio envio = crearEnvio(cliente, codigo, peso, distancia, medio);
            gestor.agregarEnvio(envio);

            JOptionPane.showMessageDialog(null, "Envio agregado correctamente");
            limpiarCampos();
            listarEnvios();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Peso y distancia deben ser numericos");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void retirarEnvio() {

        String codigo = txtCodigo.getText().trim();

        if (codigo.isEmpty() && tblEnvios.getSelectedRow() >= 0) {
            codigo = tblEnvios.getValueAt(tblEnvios.getSelectedRow(), 0).toString();
        }

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Digite o seleccione el codigo del envio");
            return;
        }

        if (gestor.retirarEnvio(codigo)) {
            JOptionPane.showMessageDialog(null, "Envio retirado correctamente");
            limpiarCampos();
            listarEnvios();
        } else {
            JOptionPane.showMessageDialog(null, "No existe un envio con ese codigo");
        }
    }

    private void listarEnvios() {

        String[] encabezados = {"Codigo", "Cliente", "Medio", "Peso", "Distancia", "Tarifa"};
        String[][] datos = new String[gestor.cantidadEnvios()][6];

        // se llena la tabla con los envios registrados
        int i = 0;
        for (Envio envio : gestor.listarEnvios()) {
            datos[i][0] = envio.getCodigo();
            datos[i][1] = envio.getCliente();
            datos[i][2] = envio.getMedio();
            datos[i][3] = String.valueOf(envio.getPesoKg());
            datos[i][4] = String.valueOf(envio.getDistanciaKm());
            datos[i][5] = String.valueOf(envio.calcularTarifa());
            i++;
        }

        DefaultTableModel modelo = new DefaultTableModel(datos, encabezados);
        tblEnvios.setModel(modelo);
        lblTotal.setText("Total tarifas: $ " + gestor.calcularTotalTarifas());
    }

    private Envio crearEnvio(String cliente, String codigo, double peso, double distancia, String medio) {

        if (medio.equals("Terrestre")) {
            return new EnvioTerrestre(cliente, codigo, peso, distancia);
        }

        if (medio.equals("Aereo")) {
            return new EnvioAereo(cliente, codigo, peso, distancia);
        }

        return new EnvioMaritimo(cliente, codigo, peso, distancia);
    }

    private void validarDatos(String cliente, String codigo, double peso, double distancia) {

        if (cliente.isEmpty() || codigo.isEmpty()) {
            throw new IllegalArgumentException("Cliente y codigo son obligatorios");
        }

        if (peso <= 0 || distancia <= 0) {
            throw new IllegalArgumentException("Peso y distancia deben ser mayores que cero");
        }
    }

    private void limpiarCampos() {

        txtCliente.setText("");
        txtCodigo.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
        cmbMedio.setSelectedIndex(0);
        txtCliente.requestFocus();
    }
}
