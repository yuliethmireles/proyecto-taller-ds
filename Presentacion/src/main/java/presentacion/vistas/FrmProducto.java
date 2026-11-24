package presentacion.vistas;

import infraestructura.dtos.ProductoDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.enumeradores.TipoProducto;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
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
import producto.FachadaProducto;
import producto.IFachadaProducto;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FrmProducto extends JFrame{
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtCodigo = new JTextField();
    private final IFachadaProducto productoFachada;
    private final UsuarioDTO usuarioActual;
    private JLabel lblUsuarioActivo;   
    private ProductoDTO productoSeleccionado;
    private JComboBox<TipoProducto> cbxTipoProducto = new JComboBox();
    
    public FrmProducto(UsuarioDTO usuarioActual) {
        
        setTitle("AÑADIR PRODUCTO");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.productoFachada = new FachadaProducto();
        this.usuarioActual = usuarioActual;

        configurarMenu();
        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("ANADIR PRODUCTO", SwingConstants.CENTER);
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
        
        JPanel panelCodigo = crearPanel("Codigo", txtCodigo);
        JPanel panelNombre = crearPanel("Nombre", txtNombre);
        JPanel panelPrecio = crearPanel("Precio por unidad", txtPrecio);
        cbxTipoProducto = crearComboProducto();
        JPanel panelTipo = crearPanel("Tipo Producto", cbxTipoProducto);
        
        JPanel panelBotones1 = new JPanel(new GridLayout(2, 2, 30, 0));
        panelBotones1.setOpaque(false);
        panelBotones1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panelBotones1.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton botonAniadir = crearBoton("Añadir");
        botonAniadir.setPreferredSize(new Dimension(180,48));
        JButton botonEliminar = crearBoton("Eliminar");
        botonEliminar.setEnabled(false);
        botonEliminar.setPreferredSize(new Dimension(180,48));
        panelBotones1.add(botonAniadir);
        panelBotones1.add(botonEliminar);
        JButton botonEditar = crearBoton("Editar");
        botonEditar.setEnabled(false);
        botonAniadir.setPreferredSize(new Dimension(180,48));
        JButton botonBuscar = crearBoton("Buscar");
        botonEliminar.setPreferredSize(new Dimension(180,48));
        panelBotones1.add(botonEditar);
        panelBotones1.add(botonBuscar);
        
        panelCentral.add(panelCodigo);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelNombre);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelPrecio);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelTipo);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones1);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonAniadir.addActionListener(e->{
            String nombre = txtNombre.getText();
            String codigo = txtCodigo.getText();
            String precio = txtPrecio.getText();
            TipoProducto tipoProducto = (TipoProducto) cbxTipoProducto.getSelectedItem();
            float preciofloat = Float.parseFloat(precio);
            try {
                ProductoDTO producto = new ProductoDTO(null,codigo,nombre,preciofloat,tipoProducto);
                productoFachada.registrarProducto(producto);
                JOptionPane.showMessageDialog(this, "Producto registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar el producto", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonBuscar.addActionListener(e->{
            String nombreBuscar = txtNombre.getText();
            if (nombreBuscar.isBlank()) {
                JOptionPane.showMessageDialog(this, "Ingrese el nombre del producto a buscar", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try {
                List<ProductoDTO> listaProductos = productoFachada.buscarProductoNombre(nombreBuscar);
                if (listaProductos.isEmpty()) {
                    productoSeleccionado = null;
                    botonEliminar.setEnabled(false);
                    botonEditar.setEnabled(false);
                    JOptionPane.showMessageDialog(this,"No se encontraron productos con ese nombre","Sin resultados",JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                if (listaProductos.size() == 1) {
                    productoSeleccionado = listaProductos.get(0);
                }else {
                    String[] opciones = new String[listaProductos.size()];
                    for (int i = 0; i < listaProductos.size(); i++) {
                        ProductoDTO p = listaProductos.get(i);
                        opciones[i] = p.nombre()+" | Codigo: "+p.codigoProducto()+" | Tipo: "+p.tipoProducto();
                    }
                    String eleccion = (String) JOptionPane.showInputDialog(
                            this,
                            "Se encontraron varios productos. Selecciona el correcto: ",
                            "Seleccionar producto",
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
                            productoSeleccionado = listaProductos.get(i);
                            break;
                        }
                    }
                }
                if(productoSeleccionado!=null) {
                    txtNombre.setText(productoSeleccionado.nombre());
                    txtCodigo.setText(productoSeleccionado.codigoProducto());
                    String precioTexto = String.valueOf(productoSeleccionado.precio());
                    txtPrecio.setText(precioTexto);
                    cbxTipoProducto.setSelectedItem(productoSeleccionado.tipoProducto());
                    botonEliminar.setEnabled(true);
                    botonEditar.setEnabled(true);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al buscar el producto"+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
            
        });
        
        
        botonEliminar.addActionListener(e->{
            try {
                productoFachada.eliminarProducto(productoSeleccionado.codigoProducto());
                JOptionPane.showMessageDialog(this,"Producto eliminado correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al eliminar el producto", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEditar.addActionListener(e->{
            if (productoSeleccionado==null) {
                JOptionPane.showMessageDialog(this,"Seleccione el producto para editar","Aviso",JOptionPane.WARNING_MESSAGE);
                return;
            }
            String nombre = txtNombre.getText().trim();
            String codigo = txtCodigo.getText().trim();
            String precio = txtPrecio.getText().trim();
            float precioFloat = Float.parseFloat(precio);
            TipoProducto tipoProducto = (TipoProducto) cbxTipoProducto.getSelectedItem();
            try {
                ProductoDTO productoActualizar = new ProductoDTO(productoSeleccionado.id(), codigo, nombre, precioFloat, tipoProducto);
                productoFachada.actualizarProducto(productoActualizar);
                JOptionPane.showMessageDialog(this,"Producto actualizado correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                botonEditar.setEnabled(false);
                botonEliminar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al actualizar el producto "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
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
    
    public void eliminarCampos() {
        txtCodigo.setText("");
        txtPrecio.setText("");
        txtNombre.setText("");
        productoSeleccionado = null;
        cbxTipoProducto.setSelectedIndex(-1);
    }
    
     private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        String[] opciones = {"Menu", "Diagnostico Vehiculo",
            "Cobro", "Historial de Ventas","Inventario","Orden Servicio","Vehiculos","Cliente"};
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
                    if (opcione.equals("Cliente")) {
                        new FrmCliente(usuarioActual).setVisible(true);
                    }
                }
            });
            barraMenu.add(menu);

        }
        setJMenuBar(barraMenu);

    }
    
    private JComboBox<TipoProducto> crearComboProducto() {
        JComboBox<TipoProducto> combo = new JComboBox<>(TipoProducto.values());
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        combo.setPreferredSize(new Dimension(100, 40));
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
                    setText("Selecciona un tipo de producto");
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

