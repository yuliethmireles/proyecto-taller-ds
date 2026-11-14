package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.UsuarioDTO;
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
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.Box;
import javax.swing.JOptionPane;

/**
 *
 * @author Yulieth Mireles
 */
public class FrmCliente extends JFrame{
    
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtCorreo = new JTextField();
    private final JTextField txtDireccion = new JTextField();
    private final UsuarioDTO usuarioActual;
    private final JLabel lblUsuarioActivo; 
    private final IFachadaCliente clienteFachada;
    private ClienteDTO clienteSeleccionado = null;
    
    public FrmCliente(UsuarioDTO usuarioActual) {
        
        setTitle("CLIENTES");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.usuarioActual = usuarioActual;
        this.clienteFachada = new FachadaCliente();

        configurarMenu();
        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("CLIENTES", SwingConstants.CENTER);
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
        
        JPanel panelNombre = crearPanel("Nombre / Empresa", txtNombre);
        
        JPanel panelContactos = new JPanel(new GridLayout(1, 2, 30, 0));
        panelContactos.setOpaque(false);
        panelContactos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelContactos.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelContactos.add(crearPanel("Correo", txtCorreo));
        panelContactos.add(crearPanel("Telefono", txtTelefono));
        
        JPanel panelDireccion = crearPanel("Direccion", txtDireccion);
                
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
        
        panelCentral.add(panelNombre);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelContactos);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelDireccion);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonGuardar.addActionListener(e-> {
            String nombre = txtNombre.getText();
            String correo = txtCorreo.getText();
            String telefono = txtTelefono.getText();
            String direccion = txtDireccion.getText();
            try {
                ClienteDTO cliente = new ClienteDTO(null, nombre, telefono, correo, direccion);
                clienteFachada.registrarCliente(cliente);
                JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar al cliente", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEliminar.addActionListener(e->{
            try {
                clienteFachada.eliminarCliente(clienteSeleccionado.id());
                eliminarCampos();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al eliminar al cliente", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonBuscar.addActionListener(e->{
            String nombreBuscar = txtNombre.getText();
            if(nombreBuscar==null) {
                JOptionPane.showMessageDialog(this,"Escriba el nombre de un cliente a buscar","Aviso",JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                List<ClienteDTO> listaClientes = clienteFachada.buscarCliente(nombreBuscar);
                if(listaClientes.isEmpty()) {
                    clienteSeleccionado = null;
                    botonEliminar.setEnabled(false);
                    JOptionPane.showMessageDialog(this,"No se encontraron cliente con ese nombre","Sin resultados",JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                if (listaClientes.size() == 1) {
                    clienteSeleccionado = listaClientes.get(0);
                }else {
                    String[] opciones = new String[listaClientes.size()];
                    for (int i = 0; i < listaClientes.size(); i++) {
                        ClienteDTO c = listaClientes.get(i);
                        opciones[i] = c.nombre()+" | Tel: "+c.telefono()+" | "+c.correo();
                    }
                    String eleccion = (String) JOptionPane.showInputDialog(
                            this,
                            "Se encontraron varios clientes. Selecciona el correcto: ",
                            "Seleccionar Cliente",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            opciones,
                            opciones[0]
                    );
                    if(eleccion == null) {
                        return;
                    }
                    for (int i = 0; i < opciones.length; i++) {
                        if(opciones[i].equals(eleccion)) {
                            clienteSeleccionado = listaClientes.get(i);
                            break;
                        }
                    }
                }
                if(clienteSeleccionado!=null) {
                    txtNombre.setText(clienteSeleccionado.nombre());
                    txtTelefono.setText(clienteSeleccionado.telefono());
                    txtDireccion.setText(clienteSeleccionado.direccion());
                    txtCorreo.setText(clienteSeleccionado.correo());
                    botonEliminar.setEnabled(true);
                    botonEditar.setEnabled(true);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al buscar al cliente"+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEditar.addActionListener(e->{
            if (clienteSeleccionado==null) {
                JOptionPane.showMessageDialog(this,"Seleccione al cliente para editar","Aviso",JOptionPane.WARNING_MESSAGE);
                return;
            }
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String direccion = txtDireccion.getText().trim();
            try {
                ClienteDTO clienteActualizar = new ClienteDTO(clienteSeleccionado.id(), nombre, telefono, correo, direccion);
                clienteFachada.actualizarCliente(clienteActualizar);
                JOptionPane.showMessageDialog(this,"Cliente actualizado correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEditar.setEnabled(false);
                botonEliminar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al actualizar al cliente"+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        String[] opciones = {"Menu", "Diagnostico Vehiculo",
            "Cobro", "Historial de Ventas","Inventario","Orden Servicio","Vehiculos"};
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
                    if (opcione.equals("Vehiculos")) {
                        new FrmVehiculo(usuarioActual).setVisible(true);
                    }
                }
            });
            barraMenu.add(menu);

        }
        setJMenuBar(barraMenu);

    }
    
    private TitledBorder crearBordeTitulado(String titulo) {
        TitledBorder border = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2), titulo);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        border.setTitleColor(Color.BLACK);
        return border;
    }

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return label;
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
    
    public void eliminarCampos() {
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        clienteSeleccionado = null;
    }

}

