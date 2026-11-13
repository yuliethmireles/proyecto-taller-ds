package presentacion.vistas;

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

/**
 *
 * @author Yulieth Mireles
 */
public class FrmCliente extends JFrame{
    
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtCorreo = new JTextField();
    private final JTextField txtDireccion = new JTextField();
    
    public FrmCliente() {
        
        setTitle("CLIENTES");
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
        
        JLabel labelBievenida = new JLabel("CLIENTES", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        labelBievenida.setForeground(Color.WHITE);
        labelBievenida.setBorder(new EmptyBorder(0,40,0,0));
        panelE.add(labelBievenida, BorderLayout.CENTER);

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

        JButton botonGuardar = crearBoton("Registrar");
        botonGuardar.setPreferredSize(new Dimension(180,48));
        panelBotones.add(botonGuardar);
        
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
//                    if (opcione.equals("Menu")) {
//                        new FrmMenu().setVisible(true);
//                    }
                    if (opcione.equals("Diagnostico Vehiculo")) {
                        new FrmDiagnosticoVehiculo().setVisible(true);
                    }
                    if (opcione.equals("Cobro")) {
                        new FrmGestionCobro().setVisible(true);
                    }
                    if (opcione.equals("Historial de Ventas")) {
                        new FrmHistorialVentas().setVisible(true);
                    }
                    if (opcione.equals("Inventario")) {
                        new FrmInventario().setVisible(true);
                    }
                    if (opcione.equals("Orden Servicio")) {
                        new FrmOrdenServicio().setVisible(true);
                    }
                    if (opcione.equals("Vehiculos")) {
                        new FrmVehiculo().setVisible(true);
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

}

