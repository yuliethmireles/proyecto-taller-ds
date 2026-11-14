package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.CondicionVehiculo;
import infraestructura.enumeradores.Estado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import orden.FachadaOrden;
import orden.IFachadaOrden;
import vehiculo.FachadaVehiculo;
import vehiculo.IFachadaVehiculo;

/**
 *
 * @author Yulieth Mireles
 */
public class FrmOrdenServicio extends JFrame {
    
    private final JTextField txtTelefono = new JTextField();
    private final String[] tipo = {"Servicio","Reparacion"};
    private final JComboBox<String> cbxTipoServicio = new JComboBox<>(tipo);
    private final JComboBox<ClienteDTO> cbxNombreCliente = new JComboBox<>();
    private final JComboBox<VehiculoDTO> cbxVehiculo = new JComboBox<>();
    private final IFachadaCliente clienteFachada;
    private final IFachadaVehiculo vehiculoFachada;
    private final IFachadaOrden ordenServicio;
    private final UsuarioDTO usuarioActual;
    private JLabel lblUsuarioActivo;   
    
    public FrmOrdenServicio(UsuarioDTO usuarioActual) {
        
        setTitle("ORDEN SERVICIO");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.usuarioActual = usuarioActual;
        this.clienteFachada = new FachadaCliente();
        this.vehiculoFachada = new FachadaVehiculo();
        this.ordenServicio = new FachadaOrden();

        configurarMenu();
        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("ORDEN SERVICIO", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        labelBievenida.setForeground(Color.WHITE);
        labelBievenida.setBorder(new EmptyBorder(0,40,0,0));
        panelE.add(labelBievenida, BorderLayout.CENTER);
        
        lblUsuarioActivo = new JLabel();
        lblUsuarioActivo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUsuarioActivo.setForeground(Color.WHITE);
        if (usuarioActual != null) {
            lblUsuarioActivo.setText("Usuario: " + usuarioActual.nombre() + "  |  Rol: " + usuarioActual.rol());
        }
        panelE.add(lblUsuarioActivo,  BorderLayout.EAST);

        // Crear panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        JPanel panelTipoOrden = crearPanel("Tipo de Orden", cbxTipoServicio);
        
        cargarClientes();
        JPanel panelNombre = crearPanel("Nombre Cliente", cbxNombreCliente);
        
        cargarVehiculos();
        JPanel panelVehiculo = crearPanel("Vehiculo", cbxVehiculo);
        
        JPanel panelTelefono = crearPanel("Telefono", txtTelefono);
                
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelBotones.setOpaque(false);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton botonEditar = crearBoton("Editar");
        botonEditar.setPreferredSize(new Dimension(180,48));
        botonEditar.setEnabled(false);
        panelBotones.add(botonEditar);
        
        JButton botonGuardar = crearBoton("Registrar");
        botonGuardar.setPreferredSize(new Dimension(180,48));
        panelBotones.add(botonGuardar);
        
        JButton botonEliminar = crearBoton("Eliminar");
        botonEliminar.setPreferredSize(new Dimension(180,48));
        botonEliminar.setEnabled(false);
        panelBotones.add(botonEliminar);
        
        JButton botonBuscar = crearBoton("Buscar");
        botonBuscar.setPreferredSize(new Dimension(180,48));
        panelBotones.add(botonBuscar);
        
        panelCentral.add(panelTipoOrden);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelNombre);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelVehiculo);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelTelefono);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonBuscar.addActionListener(e->{
        
        });
        
        botonEditar.addActionListener(e->{
            
        });
        
        botonEliminar.addActionListener(e->{
            
        });
        
        botonGuardar.addActionListener(e->{
            String telefono = txtTelefono.getText();
            VehiculoDTO vehiculo = (VehiculoDTO) cbxVehiculo.getSelectedItem();
            ClienteDTO cliente = (ClienteDTO) cbxNombreCliente.getSelectedItem();
            String tipoOrden = (String) cbxTipoServicio.getSelectedItem();
            try {
                OrdenServicioDTO ordenS = new OrdenServicioDTO(null, LocalDateTime.now(),telefono,tipoOrden, Estado.EN_PROCESO, null, vehiculo, usuarioActual, cliente);
                this.ordenServicio.registrarOrden(ordenS);
                JOptionPane.showMessageDialog(this, "Orden registrada correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar el vehiculo ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
    }

    private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        String[] opciones = {"Menu", "Diagnostico Vehiculo",
            "Cobro", "Historial de Ventas","Inventario","Cliente","Vehiculos"};
        for (String opcione : opciones) {
            JMenu menu = new JMenu(opcione);
            menu.setForeground(Color.WHITE);
            menu.setFont(new Font("Segoe UI", Font.BOLD, 14));
            menu.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    dispose();
                    if (opcione.equals("Menu")) {
                        new FrmMenu(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Diagnostico Vehiculo")) {
                        new FrmDiagnosticoVehiculo(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Cobro")) {
                        new FrmGestionCobro(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Historial de Ventas")) {
                        new FrmHistorialVentas(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Inventario")) {
                        new FrmInventario(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Cliente")) {
                        new FrmCliente(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Vehiculos")) {
                        new FrmVehiculo(usuarioActual).setVisible(true);
                    }
                }
            });
            barraMenu.add(menu);

        }
        setJMenuBar(barraMenu);

    }
    
    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(Color.BLACK);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }
    
    private JPanel crearPanel(String textoLabel, JComboBox campoOpcion) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel label = new JLabel(textoLabel);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(30,30,30));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        campoOpcion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campoOpcion.setPreferredSize(new Dimension(100, 40));
        campoOpcion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        campoOpcion.setBackground(Color.WHITE);
        label.setForeground(new Color(30,30,30));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        campoOpcion.setFocusable(false);
        campoOpcion.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220),1,true),
                new EmptyBorder(2,8,2,8)
        ));
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(6));
        panel.add(campoOpcion);
        return panel;
    }
    
    private JPanel crearPanel(String textoLabel, JTextField campoTexto) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel label = new JLabel(textoLabel);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(30,30,30));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        campoTexto.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campoTexto.setPreferredSize(new Dimension(100, 40));
        campoTexto.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        campoTexto.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220),1,true),
                new EmptyBorder(5,12,5,12)
        ));
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(6));
        panel.add(campoTexto);
        return panel;
    }

    
    public final void cargarClientes() {
        cbxNombreCliente.removeAllItems();
        List<ClienteDTO> listaClientes = clienteFachada.consultarTodos();
        if (listaClientes != null) {
            for (ClienteDTO clt : listaClientes) {
                cbxNombreCliente.addItem(clt);
            }
        }
    }
    
    
    public final void cargarVehiculos() {
        cbxVehiculo.removeAllItems();
        List<VehiculoDTO> listaVehiculos = vehiculoFachada.consultarTodos();
        if (listaVehiculos != null) {
            for (VehiculoDTO vto : listaVehiculos) {
                cbxVehiculo.addItem(vto);
            }
        }
    }
    
    public void eliminarCampos() {
        txtTelefono.setText("");
        cbxNombreCliente.setSelectedIndex(-1);
        cbxTipoServicio.setSelectedIndex(-1);
        cbxVehiculo.setSelectedIndex(-1);
//        vehiculoSeleccionado = null;
        
    }
}


