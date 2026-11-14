package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.CondicionVehiculo;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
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
import vehiculo.FachadaVehiculo;
import vehiculo.IFachadaVehiculo;

/**
 *
 * @author Yulieth Mireles
 */
public class FrmVehiculo extends JFrame{
    private final JTextField txtMarca = new JTextField();
    private final JTextField txtModelo = new JTextField();
    private final JTextField txtAnio = new JTextField();
    private final JTextField txtPlaca = new JTextField();
    private final JComboBox<ClienteDTO> cbxCliente = new JComboBox<>();
    private JComboBox<CondicionVehiculo> cbxCondicionVehiculo = new JComboBox<>();
    private final IFachadaCliente clienteFachada;
    private final UsuarioDTO usuarioActual;
    private final JLabel lblUsuarioActivo;   
    private final IFachadaVehiculo vehiculoFachada;
    private VehiculoDTO vehiculoSeleccionado = null;
    
    public FrmVehiculo(UsuarioDTO usuarioActual) {
        this.usuarioActual = usuarioActual;
        this.clienteFachada = new FachadaCliente();
        this.vehiculoFachada = new FachadaVehiculo();
        
        setTitle("VEHICULOS");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        configurarMenu();
        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("VEHICULOS", SwingConstants.CENTER);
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
        
        JPanel panelMarca = crearPanel("Marca", txtMarca);
        
        JPanel panelInformacion = new JPanel(new GridLayout(1, 2, 30, 0));
        panelInformacion.setOpaque(false);
        panelInformacion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelInformacion.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelInformacion.add(crearPanel("Modelo", txtModelo));
        panelInformacion.add(crearPanel("Año", txtAnio));
        
        JPanel panelPlaca = crearPanel("Placa", txtPlaca);
        
        cbxCondicionVehiculo = crearComboCondicion();
        JPanel panelNoSerie = crearComboPanel("Condicion Vehiculo", cbxCondicionVehiculo);
        
        JPanel panelCliente = crearComboPanel("Cliente", cbxCliente);
                
        cargarClientes();
        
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
        
        panelCentral.add(panelMarca);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelInformacion);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelPlaca);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelNoSerie);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelCliente);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonBuscar.addActionListener(e->{
            String placaBuscar = txtPlaca.getText();
            if (placaBuscar==null) {
                JOptionPane.showMessageDialog(this,"Escriba la placa del vehiculo a buscar","Aviso",JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                VehiculoDTO vehiculo = vehiculoFachada.obtenerVehiculoPlaca(placaBuscar);
                if (vehiculo==null) {
                    vehiculoSeleccionado = null;
                    JOptionPane.showMessageDialog(this,"No se encontro ningun vehiculo con esa placa","Aviso",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                vehiculoSeleccionado = vehiculo;
                
                txtMarca.setText(vehiculo.marca());
                txtModelo.setText(vehiculo.modelo());
                txtAnio.setText(String.valueOf(vehiculo.anio()));
                txtPlaca.setText(vehiculo.placa());
                cbxCondicionVehiculo.setSelectedItem(vehiculo.condicionVehiculo());
                cbxCliente.setSelectedIndex(-1);
                for (int i = 0; i < cbxCliente.getItemCount(); i++) {
                    ClienteDTO cliente = cbxCliente.getItemAt(i);
                    if (cliente!=null && Objects.equals(cliente.id(), vehiculo.idCliente())) {
                       cbxCliente.setSelectedIndex(i);
                       break;
                    }
                }
                botonEliminar.setEnabled(true);
                botonEditar.setEnabled(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al buscar el vehiculo", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEditar.addActionListener(e->{
            if (vehiculoSeleccionado==null) {
                JOptionPane.showMessageDialog(this,"Seleccione el vehiculo para editar","Aviso",JOptionPane.WARNING_MESSAGE);
                return;
            }
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            String anio = txtAnio.getText().trim();
            String placa = txtPlaca.getText().trim();
            CondicionVehiculo condicion = (CondicionVehiculo) cbxCondicionVehiculo.getSelectedItem();
            ClienteDTO cliente = (ClienteDTO) cbxCliente.getSelectedItem();
            Integer anioEntero = Integer.valueOf(anio);
            try {
                VehiculoDTO vehiculoActualizar = new VehiculoDTO(vehiculoSeleccionado.idVehiculo(), marca, modelo, anioEntero, placa, condicion, cliente.id());
                vehiculoFachada.actualizarVehiculo(vehiculoActualizar);
                JOptionPane.showMessageDialog(this,"Vehiculo actualizado correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEditar.setEnabled(false);
                botonEliminar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al actualizar el vehiculo"+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEliminar.addActionListener(e->{
            try {
                vehiculoFachada.eliminarVehiculo(vehiculoSeleccionado.placa());
                JOptionPane.showMessageDialog(this,"Vehiculo eliminado correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al eliminar el vehiculo", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonGuardar.addActionListener(e->{
            String modelo = txtModelo.getText();
            String marca = txtMarca.getText();
            String anio = txtAnio.getText();
            String placa = txtPlaca.getText();
            CondicionVehiculo condicion = (CondicionVehiculo) cbxCondicionVehiculo.getSelectedItem();
            Integer anioEntero = Integer.valueOf(anio);
            ClienteDTO cliente = (ClienteDTO) cbxCliente.getSelectedItem();
            try {
                VehiculoDTO vehiculo = new VehiculoDTO(null, marca, modelo, anioEntero, placa, condicion, cliente.id());
                vehiculoFachada.registrarVehiculo(vehiculo);
                JOptionPane.showMessageDialog(this, "Vehiculo registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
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
            "Cobro", "Historial de Ventas","Inventario","Orden Servicio","Cliente"};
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
                    if (opcione.equals("Orden Servicio")) {
                        new FrmOrdenServicio(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Cliente")) {
                        new FrmCliente(usuarioActual).setVisible(true);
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
    
    private JPanel crearComboPanel(String textoLabel, JComboBox campoOpcion) {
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
    
    public final void cargarClientes() {
        cbxCliente.removeAllItems();
        List<ClienteDTO> listaClientes = clienteFachada.consultarTodos();
        if (listaClientes != null) {
            for (ClienteDTO clt : listaClientes) {
                cbxCliente.addItem(clt);
            }
        }
    }
    
    public void eliminarCampos() {
        txtModelo.setText("");
        txtMarca.setText("");
        txtAnio.setText("");
        txtPlaca.setText("");
        cbxCliente.setSelectedIndex(-1);
        cbxCondicionVehiculo.setSelectedIndex(-1);
        vehiculoSeleccionado = null;
        
    }
    
    private JComboBox<CondicionVehiculo> crearComboCondicion() {
        JComboBox<CondicionVehiculo> combo = new JComboBox<>(CondicionVehiculo.values());
        combo.setMaximumSize(new Dimension(320, 42));
        combo.setPreferredSize(new Dimension(320, 42));
        combo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        combo.setBackground(Color.WHITE);
        combo.setFocusable(false);
        combo.setBorder(new CompoundBorder(
            new LineBorder(Color.BLACK, 1, true),
            new EmptyBorder(5, 8, 5, 8)
        ));

        combo.setSelectedIndex(-1);

        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(new Font("Segoe UI", Font.BOLD, 13));
                setBorder(new EmptyBorder(4, 6, 4, 6));

                if (value == null && index == -1) {
                    setText("Seleccione la condicion del vehiculo");
                    setForeground(Color.GRAY);
                } else {
                    setText(value.toString());
                    setForeground(isSelected ? Color.WHITE : new Color(30, 30, 30));
                    if (isSelected) {
                        setBackground(Color.BLACK);
                    }
                }
                return this;
            }
        });

        return combo;
    }
    

}


