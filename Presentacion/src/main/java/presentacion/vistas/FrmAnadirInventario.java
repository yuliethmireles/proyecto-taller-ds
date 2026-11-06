package presentacion.vistas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author Yulieth Mireles
 */
public class FrmAnadirInventario extends JFrame{
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtFactura = new JTextField();
    private final JTextField txtProveedor = new JTextField();
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtAlta = new JTextField();
    private final JTextField txtCosto = new JTextField();
    private final JTextField txtTotal = new JTextField();
    
    public FrmAnadirInventario() {
        
        setTitle("AÑADIR INVENTARIO");
        setSize(500, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("ANADIR INVENTARIO", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        labelBievenida.setForeground(Color.WHITE);
        labelBievenida.setBorder(new EmptyBorder(0,40,0,0));
        panelE.add(labelBievenida, BorderLayout.CENTER);

        // Crear panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        JPanel panelFactura = crearPanel("No.Factura", txtFactura);
        JPanel panelProveedor = crearPanel("Proveedor", txtProveedor);
        
        JPanel panelInformacion = new JPanel(new GridLayout(1, 2, 30, 0));
        panelInformacion.setOpaque(false);
        panelInformacion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelInformacion.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelInformacion.add(crearPanel("Codigo", txtCodigo));
        panelInformacion.add(crearPanel("Nombre", txtNombre));
        
        JPanel panelAlta = crearPanel("Cantidad dar de Alta", txtAlta);
        
        JPanel panelCostos = new JPanel(new GridLayout(1, 2, 30, 0));
        panelCostos.setOpaque(false);
        panelCostos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelCostos.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelCostos.add(crearPanel("Costo Venta", txtCosto));
        panelCostos.add(crearPanel("Total", txtTotal));
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelBotones.setOpaque(false);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton botonGuardar = crearBoton("Añadir");
        botonGuardar.setPreferredSize(new Dimension(180,48));
        panelBotones.add(botonGuardar);
        
        panelCentral.add(panelFactura);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelProveedor);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelInformacion);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelAlta);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelCostos);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonGuardar.addActionListener(e->{
            new JOptionPane().showMessageDialog(this,"Agregado al inventario");
            dispose();
        });
        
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
