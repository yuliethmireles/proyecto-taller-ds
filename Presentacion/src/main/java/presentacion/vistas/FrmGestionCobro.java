package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.DetalleOrdenDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.enumeradores.Estado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.stream.Stream;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import orden.FachadaOrden;
import orden.IFachadaOrden;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FrmGestionCobro extends JFrame {

    private final IFachadaCliente clienteFachada = new FachadaCliente();
    private final IFachadaOrden ordenFachada = new FachadaOrden();
    private final JTable tabla;
    private final DefaultTableModel modeloTabla = new DefaultTableModel();
    private final UsuarioDTO usuarioActual;
    private JLabel lblUsuarioActivo;
    private List<OrdenServicioDTO> listaOrdenesPendientes;

    public FrmGestionCobro(UsuarioDTO usuarioActual) {
        this.tabla = new JTable();

        setTitle("GESTION COBRO");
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

        JLabel labelBievenida = new JLabel("GESTION COBRO", SwingConstants.LEFT);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 30));
        labelBievenida.setForeground(Color.WHITE);
        labelBievenida.setBorder(new EmptyBorder(0, 40, 0, 0));
        panelE.add(labelBievenida, BorderLayout.CENTER);

        lblUsuarioActivo = new JLabel();
        lblUsuarioActivo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUsuarioActivo.setForeground(Color.WHITE);
        if (usuarioActual != null) {
            lblUsuarioActivo.setText("Usuario: " + usuarioActual.nombre() + "  |  Rol: " + usuarioActual.rol());
        }
        panelE.add(lblUsuarioActivo, BorderLayout.EAST);

        // Crear panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(30, 50, 20, 50));

        String[] columnas = {"Servicio", "Refacciones", "Cantidad", "Costo", "Total a Pagar"};
        modeloTabla.setColumnIdentifiers(columnas);
        tabla.setModel(modeloTabla);
        cargarOrdenesPendientes();

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modeloTabla);
        tabla.setRowSorter(sorter);

        tabla.setBackground(new Color(55, 55, 55));
        tabla.setForeground(Color.WHITE);
        tabla.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.setRowHeight(35);
        tabla.setGridColor(new Color(70, 70, 70));
        tabla.setSelectionBackground(new Color(80, 80, 80));
        tabla.setSelectionForeground(Color.WHITE);

        JTableHeader cabecera = tabla.getTableHeader();
        cabecera.setBackground(new Color(40, 40, 40));
        cabecera.setForeground(Color.WHITE);
        cabecera.setFont(new Font("Segoe UI", Font.BOLD, 15));
        cabecera.setPreferredSize(new Dimension(0, 40));
        cabecera.setReorderingAllowed(false);

        DefaultTableCellRenderer datosTabla = new DefaultTableCellRenderer();
        datosTabla.setHorizontalAlignment(JLabel.LEFT);
        datosTabla.setBackground(new Color(55, 55, 55));
        datosTabla.setForeground(Color.WHITE);
        tabla.setDefaultRenderer(Object.class, datosTabla);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.getViewport().setBackground(new Color(55, 55, 55));
        scrollTabla.setBorder(new LineBorder(new Color(40, 40, 40), 1, true));
        scrollTabla.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel panelInferior = new JPanel(new BorderLayout(40, 0));
        panelInferior.setOpaque(false);
        panelInferior.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        panelInferior.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton botonCobro = crearBoton("Seleccionar");

        panelInferior.add(botonCobro, BorderLayout.EAST);

        panelCentral.add(scrollTabla);
        panelCentral.add(Box.createVerticalStrut(20));
        panelCentral.add(panelInferior);
        panelCentral.add(Box.createVerticalStrut(15));

        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        botonCobro.addActionListener(e -> {
            // Verifica que el usuario haya seleccionado una fila en la tabla
            int filaVista = tabla.getSelectedRow();
            if (filaVista == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una orden de la tabla primero.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int filaModelo = tabla.convertRowIndexToModel(filaVista);
            OrdenServicioDTO ordenSeleccionada = listaOrdenesPendientes.get(filaModelo);
            new FrmProcesarCobro(usuarioActual, ordenSeleccionada).setVisible(true);
            dispose();
        });
    }

    /**
     * Permite cargar las ordenes que estan pendientes por cobrar
     */
    private void cargarOrdenesPendientes() {
        modeloTabla.setRowCount(0);
        try {
            listaOrdenesPendientes = clienteFachada.consultarTodos().stream()
                    .flatMap(c -> {
                        try {
                            return ordenFachada.obtenerVehiculosCliente(c.id()).stream();
                        } catch (Exception ex) {
                            return Stream.empty();
                        }
                    })
                    .flatMap(v -> {
                        try {
                            return ordenFachada.obtenerHistorial(v.idVehiculo()).stream();
                        } catch (Exception ex) {
                            return Stream.empty();

                        }
                    })
                    .filter(o -> o.estado() == Estado.EN_PROCESO)
                    .toList();

            for (OrdenServicioDTO o : listaOrdenesPendientes) {
                String refacciones = "Sin refacciones";
                int cantidadTotal = 0;
                double costoTotal = 0.0;
                // Recorre los productos de la orden para unir sus nombres y sumar el costo total
                if (o.detalles() != null && !o.detalles().isEmpty()) {
                    StringBuilder nombres = new StringBuilder();
                    for (DetalleOrdenDTO det : o.detalles() ) {
                        if (nombres.length() > 0) {
                            nombres.append(", ");
                        }
                        nombres.append(det.producto().nombre());
                        cantidadTotal += det.cantidad();
                        costoTotal += det.producto().precio() * det.cantidad();
                        
                    }
                    refacciones = nombres.toString();
                    
                }
                // Agrega la fila a la tabla y poniendo los precios a 2 decimales
                modeloTabla.addRow(new Object[]{
                    o.tipoOrden(), refacciones, cantidadTotal,
                    String.format("$%.2f", costoTotal),
                    String.format("$%.2f", costoTotal)
                     
                });
                
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar ordenes: " + ex.getMessage());
        }

    }

    private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        String[] opciones = {"Menu", "Diagnostico Vehiculo",
            "Historial Venta", "Inventario", "Clientes", "Orden Servicio", "Vehiculos"};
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
                    if (opcione.equals("Historial Venta")) {
                        new FrmHistorialVentas(usuarioActual).setVisible(true);
                    }
                    if (opcione.equals("Inventario")) {
                        new FrmInventario(usuarioActual).setVisible(true);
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

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(Color.BLACK);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

}
