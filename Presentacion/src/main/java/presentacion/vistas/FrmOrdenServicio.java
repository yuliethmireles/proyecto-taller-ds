package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.DetalleOrdenDTO;
import infraestructura.dtos.InventarioDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.ProductoDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Estado;
import infraestructura.enumeradores.TipoReparacion;
import infraestructura.enumeradores.TipoServicio;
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
import java.awt.HeadlessException;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import orden.FachadaOrden;
import orden.IFachadaOrden;
import producto.FachadaProducto;
import producto.IFachadaProducto;
import vehiculo.FachadaVehiculo;
import vehiculo.IFachadaVehiculo;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FrmOrdenServicio extends JFrame {
    
    private final JTextField txtTelefono = new JTextField();
    private final String[] tipo = {"Servicio","Reparacion"};
    private final JComboBox<String> cbxTipoServicio = new JComboBox<>(tipo);
    private final JComboBox<Object> cbxDetalleServicio = new JComboBox<>();
    private final JComboBox<ClienteDTO> cbxNombreCliente = new JComboBox<>();
    private final JComboBox<VehiculoDTO> cbxVehiculo = new JComboBox<>();
    private final JComboBox<ProductoDTO> cbxProducto = new JComboBox<>();
    private final JTextField txtCantidad = new JTextField("1");
    private final IFachadaProducto productoFachada;
    private final IFachadaCliente clienteFachada;
    private final IFachadaVehiculo vehiculoFachada;
    private final IFachadaOrden ordenServicio;
    private final UsuarioDTO usuarioActual;
    private final IFachadaInventario inventarioFachada;
    private JLabel lblUsuarioActivo;   
    private List<ClienteDTO> listarClientes = new ArrayList<>();
    private OrdenServicioDTO ordenSeleccionada = null;
    
    private final DefaultTableModel modeloTabla = new DefaultTableModel() {
        public boolean isCellEditable (int r, int c) {
            return false;
        }
    };
    private final JTable tablaOrdenes = new JTable(modeloTabla);
    private final JTextField txtFiltroTabla = new JTextField();
    private List<OrdenServicioDTO> listaTodasLasOrdenes = new ArrayList<>();
    
    public FrmOrdenServicio(UsuarioDTO usuarioActual) {
        
        setTitle("ORDEN SERVICIO");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.usuarioActual = usuarioActual;
        this.clienteFachada = new FachadaCliente();
        this.vehiculoFachada = new FachadaVehiculo();
        this.ordenServicio = new FachadaOrden();
        this.productoFachada = new FachadaProducto();
        this.inventarioFachada = new FachadaInventario();

        configurarMenu();
        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("ORDEN SERVICIO", SwingConstants.CENTER);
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
        
        JPanel panelTipoOrden = new JPanel(new GridLayout(1,2,30,0));
        panelTipoOrden.setOpaque(false);
        panelTipoOrden.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelTipoOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelTipoOrden.add(crearPanel("Tipo de Orden", cbxTipoServicio));
        panelTipoOrden.add(crearPanel("Especificacion", cbxDetalleServicio));
        cargarDetallesTipoOrden();
        cbxTipoServicio.addActionListener(e -> cargarDetallesTipoOrden());
        
        JPanel panelNombre = new JPanel(new BorderLayout(15,0));
        panelNombre.setOpaque(false);
        panelNombre.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        panelNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton botonAgregarCliente = crearBoton("+");
        botonAgregarCliente.setPreferredSize(new Dimension(45,25));
        
        panelNombre.add(crearPanel("Nombre Cliente: ", cbxNombreCliente), BorderLayout.CENTER);
        panelNombre.add(botonAgregarCliente, BorderLayout.EAST);
        
        JPanel panelVehiculo = new JPanel(new BorderLayout(15,0));
        panelVehiculo.setOpaque(false);
        panelVehiculo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        panelVehiculo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton botonAgregarVehiculo = crearBoton("+");
        botonAgregarVehiculo.setPreferredSize(new Dimension(45,25));
        
        panelVehiculo.add(crearPanel("Vehiculo: ", cbxVehiculo), BorderLayout.CENTER);
        panelVehiculo.add(botonAgregarVehiculo, BorderLayout.EAST);
        
        txtTelefono.setEditable(false);
        JPanel panelTelefono = crearPanel("Telefono", txtTelefono);
        
        JPanel panelRefaccion = new JPanel(new GridLayout(1,2,30,0));
        panelRefaccion.setOpaque(false);
        panelRefaccion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelRefaccion.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelRefaccion.add(crearPanel("Refaccion / Producto", cbxProducto));
        panelRefaccion.add(crearPanel("Cantidad", txtCantidad));
        // Consulta todos los productos disponibles en la base de datos y agregar al combo
        try {
            List<ProductoDTO> listaProductos = productoFachada.consultarTodos();
            if (listaProductos != null) {
                for (ProductoDTO p : listaProductos) {
                    cbxProducto.addItem(p);
                }
            }
            cbxProducto.setSelectedIndex(-1);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar productos: " + ex.getMessage());
        }
        
        cbxProducto.addActionListener(e->{
            Object seleccionado = cbxProducto.getSelectedItem();
            try {
                if (seleccionado instanceof ProductoDTO prod) {
                    InventarioDTO inv = inventarioFachada.consultarPorCodigoProducto(prod.id());
                    if (inv==null || inv.cantidadProducto()<=0) {
                        JOptionPane.showMessageDialog(this, "El producto "+prod.nombre()+" no cuenta con inventario.", "Sin Inventario",JOptionPane.WARNING_MESSAGE);
                        txtCantidad.setText("");
                        txtCantidad.setEditable(false);
                    }else {
                        txtCantidad.setEditable(true);
                    }
                }else {
                    txtCantidad.setText("");
                    txtCantidad.setEditable(false);
                }
            }catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al verificar el inventario: "+ex.getMessage(), "Error",JOptionPane.ERROR_MESSAGE);           
            }
            
        });
        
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
        
        JButton botonLimpiar = crearBoton("Limpiar");
        botonLimpiar.setPreferredSize(new Dimension(180, 48));
        panelBotones.add(botonLimpiar);
        // Configurar las columnas y el ordenamiento de la tabla de ordenes
        modeloTabla.setColumnIdentifiers(new String[]{"ID", "Tipo de Orden", "Cliente", "Vehiculo", "Estado", "Fecha"});
        tablaOrdenes.setRowHeight(28);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modeloTabla);
        tablaOrdenes.setRowSorter(sorter);
        // Filtrar las filas de la tabla en tiempo real segun lo escrito la tabla de ordenes
        txtFiltroTabla.addKeyListener(new KeyAdapter(){
            public void keyReleased(KeyEvent e){
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + txtFiltroTabla.getText().trim()));
            }
        });
        // Carga los datos de la orden seleccionada en el formulario cuando hacer clic en una fila
        tablaOrdenes.getSelectionModel().addListSelectionListener(e ->{
            if (!e.getValueIsAdjusting() && tablaOrdenes.getSelectedRow() != -1) {
                int fila = tablaOrdenes.convertRowIndexToModel(tablaOrdenes.getSelectedRow());
                cargarOrdenEnFormulario(listaTodasLasOrdenes.get(fila), botonEditar, botonEliminar);
            }
        });
        
        JScrollPane scrollTabla = new JScrollPane(tablaOrdenes);
        scrollTabla.setPreferredSize(new Dimension(0, 250));
        scrollTabla.setAlignmentX(Component.LEFT_ALIGNMENT);
        
       
        
        
        panelCentral.add(panelTipoOrden);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelNombre);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelVehiculo);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelTelefono);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelRefaccion);
        panelCentral.add(Box.createVerticalStrut(35));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalStrut(15));
        panelCentral.add(crearPanel("Buscar en todas las ordenes:", txtFiltroTabla));
        panelCentral.add(Box.createVerticalStrut(8));
        panelCentral.add(scrollTabla);        
        // Agregar desplazamiento vertical al panel principal
        JScrollPane scrollPrincipal = new JScrollPane(panelCentral);
        scrollPrincipal.setBorder(null);
        scrollPrincipal.getVerticalScrollBar().setUnitIncrement(16);
        
        add(panelE, BorderLayout.NORTH);
        add(scrollPrincipal, BorderLayout.CENTER);
        
        botonAgregarCliente.addActionListener(e->{
            new FrmCliente(usuarioActual).setVisible(true);dispose();
        });
        
        botonAgregarVehiculo.addActionListener(e->{
            new FrmVehiculo(usuarioActual).setVisible(true);dispose();
        });
        
        botonLimpiar.addActionListener(e -> {
            eliminarCampos();
            tablaOrdenes.clearSelection();
            botonEditar.setEnabled(false);
            botonEliminar.setEnabled(false);
        });
        
        botonBuscar.addActionListener(e->{
            ClienteDTO cliente =  (ClienteDTO) cbxNombreCliente.getSelectedItem();
            if (cliente==null) {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente para verificar sus ordenes", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try {
                List<OrdenServicioDTO> historialOrdenes = ordenServicio.consultarTodos();
                List<OrdenServicioDTO> listaOrdenes = new ArrayList<>();
                if (historialOrdenes!=null) {
                    for (OrdenServicioDTO ordenes : historialOrdenes) {
                        if (ordenes.cliente()!=null && Objects.equals(ordenes.cliente().id(), cliente.id()) && ordenes.estado()!=Estado.CANCELADA && ordenes.estado()!=Estado.COMPLETADA) {
                            listaOrdenes.add(ordenes);
                        }
                    }
                }
                if (listaOrdenes.isEmpty()) {
                    ordenSeleccionada = null;
                    botonEditar.setEnabled(false);
                    botonEliminar.setEnabled(false);
                    JOptionPane.showMessageDialog(this, "Este cliente no tiene ninguna orden registrada", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                
                if(listaOrdenes.size()==1) {
                    ordenSeleccionada = listaOrdenes.get(0);
                }else {
                    DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                    String[] opciones = new String[listaOrdenes.size()];
                    for (int i = 0; i < listaOrdenes.size(); i++) {
                        OrdenServicioDTO os = listaOrdenes.get(i);
                        String placa = (os.vehiculo()!=null) ? os.vehiculo().placa():"Sin vehiculo";
                        String fecha = (os.fechaHora()!=null) ? os.fechaHora().format(formatoFecha): "";
                        opciones[i] = "Orden # "+os.idOrden()+" | "+os.tipoOrden()+" | Placa: "+placa+" | Estado: "+os.estado()+" ("+fecha+")";
                    }
                    String eleccion = (String) JOptionPane.showInputDialog(
                            this,
                            "Se encontraron varias ordenes registradas a ese cliente. Seleccione una: ",
                            "Seleccionar Orden Servicio",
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
                            ordenSeleccionada = listaOrdenes.get(i);
                            break;
                        }
                    }
                }
                if (ordenSeleccionada!=null) {
                    
                    if (ordenSeleccionada.cliente()!=null) {
                        for (int i = 0; i < cbxNombreCliente.getItemCount(); i++) {
                            ClienteDTO clt = cbxNombreCliente.getItemAt(i);
                            if (clt!=null && Objects.equals(clt.id(), ordenSeleccionada.cliente().id())) {
                                cbxNombreCliente.setSelectedIndex(i);
                                break;
                            }
                        }
                    }
                    if (ordenSeleccionada.telefono() != null) {
                        txtTelefono.setText(ordenSeleccionada.telefono());
                    } else {
                        txtTelefono.setText("");
                    }
                    
                    cbxProducto.setSelectedIndex(-1);
                    txtCantidad.setText("1");
                    // Si la orden tiene refacciones registradas, muestra la primera en el combo y su cantidad
                    if (ordenSeleccionada.detalles() != null && !ordenSeleccionada.detalles().isEmpty()) {
                        DetalleOrdenDTO primerDetalle = ordenSeleccionada.detalles().get(0);
                        if (primerDetalle.producto() != null) {
                            for (int i = 0; i < cbxProducto.getItemCount(); i++) {
                               ProductoDTO p = cbxProducto.getItemAt(i);
                                if (p != null && Objects.equals(p.id(), primerDetalle.producto().id())) {
                                    cbxProducto.setSelectedIndex(i);
                                    break;
                                }
                                
                            }
                            
                        }
                        txtCantidad.setText(String.valueOf(primerDetalle.cantidad()));
                        
                    }
                    
                    cbxVehiculo.setSelectedIndex(-1);
                    if (ordenSeleccionada.vehiculo()!=null) {
                        for (int i = 0; i < cbxVehiculo.getItemCount(); i++) {
                            VehiculoDTO vhc = cbxVehiculo.getItemAt(i);
                            if (vhc!=null && Objects.equals(vhc.idVehiculo(), ordenSeleccionada.vehiculo().idVehiculo())) {
                                cbxVehiculo.setSelectedIndex(i);
                                break;
                            }
                        }
                    }
                    String tipoGuardado = ordenSeleccionada.tipoOrden();
                    if (tipoGuardado != null && tipoGuardado.contains(" - ") ) {
                        String[] partes = tipoGuardado.split(" - ", 2);
                        cbxTipoServicio.setSelectedItem(partes[0]);
                        cargarDetallesTipoOrden();
                        for (int i = 0; i < cbxDetalleServicio.getItemCount(); i++) {
                            if (cbxDetalleServicio.getItemAt(i).toString().equals(partes[1])) {
                                cbxDetalleServicio.setSelectedIndex(i);
                                break;
                            }
                            
                        }
                    }else{
                        cbxTipoServicio.setSelectedItem(tipoGuardado);
                    }
                    botonEditar.setEnabled(true);
                    botonEliminar.setEnabled(true);
                }        
            } catch (HeadlessException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al buscar la orden", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEditar.addActionListener(e->{
            if (ordenSeleccionada==null) {
                JOptionPane.showMessageDialog(this,"Seleccione el cliente de la orden a editar","Aviso",JOptionPane.WARNING_MESSAGE);
                return;
            }
            String telefono = txtTelefono.getText();
            VehiculoDTO vehiculo = (VehiculoDTO) cbxVehiculo.getSelectedItem();
            ClienteDTO cliente = (ClienteDTO) cbxNombreCliente.getSelectedItem();
            String tipoOrden = ObtenerTipoOrdenFormateado();
            try {
                // Crea la lista de detalles con el producto seleccionado y la cantidad escrita
                List<DetalleOrdenDTO> detalles = new ArrayList<>();
                ProductoDTO proSeleccionado = (ProductoDTO) cbxProducto.getSelectedItem();
                if (proSeleccionado != null && !txtCantidad.getText().isBlank()) {
                    int cant = Integer.parseInt(txtCantidad.getText().trim());
                    detalles.add(new DetalleOrdenDTO(null, proSeleccionado, cant));
                    
                    
                }
                OrdenServicioDTO ordenActualizada = new OrdenServicioDTO(ordenSeleccionada.idOrden(), LocalDateTime.now(), telefono, tipoOrden, Estado.EN_PROCESO, vehiculo, usuarioActual, cliente, detalles);
                ordenServicio.actualizarOrden(ordenActualizada);
                JOptionPane.showMessageDialog(this,"Orden actualizada correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                cargarTablaOrdenes();
                botonEditar.setEnabled(false);
                botonEliminar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error al actualizar la orden"+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonEliminar.addActionListener(e->{
            try {
                if (ordenSeleccionada.estado() != Estado.COMPLETADA) {
                    ordenServicio.actualizarEstadoOrden(ordenSeleccionada.idOrden(), Estado.CANCELADA);
                    ordenServicio.cancelarOrdenServicio(ordenSeleccionada.idOrden());
                    JOptionPane.showMessageDialog(this,"Orden eliminada correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                    eliminarCampos();
                    cargarTablaOrdenes();
                    botonEliminar.setEnabled(false);
                    botonEditar.setEnabled(false);
                }else {
                    JOptionPane.showMessageDialog(this,"La orden ya esta compleatda, no se puede eliminar","Aviso",JOptionPane.WARNING_MESSAGE);
                    eliminarCampos();
                    cargarTablaOrdenes();
                    botonEliminar.setEnabled(false);
                    botonEditar.setEnabled(false);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al eliminar la orden", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botonGuardar.addActionListener(e->{
            String telefono = txtTelefono.getText();
            VehiculoDTO vehiculo = (VehiculoDTO) cbxVehiculo.getSelectedItem();
            Object clienteSelec = cbxNombreCliente.getSelectedItem();
            if (!(clienteSelec instanceof ClienteDTO clt)) {
                JOptionPane.showMessageDialog(this, "Selecciona un cliente valido de la lista.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String tipoOrden = ObtenerTipoOrdenFormateado();
            try {
                // Crea la lista de detalles con el producto seleccionado y la cantidad escrita
                List<DetalleOrdenDTO> detalles = new ArrayList<>();
                Object proSeleccionado = cbxProducto.getSelectedItem();
                if (proSeleccionado instanceof ProductoDTO prodSelec && !txtCantidad.getText().isBlank()) {
                    InventarioDTO inv = inventarioFachada.consultarPorCodigoProducto(prodSelec.id());
                    if (inv==null || inv.cantidadProducto()<=0) {
                        JOptionPane.showMessageDialog(this, "El producto no cuenta con inventario", "Sin Inventario", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    int cant = Integer.parseInt(txtCantidad.getText().trim());
                    if (cant > inv.cantidadProducto()) {
                        JOptionPane.showMessageDialog(this, "Inventario insuficiente. Disponible: "+inv.cantidadProducto(), "Stock Insuficiente", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    if (cant<=0) {
                        JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0.", "Cantidad Invalida", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    detalles.add(new DetalleOrdenDTO(null, prodSelec, cant));
                }
                OrdenServicioDTO ordenS = new OrdenServicioDTO(null, LocalDateTime.now(), telefono, tipoOrden, Estado.EN_PROCESO, vehiculo, usuarioActual, clt, detalles);
                ordenServicio.registrarOrden(ordenS);
                JOptionPane.showMessageDialog(this, "Orden registrada correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                eliminarCampos();
                cargarTablaOrdenes();
                botonEliminar.setEnabled(false);
                botonEditar.setEnabled(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar la orden ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        try {
            listarClientes = clienteFachada.consultarTodos();
            cbxNombreCliente.removeAllItems();
            for (ClienteDTO c : listarClientes) {
                cbxNombreCliente.addItem(c);
            }
            cbxNombreCliente.setSelectedIndex(-1);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al cargar los clientes ", JOptionPane.ERROR_MESSAGE);
        }
        cbxNombreCliente.setEditable(true);
        cbxNombreCliente.setRenderer(new DefaultListCellRenderer(){
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof  ClienteDTO c) {
                    setText(c.nombre());
                }
                return this;
            }
        });
        
        JTextField filtroCliente = (JTextField) cbxNombreCliente.getEditor().getEditorComponent();
        filtroCliente.addKeyListener(new KeyAdapter(){
            @Override
            public void keyReleased(KeyEvent evt) {
                int tecla = evt.getKeyCode();
                if(tecla==KeyEvent.VK_UP || tecla==KeyEvent.VK_DOWN || tecla==KeyEvent.VK_ENTER) {
                    return;
                }
                String textoEscrito = filtroCliente.getText();
                DefaultComboBoxModel<ClienteDTO> modeloFiltro = new DefaultComboBoxModel<>();
                
                for (ClienteDTO c : listarClientes) {
                    if (c.nombre().toLowerCase().contains(textoEscrito.toLowerCase().trim())) {
                        modeloFiltro.addElement(c);
                    }
                }
                
                cbxNombreCliente.setModel(modeloFiltro);
                filtroCliente.setText(textoEscrito);
                cbxNombreCliente.setSelectedItem(textoEscrito);
                
                if (modeloFiltro.getSize()>0&&!textoEscrito.isBlank()) {
                    cbxNombreCliente.showPopup();
                }else {
                    cbxNombreCliente.hidePopup();
                }
            }
        });
        
        
        cbxNombreCliente.addActionListener(e->{
            Object clienteSelect = cbxNombreCliente.getSelectedItem();
            if (clienteSelect instanceof  ClienteDTO clienteMostrar) {
                filtroCliente.setText(clienteMostrar.nombre());
                if (clienteMostrar.telefono() != null) {
                    txtTelefono.setText(clienteMostrar.telefono());
                }else{
                    txtTelefono.setText("");
                }
                carrosCliente();
            }else if (clienteSelect == null) {
                txtTelefono.setText("");
                cbxVehiculo.removeAllItems();
            }
        });
        cargarTablaOrdenes();
    }

    private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        String[] opciones = {"Menu", "Diagnostico Vehiculo",
            "Cobro", "Historial de Ventas","Inventario","Cliente","Vehiculos"};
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
                    if (opcione.equals("Cliente")) {
                        new FrmCliente(usuarioActual).setVisible(true);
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
    
    private JPanel crearPanel(String textoLabel, JComboBox campoOpcion) {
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
     * LLena el combo combo con los servicios o reparaciones segun lo elegido
     */
    private void cargarDetallesTipoOrden(){
        cbxDetalleServicio.removeAllItems();
        String categoria = String.valueOf(cbxTipoServicio.getSelectedItem());
        if ("Servicio".equals(categoria)) {
            for (TipoServicio s : TipoServicio.values()) {
                cbxDetalleServicio.addItem(s);
                
            }
        }else if("Reparacion".equals(categoria)) {
            for (TipoReparacion r : TipoReparacion.values()) {
                cbxDetalleServicio.addItem(r);
            }
            
        }
    }
    /**
     * Unir la categoria y el detalle seleccionado
     * @return Texto combinado con el tipo de orden y su especificacion
     */
    private String ObtenerTipoOrdenFormateado(){
        String categoria = String.valueOf(cbxTipoServicio.getSelectedItem());
        Object detalle = cbxDetalleServicio.getSelectedItem();
        if (categoria != null && detalle != null) {
            return categoria + " - " + detalle.toString();
        }
        return categoria;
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

    
    public final void cargarClientes() {
        cbxNombreCliente.removeAllItems();
        List<ClienteDTO> listaClientes = clienteFachada.consultarTodos();
        if (listaClientes != null) {
            for (ClienteDTO clt : listaClientes) {
                cbxNombreCliente.addItem(clt);
            }
        }
    }
    
    
    public final void cargarVehiculos() {
        cbxVehiculo.removeAllItems();
        List<VehiculoDTO> listaVehiculos = vehiculoFachada.consultarTodos();
        if (listaVehiculos != null) {
            for (VehiculoDTO vto : listaVehiculos) {
                cbxVehiculo.addItem(vto);
            }
        }
    }
    
    public void eliminarCampos() {
        txtTelefono.setText("");
        cbxNombreCliente.setModel(new DefaultComboBoxModel<>(listarClientes.toArray(new ClienteDTO[0])));
        cbxNombreCliente.setSelectedIndex(-1);
        cbxTipoServicio.setSelectedIndex(0);
        cargarDetallesTipoOrden();
        cbxVehiculo.setSelectedIndex(-1);
        ordenSeleccionada = null;
        cbxProducto.setSelectedIndex(-1);
        txtCantidad.setText("1");
    }
    
    public final void carrosCliente() {
        cbxVehiculo.removeAllItems();
        Object seleccionado = cbxNombreCliente.getSelectedItem();
        if (seleccionado instanceof ClienteDTO cliente) {
            try {
                List<VehiculoDTO> listaVehiculos = vehiculoFachada.obtenerVehiculoCliente(cliente.id());
                if (listaVehiculos != null) {
                    for (VehiculoDTO v : listaVehiculos) {
                        cbxVehiculo.addItem(v);
                    }
                }
                cbxVehiculo.setSelectedIndex(-1);
            }catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al cargar los vehiculo ", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    /**
     * Consulta todas las ordenes registradas y llena la tabla principal
     */
    private void cargarTablaOrdenes(){
        modeloTabla.setRowCount(0);
        listaTodasLasOrdenes = ordenServicio.consultarTodos();
        if (listaTodasLasOrdenes == null) {
            return;
        }
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm" );
        for (OrdenServicioDTO os : listaTodasLasOrdenes ) {
            String cliente = "Sin cliente";
            if (os.cliente() != null) {
                cliente = os.cliente().nombre();
                
            }
            
            String vehiculo = "Sin vehiculo";
            if (os.vehiculo() != null) {
                vehiculo = os.vehiculo().marca() + " (" + os.vehiculo().placa() + ")";
            }
            
            String fecha = "";
            if (os.fechaHora() != null) {
                fecha = os.fechaHora().format(fmt);
            }
            modeloTabla.addRow(new Object[]{
                os.idOrden(), os.tipoOrden(), cliente, vehiculo, os.estado(), fecha
            });
            
        }
    }
    /**
     * Rellena los campos del formulario con los datos de la orden elegida en la tabla
     * y activa los botones edicion y eliminacion si la orden sigue activa
     * @param orden Orden de servicio seleccionada en la tabla
     * @param botonEditar Boton de editar que se habilita o deshabilita segun el estado
     * @param botonEliminar Boton de eliminar que se habilita o deshabilita segun el estado
     */
    private void cargarOrdenEnFormulario(OrdenServicioDTO orden, JButton botonEditar, JButton botonEliminar){
        if (orden == null) {
            return;
        }
        this.ordenSeleccionada = orden;
        if (orden.cliente() != null) {
            cbxNombreCliente.setModel(new DefaultComboBoxModel<>(listarClientes.toArray(new ClienteDTO[0])));
            for (int i = 0; i < cbxNombreCliente.getItemCount(); i++) {   
                if (Objects.equals(cbxNombreCliente.getItemAt(i).id(), orden.cliente().id())) {
                    cbxNombreCliente.setSelectedIndex(i);
                    break;
                    
                }
                
            }
        }
        if (orden.telefono() != null) {
            txtTelefono.setText(orden.telefono());
        } else {
            txtTelefono.setText("");
        }
        if (orden.vehiculo() != null) {
            for (int i = 0; i < cbxVehiculo.getItemCount(); i++) {
                if (Objects.equals(cbxVehiculo.getItemAt(i).idVehiculo(), orden.vehiculo().idVehiculo() )) {
                    cbxVehiculo.setSelectedIndex(i);
                    break;
                }
                
            }
        }
        cbxProducto.setSelectedIndex(-1);
        txtCantidad.setText("1");
        if (orden.detalles() != null && !orden.detalles().isEmpty()) {
            DetalleOrdenDTO det = orden.detalles().get(0);
            if (det.producto() != null) {
                for(int i = 0; i < cbxProducto.getItemCount(); i++){
                    if (Objects.equals(cbxProducto.getItemAt(i).id(), det.producto().id() )) {
                        cbxProducto.setSelectedIndex(i);
                        break;
                        
                    }
                }
            }
            txtCantidad.setText(String.valueOf(det.cantidad()));
            
        }
        if (orden.tipoOrden() != null && orden.tipoOrden().contains(" - ")) {
            String[] partes = orden.tipoOrden().split(" - ", 2);
            cbxTipoServicio.setSelectedItem(partes[0]);
            cargarDetallesTipoOrden();
            for (int i = 0; i < cbxDetalleServicio.getItemCount(); i++) {
                if (cbxDetalleServicio.getItemAt(i).toString().equals(partes[1])) {
                    cbxDetalleServicio.setSelectedIndex(i);
                    break;
                    
                }
                
            }
            
        }
        boolean editable = (orden.estado() != Estado.COMPLETADA && orden.estado() != Estado.CANCELADA);
        botonEditar.setEnabled(editable);
        botonEliminar.setEnabled(editable);
    }
    
}


