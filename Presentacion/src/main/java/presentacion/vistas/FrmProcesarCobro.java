package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import fachada.FachadaCobroStripe;
import fachada.ICobroStripe;
import infraestructura.dtos.*;
import infraestructura.enumeradores.Estado;
import infraestructura.enumeradores.Pago;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDateTime;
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
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import orden.FachadaOrden;
import orden.IFachadaOrden;
import venta.FachadaVenta;
import venta.IFachadaVenta;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FrmProcesarCobro extends JFrame{
    
    private final JComboBox<ClienteDTO> cmbCliente = new JComboBox<>();
    private final JComboBox<VehiculoDTO> cmbVehiculo = new JComboBox<>();
    private final JComboBox<OrdenServicioDTO> cmbServicio = new JComboBox<>();
    private final JComboBox<Pago> cmbMetodoPago = new JComboBox<>(Pago.values());
    private final JTextField txtTotal = new JTextField();
    
    private final IFachadaCliente clienteFachada;
    private final IFachadaOrden ordenFachada;
    private final ICobroStripe pasarelaPago;
    private final IFachadaVenta ventaFachada;
    private UsuarioDTO usuarioActual;
    public FrmProcesarCobro() {
        this.clienteFachada = new FachadaCliente();
        this.ordenFachada = new FachadaOrden();
        this.pasarelaPago = new FachadaCobroStripe();
        this.ventaFachada = new FachadaVenta();
        
        setTitle("PROCESAR COBRO");
        setSize(500, 750);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("Datos de Orden de Servicio", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        labelBievenida.setForeground(Color.WHITE);
        labelBievenida.setBorder(new EmptyBorder(0,40,0,0));
        panelE.add(labelBievenida, BorderLayout.CENTER);

        // Crear panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        
        cmbCliente.addActionListener(e -> {
            ClienteDTO clienteSel = cmbCliente.getItemAt(cmbCliente.getSelectedIndex());
            if (clienteSel != null) {
                cargarVehiculosPorCliente(clienteSel.id());
            }
        });
        
        cmbVehiculo.addActionListener(e ->{
            VehiculoDTO vehiculoSel = cmbVehiculo.getItemAt(cmbVehiculo.getSelectedIndex());
            if (vehiculoSel != null) {
                cargarOrdenesPorVehiculo(vehiculoSel.idVehiculo());
            }
        });
        
        cargarClientes();

        JPanel panelCliente = crearPanel("Cliente:", cmbCliente);
        JPanel panelVehiculo = crearPanel("Vehiculo:", cmbVehiculo);
        JPanel panelServicio = crearPanel("Servicio:", cmbServicio);
        JPanel panelMetodoPago = crearPanel("Metodo de Pago:", cmbMetodoPago);
        JPanel panelTotal = crearPanel("Total:", txtTotal);
        
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelBotones.setOpaque(false);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton botonCobro = crearBoton("Realizar Cobro");
        botonCobro.setPreferredSize(new Dimension(180,48));
        panelBotones.add(botonCobro);
        
        panelCentral.add(panelCliente);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelVehiculo);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelServicio);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelMetodoPago);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelTotal);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonCobro.addActionListener(e->{
            ejecutarPago();
        });
        
        
        
    }
    /**
     * Constructor que recibe el usuario activo y la orden seleccionada
     * desde la tabla gestion de cobro para llenar automaticamente el servicio y el total
     * @param usuarioActual Usuario que inicio sesion
     * @param ordenPreseleccionada Orden de servicio elegida para cobrar
     */
    public FrmProcesarCobro(UsuarioDTO usuarioActual, OrdenServicioDTO ordenPreseleccionada) {
        this();
        this.usuarioActual = usuarioActual;
        if (ordenPreseleccionada != null) {
            // Carga unicamente la orden seleccionada en el combo de servicio
            cmbServicio.removeAllItems();
            cmbServicio.addItem(ordenPreseleccionada);
            cmbServicio.setSelectedItem(ordenPreseleccionada);
            // Suma el precio por cantidad de cada refaccion para mostrar el total a pagar
            double total = 0.0;
            if (ordenPreseleccionada.detalles() != null) {
                for (DetalleOrdenDTO d : ordenPreseleccionada.detalles()) {
                    total += d.producto().precio() * d.cantidad();
                }
            }
            txtTotal.setText(String.format("%.2f", total));
            
        }
    }
    
    /**
     * Permite cargar los clientes 
     */
   private void cargarClientes(){
       cmbCliente.removeAllItems();
       List<ClienteDTO> lista = clienteFachada.consultarTodos();
       if (lista != null) {
           for (ClienteDTO c : lista) {
               cmbCliente.addItem(c);
           }
       }
       
   }
   
   /**
    * Permite cargar los vehiculos relacionados al cliente 
    * @param idCliente 
    */
   private void cargarVehiculosPorCliente(Long idCliente){
       cmbVehiculo.removeAllItems();
       try {
           List<VehiculoDTO> lista = ordenFachada.obtenerVehiculosCliente(idCliente);
           if (lista != null) {
               for (VehiculoDTO v : lista) {
                   cmbVehiculo.addItem(v);
               }
           }
       } catch (Exception ex) {
           JOptionPane.showMessageDialog(this, "Error al cargar vehiculos: " + ex.getMessage() );
       }
       
   }
   
   /**
    * Permite filtrar las ordenes en base a los vehiculos 
    * @param idVehiculo 
    */
   private void cargarOrdenesPorVehiculo(Long idVehiculo){
       cmbServicio.removeAllItems();
       try {
           List<OrdenServicioDTO> historial = ordenFachada.obtenerHistorial(idVehiculo);
           if (historial != null) {
               for (OrdenServicioDTO orden : historial) {
                   if (orden.estado() == Estado.EN_PROCESO) {
                       cmbServicio.addItem(orden);
                       
                   }
               }
           }
       } catch (Exception ex) {
           JOptionPane.showMessageDialog(this, "Error al cargar ordenes: " + ex.getMessage());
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
    /**
     * Valida los datos del formulario y procesa el cobro de la orden seleccionada
     * Si el pago es con tarjeta, lo envia a la pasarela de Stripe y confirma si es
     * credito o debito, si es efectivo lo registra de inmediato.
     */
    private void ejecutarPago(){
        try{
            Pago tipoPago = cmbMetodoPago.getItemAt(cmbMetodoPago.getSelectedIndex());
            OrdenServicioDTO ordenSeleccionada = cmbServicio.getItemAt(cmbServicio.getSelectedIndex());
            if (tipoPago == null) {
                return;
            }
            if (ordenSeleccionada == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una orden de servicio valida.",
                        "Atento",JOptionPane.WARNING_MESSAGE);
                return;
                
            }
            // Limpia el simbolo de pesps y se redondea el monto a 2 decimales
            String totalTexto = txtTotal.getText().replace("$", "").trim();
            float monto = Math.round(Float.parseFloat(totalTexto) * 100f) / 100f;
            if (tipoPago == Pago.TARJETA_CREDITO || tipoPago == Pago.TARJETA_DEBITO) {
                String token = (tipoPago == Pago.TARJETA_DEBITO) ? "pm_card_visa_debit":"pm_card_visa";
                
                PeticionCobroDTO peticion = new PeticionCobroDTO.Builder()
                        .setMonto(monto)
                        .setDescripcion("Orden: "+ordenSeleccionada.idOrden()+" - "+ordenSeleccionada.tipoOrden())
                        .setTokenMetodoPago(token)
                        .build();
                
                setCursor(new Cursor(Cursor.WAIT_CURSOR));
                RespuestaCobroDTO respuesta = pasarelaPago.procesarCobro(peticion);
                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                
                if (respuesta.exitoso()) {
                    // Confirma con el tipo de tarjeta que devolvio Stripe si es credito o debito
                    Pago pagoFinal = tipoPago;
                    if ("debit".equalsIgnoreCase(respuesta.tipoTarjeta())) {
                        pagoFinal = Pago.TARJETA_DEBITO;   
                    }else if("credit".equalsIgnoreCase(respuesta.tipoTarjeta())){
                        pagoFinal = Pago.TARJETA_CREDITO;
                        
                    }
                    // Marca la orden completada y guarda la venta en la base de datos
                    ordenFachada.actualizarEstadoOrden(ordenSeleccionada.idOrden(), Estado.COMPLETADA);
                    VentaDTO nuevaVenta = new VentaDTO.Builder()
                            .fecha(LocalDateTime.now())
                            .metodoPago(tipoPago)
                            .total(monto)
                            .ordenServicio(ordenSeleccionada)
                            .build();
                    ventaFachada.registrarVenta(nuevaVenta);
                    JOptionPane.showMessageDialog(this, "Cobro con tarjeta realizado con exito\nReferencia: " + respuesta.idTransaccion(),
                            "Pago Aprobado",
                            JOptionPane.INFORMATION_MESSAGE);
                    // Regresa a la ventana de gestion de cobro
                    if (usuarioActual != null) {
                        new FrmGestionCobro(usuarioActual).setVisible(true);
                    }
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "El cobro fue declinado:\n" + respuesta.mensaje(),
                            "Error de pago",
                            JOptionPane.ERROR_MESSAGE);
                }
            }else{
                // Registro directo para efectivo
                ordenFachada.actualizarEstadoOrden(ordenSeleccionada.idOrden(), Estado.COMPLETADA);
                VentaDTO nuevaVenta = new VentaDTO.Builder()
                        .fecha(LocalDateTime.now())
                        .metodoPago(tipoPago)
                        .total(monto)
                        .ordenServicio(ordenSeleccionada)
                        .build();
                ventaFachada.registrarVenta(nuevaVenta);
                JOptionPane.showMessageDialog(this, "Pago registrado con exito en " + 
                        tipoPago.name() + "!","Pago Aprobado", JOptionPane.INFORMATION_MESSAGE);
                if (usuarioActual != null) {
                    new FrmGestionCobro(usuarioActual).setVisible(true);
                }
                dispose();
                
            }
        
    
     }catch(NumberFormatException ex){
         JOptionPane.showMessageDialog(this, "El monto total a pagar no tiene un formato valido. "
                 + "Ingrese un numero.", "Error en el total",
                 JOptionPane.WARNING_MESSAGE);
     }catch(Exception ex){
            setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            JOptionPane.showMessageDialog(this, "Ocurrio un error al "
                    + "actualizar la orden: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
     }
        
    }
    
    private JPanel crearPanel(String textoLabel, JComponent componente) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel label = new JLabel(textoLabel);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(30,30,30));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        componente.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        componente.setPreferredSize(new Dimension(100, 40));
        componente.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        if (componente instanceof JTextField) {
            componente.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(5, 12, 5, 12)
            ));
            ((JTextField) componente).setEditable(true);
            
        }else{
            componente.setBackground(Color.WHITE);
        }
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(6));
        panel.add(componente);
        return panel;
    }

}

