package presentacion.vistas;

import infraestructura.dtos.InventarioDTO;
import infraestructura.dtos.UsuarioDTO;
import inventario.FachadaInventario;
import inventario.IFachadaInventario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public final class FrmInventario extends JFrame{
    
    private final JTable tabla;
    private final DefaultTableModel modeloTabla = new DefaultTableModel();
    private final IFachadaInventario inventarioFachada = new FachadaInventario();
    private final UsuarioDTO usuarioActual;
    private JLabel lblUsuarioActivo;   
    private final JTextField textoBuscar = new JTextField();
    
    public FrmInventario(UsuarioDTO usuarioActual) {
        this.tabla = new JTable();
        
        setTitle("INVENTARIO");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.usuarioActual = usuarioActual;

        configurarMenu();
        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("INVENTARIO", SwingConstants.LEFT);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 30));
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
        panelCentral.setBorder(BorderFactory.createEmptyBorder(30, 50, 20, 50));

        JPanel panelBusqueda = new JPanel(new BorderLayout(15,0));
        panelBusqueda.setOpaque(false);
        panelBusqueda.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        panelBusqueda.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        textoBuscar.setFont(new Font("Segoe UI", Font.BOLD, 20));
        textoBuscar.setBackground(new Color(230,230,230));
        textoBuscar.setForeground(new Color(50,50,50));
        textoBuscar.setBorder(new CompoundBorder(
            new LineBorder(new Color(220,220,220),1,true),
            new EmptyBorder(8,15,8,15)
        ));
        
        JButton botonAgregar = crearBoton("+");
        botonAgregar.setPreferredSize(new Dimension(45,45));
       
        panelBusqueda.add(textoBuscar, BorderLayout.CENTER);
        panelBusqueda.add(botonAgregar, BorderLayout.EAST);
        
        String[] columnas = {"Codigo", "Nombre","Cantidad"};
        modeloTabla.setColumnIdentifiers(columnas);
        tabla.setModel(modeloTabla);
        
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modeloTabla);
        tabla.setRowSorter(sorter);
        
        llenarTabla();
        
        tabla.setBackground(new Color(55,55,55));
        tabla.setForeground(Color.WHITE);
        tabla.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.setRowHeight(35);
        tabla.setGridColor(new Color(70,70,70));
        tabla.setSelectionBackground(new Color(80,80,80));
        tabla.setSelectionForeground(Color.WHITE);
        
        JTableHeader cabecera = tabla.getTableHeader();
        cabecera.setBackground(new Color(40,40,40));
        cabecera.setForeground(Color.WHITE);
        cabecera.setFont(new Font("Segoe UI", Font.BOLD, 15));
        cabecera.setPreferredSize(new Dimension(0,40));
        cabecera.setReorderingAllowed(false);
        
        DefaultTableCellRenderer datosTabla = new DefaultTableCellRenderer();
        datosTabla.setHorizontalAlignment(JLabel.LEFT);
        datosTabla.setBackground(new Color(55,55,55));
        datosTabla.setForeground(Color.WHITE);
        tabla.setDefaultRenderer(Object.class, datosTabla);
        
        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.getViewport().setBackground(new Color(55,55,55));
        scrollTabla.setBorder(new LineBorder(new Color(40,40,40),1,true));
        scrollTabla.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panelCentral.add(panelBusqueda);
        panelCentral.add(Box.createVerticalStrut(20));
        panelCentral.add(scrollTabla);
        panelCentral.add(Box.createVerticalStrut(15));
        
        textoBuscar.addKeyListener(new KeyAdapter(){
            @Override
            public void keyReleased(KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonAgregar.addActionListener(e-> {
            new FrmAnadirInventario(this).setVisible(true);
        });
        
    }

    private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        String[] opciones = {"Menu", "Diagnostico Vehiculo",
            "Cobro", "Historial de Ventas","Clientes","Orden Servicio","Vehiculos"};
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
                    if (opcione.equals("Clientes")) {
                        new FrmCliente(usuarioActual).setVisible(true);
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
    
    public void llenarTabla() {
        modeloTabla.setRowCount(0);
        List<InventarioDTO> inventario = inventarioFachada.consultarTodos();
        for (int i = 0; i < inventario.size(); i++) {
            Object[] fila = {inventario.get(i).producto().codigoProducto(), inventario.get(i).producto().nombre(),inventario.get(i).cantidadProducto()};
            modeloTabla.addRow(fila);
        }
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
    
    private void txtBuscarKeyReleased(KeyEvent evt) {
        String criterioBusqueda = textoBuscar.getText().trim();
        DefaultTableModel modeloObtenido = (DefaultTableModel) tabla.getModel();
        TableRowSorter<DefaultTableModel> ordenador = new TableRowSorter<>(modeloObtenido);
        tabla.setRowSorter(ordenador);
        ordenador.setRowFilter(RowFilter.regexFilter("(?i)"+criterioBusqueda));
    }

}


