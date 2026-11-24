package presentacion.vistas;

import infraestructura.dtos.UsuarioDTO;
import infraestructura.enumeradores.Roles;
import iniciarsesion.FachadaInicioSesion;
import iniciarsesion.IFachadaInicioSesion;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author Yulieth Mireles
 */
public final class FrmLogin extends JFrame{
    
    private JTextField txtUsuario = new JTextField();
    private JPasswordField txtContrasenia = new JPasswordField();
    private final IFachadaInicioSesion inicioSesion;
    
    public FrmLogin(){
        // Configurarcion de la ventana
        this.inicioSesion = new FachadaInicioSesion();
        setTitle("INICIO DE SESION");
        setSize(550, 580);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);
        getContentPane().setBackground(Color.white);
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.WHITE);
        panelE.setPreferredSize(new Dimension(0, 80));
        
        JLabel labelBievenida = new JLabel("INICIO DE SESION", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 20));
        labelBievenida.setForeground(Color.BLACK);
        panelE.add(labelBievenida, BorderLayout.CENTER);
        
        // Crear panel central
        JPanel panelCentral = new JPanel(new GridLayout(5, 1, 25, 25));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60));
        
        txtUsuario = crearTextoCampo();
        mensajeUsuario(txtUsuario,"Usuario");
        panelCentral.add(txtUsuario);
        
        txtContrasenia = crearContraseniaCampo();
        mensajeContrasenia(txtContrasenia,"Contraseña");
        panelCentral.add(txtContrasenia);
       
        JButton botonInicioSesion = crearBoton("Iniciar Sesion");
        JButton botonRegistrarEmpleado = crearBoton("Registrar Empleado");
        
        // Creacion de eventos
        botonInicioSesion.addActionListener(e -> {
            String nombre = txtUsuario.getText();
            String contrasenia = new String(txtContrasenia.getPassword());
            try {
                UsuarioDTO usuarioIniciado = inicioSesion.inicioSesion(nombre, contrasenia);
                JOptionPane.showMessageDialog(this, "Bienvenido, "+usuarioIniciado.nombre()+" ("+usuarioIniciado.rol()+")");
                FrmMenu menu = new FrmMenu(usuarioIniciado);
                menu.setVisible(true);
                eliminarCampos();
                this.dispose();
            } catch (Exception ex) {
                eliminarCampos();
                JOptionPane.showMessageDialog(this, ex.getMessage(),"Error de acceso", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        botonRegistrarEmpleado.addActionListener(e->{
            String nombre = txtUsuario.getText();
            String contrasenia = new String(txtContrasenia.getPassword());
            if (nombre.isEmpty() || nombre.equals("Usuario") ||
                contrasenia.trim().isEmpty() || contrasenia.equals("Contraseña")) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa el usuario y la contraseña.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                UsuarioDTO usuarioNuevo = new UsuarioDTO(null, nombre, contrasenia, Roles.ADMINISTRADOR);
                inicioSesion.registraUsuario(usuarioNuevo);
                JOptionPane.showMessageDialog(this, "Empleado registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                new FrmLogin().setVisible(true);
                eliminarCampos();
                this.dispose();
            } catch (Exception ex) {
                eliminarCampos();
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        panelCentral.add(botonInicioSesion);
        panelCentral.add(botonRegistrarEmpleado);
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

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
    
    private JTextField crearTextoCampo() {
        JTextField txt = new JTextField();
        txt.setMaximumSize(new Dimension(320,42));
        txt.setPreferredSize(new Dimension(320,42));
        txt.setFont(new Font("Segoe UI", Font.BOLD, 13));
        txt.setBorder(new CompoundBorder(
            new LineBorder(Color.BLACK,1,true),
            new EmptyBorder(5,12,5,12)
        ));
        return txt;
    }
    
    private JPasswordField crearContraseniaCampo() {
        JPasswordField contra = new JPasswordField();
        contra.setMaximumSize(new Dimension(320,42));
        contra.setPreferredSize(new Dimension(320,42));
        contra.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contra.setBorder(new CompoundBorder(
            new LineBorder(Color.BLACK,1,true),
            new EmptyBorder(5,12,5,12)
        ));
        return contra;
    }
    
    public void mensajeUsuario(JTextField texto, String mensaje) {
        texto.setText(mensaje);
        texto.setForeground(Color.GRAY);
        texto.addFocusListener(new FocusAdapter(){
            @Override
            public void focusGained(FocusEvent e) {
                if(texto.getText().equals(mensaje)) {
                    texto.setText("");
                    texto.setForeground(new Color(30,30,30));
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if(texto.getText().isEmpty()) {
                    texto.setText(mensaje);
                    texto.setForeground(Color.GRAY);
                }
            }
        });
    }
    
    public void eliminarCampos() {
        txtContrasenia.setText("");
        txtUsuario.setText("");
    }
    
    public void mensajeContrasenia(JPasswordField contrasenia, String mensaje) {
        contrasenia.setEchoChar((char)0);
        contrasenia.setText(mensaje);
        contrasenia.setForeground(Color.GRAY);
        
        contrasenia.addFocusListener(new FocusAdapter(){
            @Override
            public void focusGained(FocusEvent e) {
                String contra = String.valueOf(contrasenia.getPassword());
                if(contra.equals(mensaje)) {
                    contrasenia.setText("");
                    contrasenia.setEchoChar('•');
                    contrasenia.setForeground(new Color(30,30,30));
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                String contra = String.valueOf(contrasenia.getPassword());
                if(contra.isEmpty()) {
                    contrasenia.setEchoChar((char)0);
                    contrasenia.setText(mensaje);
                    contrasenia.setForeground(Color.GRAY);
                }
            }
        });
    }
}

