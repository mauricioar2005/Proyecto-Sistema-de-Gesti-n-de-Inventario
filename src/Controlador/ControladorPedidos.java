package Controlador;

import Modelo.Pedido;
import Modelo.PedidoDB;
import Modelo.Productos;
import Vista.JifPedidos;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ControladorPedidos implements ActionListener {
    
    private Pedido pedido;
    private JifPedidos vista;
    private final PedidoDB db = new PedidoDB();

    public ControladorPedidos(Pedido pedido, JifPedidos vista) {
        this.pedido = pedido;
        this.vista = vista;
        

        // Listeners
        vista.BtnNuevo.addActionListener(this);
        vista.BtnGuardar.addActionListener(this);
        vista.BtnCancelar.addActionListener(this);
        vista.BtnBorrar.addActionListener(this);
        vista.BtnCerrar.addActionListener(this);
        vista.BtnLimpiar.addActionListener(this);
        vista.BtnBuscar.addActionListener(this);

        /*
        deshabilitar();
        limpiar();
        recargarTabla();
        */
        
        vista.TblPedidos.setModel(db.mostrarTabla());
        
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public JifPedidos getVista() {
        return vista;
    }

    public void setVista(JifPedidos vista) {
        this.vista = vista;
    }
    
    
    private void habilitar() {
        
        vista.TxtNombrecliente.setEditable(true);
        vista.TxtTelefono.setEditable(true);
        vista.JdcPedido.setEnabled(true);
        vista.JdcPedido.setEnabled(true);
        vista.TxtNombre.setEditable(true);
        vista.TxtCantidad.setEditable(true);
        vista.BtnGuardar.setEnabled(true);
        // BtnBorrar se habilita al seleccionar o buscar un pedido
    }

    private void deshabilitar() {
        vista.TxtNombrecliente.setEditable(!true);
        vista.TxtTelefono.setEditable(!true);
        vista.JdcPedido.setEnabled(!true);
        vista.TxtNombre.setEditable(!true);
        vista.TxtCantidad.setEditable(!true);
        vista.BtnGuardar.setEnabled(!true);
        vista.BtnBorrar.setEnabled(!true);
    }

    private void limpiar() {
        // (TxtBuscar queda como esté)
        vista.TxtFolio.setText("");
        vista.TxtNombrecliente.setText("");
        vista.TxtTelefono.setText("");
        vista.JdcPedido.setDate(null);
        vista.TxtNombre.setText("");
        vista.TxtCantidad.setText("");
        vista.TblPedidos.clearSelection();
    }

    // ===== Utilidades =====
    private boolean validar() {
        try{
            if(vista.TxtFolio.getText().trim().isEmpty()
            || vista.TxtNombrecliente.getText().trim().isEmpty()
            || vista.TxtTelefono.getText().trim().isEmpty()
            || vista.TxtNombre.getText().trim().isEmpty()
            || vista.TxtCantidad.getText().trim().isEmpty()
            || vista.JdcPedido.getDate() == null)
                return false;
            Integer.parseInt(vista.TxtCantidad.getText().trim());
            return true;
        } catch(NumberFormatException ex){
            return false;
        }
        
    }

    
    
    private void ponerModeloEnFormulario(Pedido p) {
        vista.TxtFolio.setText(String.valueOf(p.getFolioPedido()));
        //vista.TxtFolio.setText(p.getFolioPedido() == null ? "" : String.valueOf(p.getFolioPedido()));
        vista.TxtNombrecliente.setText(p.getNombreCliente());
        vista.TxtTelefono.setText(p.getTelefono());
        vista.TxtNombre.setText(p.getNombreProducto());
        vista.TxtCantidad.setText(String.valueOf(p.getCantidad()));
        vista.JdcPedido.setDateFormatString(String.valueOf(p.getFecha()));
        this.pedido = p;
    }

    private void recargarTabla() {
        vista.TblPedidos.setModel(db.mostrarTabla());
        if(db.actualizar(pedido) > 0){
            JOptionPane.showMessageDialog(vista, "Se actualizaron los Productos con folio " + pedido.getFolioPedido());
            recargarTabla();
        }
        
    }

    

    
    private void buscarPorFolio() {
        String folioTxt = vista.TxtFolio.getText().trim(); 
        if (folioTxt.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                    "Ingresa el folio del pedido en el cuadro de búsqueda.",
                    "Pedidos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Pedido p = new Pedido();
        p.setFolioPedido(vista.TxtFolio.getText().trim());
        p = (Pedido) db.consultar(p);
        if (p.getFolioPedido() == null) {
            JOptionPane.showMessageDialog(vista, "No se encontró ese Folio.");
        } else {
            ponerModeloEnFormulario(p);
            habilitar();
            vista.TxtNombre.requestFocus();
        }
    }
    
    private boolean cerrarVista() {
        boolean exito = true;
        int opcion = JOptionPane.showConfirmDialog(vista, "¿ deseas cerrar la vista ?",
                "Pedido", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (opcion == JOptionPane.YES_NO_OPTION) {
            return exito;
        }
        return !exito;
    }
    
    
    
    
    
    
    
    private void guardar() {
        
        
        pedido.setFolioPedido(vista.TxtFolio.getText());
        pedido.setNombreCliente(vista.TxtNombrecliente.getText());
        pedido.setTelefono(vista.TxtTelefono.getText());
        pedido.setFecha(this.fechaMysql());
        pedido.setNombreProducto(vista.TxtNombre.getText());
        pedido.setCantidad(Integer.parseInt(vista.TxtCantidad.getText()));
        

    }
    
    private void mostrarDatos() {

        vista.TxtFolio.setText((pedido.getFolioPedido()));
        vista.TxtNombrecliente.setText(pedido.getNombreCliente());
        vista.TxtTelefono.setText(pedido.getTelefono());
        
        vista.TxtNombre.setText(pedido.getNombreProducto());
        vista.TxtCantidad.setText(String.valueOf(pedido.getCantidad()));

        // convertir fecha
        try {
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            Date fecha = formato.parse(pedido.getFecha());
            vista.JdcPedido.setDate(fecha); 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "surgio un error al convertir fecha",
                    "Pedido", JOptionPane.ERROR_MESSAGE);
        }

        // mostrar tabla
        vista.TblPedidos.setModel(db.mostrarTabla());

    }
    
    
    
    
    

    private void desactivar() {
        String idTxt = vista.TxtFolio.getText().trim();
        if (idTxt.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                    "Selecciona o busca un pedido primero.",
                    "Pedidos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id;
        try { id = String.valueOf(idTxt); }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID inválido.",
                    "Pedidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Pedido p = new Pedido();
        p.setFolioPedido(id);
        int r = db.desActivar(p);
        if (r == -1) {
            JOptionPane.showMessageDialog(vista, "No se pudo desactivar.",
                    "Pedidos", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(vista, "Pedido desactivado.",
                    "Pedidos", JOptionPane.INFORMATION_MESSAGE);
            recargarTabla();
            limpiar();
            deshabilitar();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()== vista.BtnLimpiar){
            limpiar();
        }
        
        if(e.getSource()==vista.BtnCancelar){
            this.limpiar();
            this.deshabilitar();
        }
        
        
        if(e.getSource()==vista.BtnCerrar){
            
            if(this.cerrarVista())vista.dispose();
        }
        
        if(e.getSource()==vista.BtnNuevo){
            this.habilitar();
            vista.TxtFolio.requestFocus();
        }

        if (e.getSource() == vista.BtnGuardar) {

            Pedido ped = null;

            if (this.validar()) {
                this.guardar();
                ped = (Pedido) db.consultar(pedido);

                if (ped == null) {

                    if (db.registrar(pedido) > 0) {
                        JOptionPane.showMessageDialog(vista, "Se registro el folio "
                                + pedido.getFolioPedido() + "Con existo", "Pedido",
                                JOptionPane.INFORMATION_MESSAGE);
                        
                        vista.TblPedidos.setModel(db.mostrarTabla());
                    } else {
                        JOptionPane.showMessageDialog(vista, "No fue posible guardar el pedido",
                                "Pedido", JOptionPane.ERROR_MESSAGE);
                    }

                } else {
                    if (JOptionPane.showConfirmDialog(vista, "El folio ya existe "
                            + vista.TxtFolio.getText() + "Deseas actualizar ?", "Pedido",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION) {

                        this.guardar();
                        if (db.actualizar(pedido) > 0) {

                            JOptionPane.showMessageDialog(vista, "Se actualizo el pedido con folio "
                                    + pedido.getFolioPedido() + pedido.getNombreProducto()
                                    + "Con existo", "Pedido", JOptionPane.INFORMATION_MESSAGE);
                            vista.TblPedidos.setModel(db.mostrarTabla());
                        } else {
                            JOptionPane.showMessageDialog(vista, "No fue posible actualizar el pedido",
                                    "Pedido", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
                this.mostrarDatos();
                this.limpiar();
                this.deshabilitar();
            } else {
                JOptionPane.showMessageDialog(vista, "Falto capturar informacion");
            }

        } // aqui termina guardar

        if (e.getSource() == vista.BtnBuscar) {
            //validar
            if (vista.TxtFolio.getText().equals("")) {
                JOptionPane.showMessageDialog(vista, "Faltó capturar el folio",
                        "Pedido", JOptionPane.ERROR_MESSAGE);
                vista.TxtFolio.requestFocus();
            } else {

                pedido = new Pedido();
                pedido.setFolioPedido(vista.TxtFolio.getText());
                pedido = (Pedido) db.consultar(pedido);
                if (pedido != null) {
                    this.mostrarDatos();
                    vista.BtnGuardar.setEnabled(true);
                    vista.BtnBorrar.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(vista, "No se encontraron los pedidos con el folio:",
                            "Pedido", JOptionPane.INFORMATION_MESSAGE);
                }

            }

        }

        if (e.getSource() == vista.BtnBorrar) {

            if (JOptionPane.showConfirmDialog(vista, "¿Desea deshabilitar el folio? "
                    + pedido.getFolioPedido(), "Pedido", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)
                    == JOptionPane.YES_OPTION) {
                db.desActivar(pedido);
                vista.TblPedidos.setModel(db.mostrarTabla());
                this.limpiar();
            }
        }
        
    }
        /*
        Object src = e.getSource();

        if (src == vista.BtnNuevo) {
            this.pedido = new Pedido();
            limpiar();
            habilitar();
            vista.JdcPedido.setDate(new Date()); // sugerimos hoy
            vista.TxtNombrecliente.requestFocus();

        } else if (src == vista.BtnGuardar) {
            guardar();

        } else if (src == vista.BtnCancelar) {
            deshabilitar();

        } else if (src == vista.BtnBorrar) {
            desactivar();

        } else if (src == vista.BtnLimpiar) {
            limpiar();

        } else if (src == vista.BtnCerrar) {
            vista.dispose();

        } else if (src == vista.BtnBuscar) {
            buscarPorId();
        }
    }
    */
    private String fechaMysql() {
        String fec = null;
        Date fechaSeleccionada = vista.JdcPedido.getDate();

        if (fechaSeleccionada != null) {
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            
            fec = formato.format(fechaSeleccionada);
        } else {
            JOptionPane.showMessageDialog(vista, "Se requiere seleccionar una fecha",
                    "Pedido", JOptionPane.INFORMATION_MESSAGE);
        }
        return fec;
    }
    
    
    
}
