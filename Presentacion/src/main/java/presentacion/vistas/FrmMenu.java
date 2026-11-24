package presentacion.vistas;

import infraestructura.dtos.UsuarioDTO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FrmMenu extends JFrame{
    private final UsuarioDTO usuarioActual;
    private JLabel lblUsuarioActivo;    
    
    public FrmMenu(UsuarioDTO usuarioActual){
        // Configurarcion de la ventana
        setTitle("TALLER MECANICO");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.white);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.usuarioActual = usuarioActual;
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 80));
        
        JLabel labelBievenida = new JLabel("MENU PRINCIPAL", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        labelBievenida.setForeground(Color.WHITE);
        panelE.add(labelBievenida, BorderLayout.CENTER);
        
        lblUsuarioActivo = new JLabel();
        lblUsuarioActivo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUsuarioActivo.setForeground(Color.WHITE);
        if (usuarioActual != null) {
            lblUsuarioActivo.setText("Usuario: " + usuarioActual.nombre() + "  |  Rol: " + usuarioActual.rol());
        }
        
        // Crear panel central
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(60, 120, 60, 120));
        
        
        JPanel fila1 = crearPanelFilaBotones();
        fila1.setBackground(Color.WHITE);
        JButton botonOrdenServicio = crearBoton("Orden Servicio");
        JButton botonClientes = crearBoton("Clientes");
        JButton botonVehiculo = crearBoton("Vehiculos");
        fila1.add(botonOrdenServicio);
        fila1.add(botonClientes);
        fila1.add(botonVehiculo);
        
        JPanel fila2 = crearPanelFilaBotones();
        fila2.setBackground(Color.WHITE);
        JButton botonGestionCobro = crearBoton("Gestion Cobro");
        JButton botonDiagnosticoVehiculo = crearBoton("Diagnostico Vehiculo");
        JButton botonManejoInventario = crearBoton("Manejo Inventario");
        fila2.add(botonGestionCobro);
        fila2.add(botonDiagnosticoVehiculo);
        fila2.add(botonManejoInventario);
        
        JPanel fila3 = crearPanelFilaBotones();
        fila3.setBackground(Color.WHITE);
        JButton botonHistorialVentas = crearBoton("Historial de Ventas");
        JButton botonAniadirProducto = crearBoton("Añadir Producto");
        JButton botonCerrarSesion = crearBoton("Cerrar Sesion");
        fila3.add(botonHistorialVentas);
        fila3.add(botonAniadirProducto);
        fila3.add(botonCerrarSesion);
        
        
        // Creacion de eventos
        botonOrdenServicio.addActionListener(e -> {
            new FrmOrdenServicio(usuarioActual).setVisible(true); dispose();
        });
        botonClientes.addActionListener(e -> {
            new FrmCliente(usuarioActual).setVisible(true);dispose();
        });
        botonVehiculo.addActionListener(e -> {
            new FrmVehiculo(usuarioActual).setVisible(true);dispose();
        });
        botonDiagnosticoVehiculo.addActionListener(e -> {
            new FrmDiagnosticoVehiculo(usuarioActual).setVisible(true);dispose();
        });
        botonGestionCobro.addActionListener(e -> {
            new FrmGestionCobro(usuarioActual).setVisible(true);dispose();
        });
        botonManejoInventario.addActionListener(e -> {
            new FrmInventario(usuarioActual).setVisible(true);dispose();
        });
        botonHistorialVentas.addActionListener(e -> {
            new FrmHistorialVentas(usuarioActual).setVisible(true);dispose();
        });
        botonAniadirProducto.addActionListener(e -> {
            new FrmProducto(usuarioActual).setVisible(true);dispose();
        });
        botonCerrarSesion.addActionListener(e->{
            dispose();
        });
        
        panelBotones.add(fila1);
        panelBotones.add(fila2);
        panelBotones.add(fila3);
        
        panelE.add(lblUsuarioActivo, BorderLayout.EAST);
        add(panelE, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);

        
    }
   
    private JButton crearBoton(String texto){
        JButton boton = new JButton(texto);
        boton.setPreferredSize(new Dimension(220,110));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        boton.setBackground(Color.BLACK);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(true);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(new CompoundBorder(
            new LineBorder(new Color(50,50,50),1,true),
            new EmptyBorder(10,10,10,10)
        ));
        
        boton.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(55,55,55));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(Color.BLACK);
            }
        });
        return boton;
    }
    
    private JPanel crearPanelFilaBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20,0));
        panel.setOpaque(false);
        return panel;
    }
}
