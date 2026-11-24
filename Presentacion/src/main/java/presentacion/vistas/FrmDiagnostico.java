package presentacion.vistas;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenDiagnosticoDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Condicion;
import infraestructura.enumeradores.Estado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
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
import orden.FachadaDiagnostico;
import orden.FachadaOrden;
import orden.IFachadaDiagnostico;
import orden.IFachadaOrden;

/**
 *
 * @author Yulieth Mireles
 */
public class FrmDiagnostico extends JFrame{
    private final JComboBox<ClienteDTO> cbxCliente = new JComboBox<>();
    private final JComboBox<VehiculoDTO> cbxVehiculo = new JComboBox<>();
    private final JComboBox<OrdenServicioDTO> cbxOrdenServicio = new JComboBox<>();
    private final JComboBox<Condicion> cbxEstadoElectrico = new JComboBox<>(Condicion.values());
    private final JComboBox<Condicion> cbxEstadoFrenos = new JComboBox<>(Condicion.values());
    private final JComboBox<Condicion> cbxEstadoMotor = new JComboBox<>(Condicion.values());
    private final JComboBox<Condicion> cbxEstadoSuspension = new JComboBox<>(Condicion.values());
    
    private final IFachadaCliente clienteFachada;
    private final IFachadaOrden ordenFachada;
    private final IFachadaDiagnostico ordenDiagnosticoFachada;
    private UsuarioDTO usuarioActual;
    
    public FrmDiagnostico(UsuarioDTO usuarioActual, OrdenServicioDTO ordenSeleccionada) {
        this.clienteFachada = new FachadaCliente();
        this.ordenFachada = new FachadaOrden();
        this.ordenDiagnosticoFachada = new FachadaDiagnostico();
        this.usuarioActual = usuarioActual;
        
        setTitle("Diagnostico Vehiculo");
        setSize(500, 750);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        setLayout(new BorderLayout());
        
        // Crear panel superior
        JPanel panelE = new JPanel(new BorderLayout());
        panelE.setBackground(Color.BLACK);
        panelE.setPreferredSize(new Dimension(0, 90));
        
        JLabel labelBievenida = new JLabel("Datos de Orden de Diagnostico", SwingConstants.CENTER);
        labelBievenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        labelBievenida.setForeground(Color.WHITE);
        labelBievenida.setBorder(new EmptyBorder(0,40,0,0));
        panelE.add(labelBievenida, BorderLayout.CENTER);

        // Crear panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        if(ordenSeleccionada!=null) {
            if (ordenSeleccionada.cliente()!=null) {
                cbxCliente.addItem(ordenSeleccionada.cliente());
                cbxCliente.setSelectedItem(ordenSeleccionada.cliente());
            }
            if (ordenSeleccionada.vehiculo()!=null) {
                cbxVehiculo.addItem(ordenSeleccionada.vehiculo());
                cbxVehiculo.setSelectedItem(ordenSeleccionada.vehiculo());
            }
            cbxOrdenServicio.addItem(ordenSeleccionada);
            cbxOrdenServicio.setSelectedItem(ordenSeleccionada);
        }
        
        cbxCliente.setEnabled(false);
        cbxVehiculo.setEnabled(false);
        cbxOrdenServicio.setEnabled(false);
        
        JPanel panelCliente = crearPanel("Cliente:", cbxCliente);
        JPanel panelVehiculo = crearPanel("Vehiculo:", cbxVehiculo);
        JPanel panelServicio = crearPanel("Servicio:", cbxOrdenServicio);
        JPanel panelEstado = new JPanel(new GridLayout(1, 2, 30, 0));
        panelEstado.setOpaque(false);
        panelEstado.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelEstado.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelEstado.add(crearPanel("Estado Electrico:", cbxEstadoElectrico));
        panelEstado.add(crearPanel("Estado Frenos:", cbxEstadoFrenos));
        JPanel panelEstado2 = new JPanel(new GridLayout(1, 2, 30, 0));
        panelEstado2.setOpaque(false);
        panelEstado2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        panelEstado2.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelEstado2.add(crearPanel("Estado Suspesión:", cbxEstadoSuspension));
        panelEstado2.add(crearPanel("Estado Motor:", cbxEstadoMotor));
        
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelBotones.setOpaque(false);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton botonDiagnostico = crearBoton("Realizar Diagnostico");
        botonDiagnostico.setPreferredSize(new Dimension(180,48));
        JButton botonRegresar = crearBoton("<-");
        botonRegresar.setPreferredSize(new Dimension(180,48));
        panelBotones.add(botonDiagnostico);
        panelBotones.add(botonRegresar);
        
        panelCentral.add(panelCliente);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelVehiculo);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelServicio);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelEstado);
        panelCentral.add(Box.createVerticalStrut(25));
        panelCentral.add(panelEstado2);
        panelCentral.add(Box.createVerticalStrut(30));
        panelCentral.add(panelBotones);
        panelCentral.add(Box.createVerticalGlue());
        
        add(panelE, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        
        botonDiagnostico.addActionListener(e->{
            guardarDiagnostico();
        });
        
        botonRegresar.addActionListener(e->{
            new FrmDiagnosticoVehiculo(usuarioActual).setVisible(true);dispose();
        });
        
    }
    
    private void cargarClientes(){
        cbxCliente.removeAllItems();
        List<ClienteDTO> lista = clienteFachada.consultarTodos();
        if (lista != null) {
            for (ClienteDTO c : lista) {
                cbxCliente.addItem(c);
            }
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
    private void guardarDiagnostico(){
        Condicion estadoFrenos = (Condicion) cbxEstadoFrenos.getSelectedItem();
        Condicion estadoMotor = (Condicion) cbxEstadoMotor.getSelectedItem();
        Condicion estadoSuspension = (Condicion) cbxEstadoSuspension.getSelectedItem();
        Condicion estadoElectrico = (Condicion) cbxEstadoElectrico.getSelectedItem();
        OrdenServicioDTO ordenSeleccionada = cbxOrdenServicio.getItemAt(cbxOrdenServicio.getSelectedIndex());
        try {
            OrdenDiagnosticoDTO ordenDiagnostico = new OrdenDiagnosticoDTO(null, LocalDateTime.now(), estadoMotor, estadoFrenos, estadoSuspension, estadoElectrico, ordenSeleccionada);
            ordenDiagnosticoFachada.registrarOrdenDiagnostico(ordenDiagnostico);
            JOptionPane.showMessageDialog(this, "Diagnostico de la orden registrada correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar el diagnostico de la orden ", JOptionPane.ERROR_MESSAGE);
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


