package presentacion.vistas;

import infraestructura.dtos.InventarioDTO;
import infraestructura.dtos.ProductoDTO;
import inventario.FachadaInventario;
import inventario.IFachadaInventario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import producto.FachadaProducto;
import producto.IFachadaProducto;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FrmAnadirInventario extends JFrame{
    
    
    private FrmInventario inventarioPantalla;
    private final JComboBox cbxNombreProducto = new JComboBox();
    private final JTextField txtFactura = new JTextField();
    private final JTextField txtProveedor = new JTextField();
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtAlta = new JTextField();
    private final JTextField txtCosto = new JTextField();
    private final JTextField txtTotal = new JTextField();
    private final IFachadaProducto productoFachada;
    private final IFachadaInventario inventarioFachada;
    
    public FrmAnadirInventario(FrmInventario inventarioPantalla) {
        this.inventarioPantalla = inventarioPantalla;
        
        setTitle("AÑADIR INVENTARIO");
        setSize(500, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        this.productoFachada = new FachadaProducto();
        this.inventarioFachada = new FachadaInventario();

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
        cargarProductos();
        panelInformacion.add(crearPanelCombo("Nombre", cbxNombreProducto));
        
        JPanel panelAlta = crearPanel("Cantidad dar de Alta", txtAlta);
        
        JPanel panelCostos = new JPanel(new GridLayout(1, 2, 30, 0));
        panelCostos.setOpaque(false);
        panelCostos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelCostos.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelCostos.add(crearPanel("Costo Venta", txtCosto));
        panelCostos.add(crearPanel("Total", txtTotal));
        
        txtCodigo.setEditable(false);
        txtCosto.setEditable(false);
        txtTotal.setEditable(false);
        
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
        
        cbxNombreProducto.addActionListener(e->{
            ProductoDTO seleccionado = (ProductoDTO) cbxNombreProducto.getSelectedItem();
            if (seleccionado!=null) {
                txtCodigo.setText(seleccionado.codigoProducto());
                String precio = String.valueOf(seleccionado.precio());
                txtCosto.setText(precio);
            }else {
                txtCodigo.setText("");
                txtCosto.setText("");
                txtTotal.setText("");
            }
        });
        
        txtAlta.addKeyListener(new KeyAdapter(){
            @Override
            public void keyReleased(KeyEvent evt) {
                calcularTotal();
            }
        });
        
        botonGuardar.addActionListener(e->{
            String noFactura = txtFactura.getText();
            String proveedor = txtProveedor.getText();
            String codigo = txtCodigo.getText();
            String cantidadAlta = txtAlta.getText();
            int cant = Integer.valueOf(cantidadAlta);
            String costoVenta = txtCosto.getText();
            String total = txtTotal.getText();
            float tot = Float.parseFloat(total);
            ProductoDTO producto = (ProductoDTO) cbxNombreProducto.getSelectedItem();
            try {
                InventarioDTO inventario = new InventarioDTO(null, producto, noFactura, proveedor, cant, tot);
                inventarioFachada.registrarOrden(inventario);
                if(inventarioPantalla!=null) {
                    inventarioPantalla.llenarTabla();
                }
                JOptionPane.showMessageDialog(this, "Inventario registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al registrar el producto"+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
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
    
    private JPanel crearPanel(String textoLabel, JComponent campoTexto) {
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
    
    private JPanel crearPanelCombo(String textoLabel, JComboBox campoOpcion) {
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

    /**
     * Permite cargar los productos que hay en el taller 
     */
    public final void cargarProductos() {
        cbxNombreProducto.removeAllItems();
        List<ProductoDTO> listaProductos = productoFachada.consultarTodos();
        if (listaProductos != null) {
            for (ProductoDTO pdo : listaProductos) {
                cbxNombreProducto.addItem(pdo);
            }
        }
    }
    
    /**
     * Permite calcular y mostrar el total de compra en base a la cantidad del producto y su costo unitario
     */
    private void calcularTotal() {
        try {
            String cantidad = txtAlta.getText().trim();
            String costo = txtCosto.getText().trim();
            if (!cantidad.isEmpty() && !costo.isEmpty()) {
                int cant = Integer.parseInt(cantidad);
                float cost = Float.parseFloat(costo);
                float total = cant * cost;
                String tot = String.valueOf(total);
                txtTotal.setText(tot);
            }else{
                txtTotal.setText("");
            }
        } catch (NumberFormatException e) {
            txtTotal.setText("");
        }
    }
    
    /**
     * Permite Limpiar los campos de la pantalla
     */
    public void eliminarCampos() {
        txtAlta.setText("");
        txtCodigo.setText("");
        txtCosto.setText("");
        txtFactura.setText("");
        txtProveedor.setText("");
        txtTotal.setText("");
    }
    
}
