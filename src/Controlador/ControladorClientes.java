/*
 * Controlador de Clientes
 */
package Controlador;

import Modelo.Clientes;
import Modelo.ClientesDB;
import Vista.JifClientes;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ControladorClientes implements ActionListener {

    private Clientes clientes;
    private final JifClientes vista;
    private final ClientesDB db = new ClientesDB();

    public ControladorClientes(Clientes clientes, JifClientes vista) {
        this.clientes = clientes;
        this.vista = vista;

        
        vista.btnNuevo.addActionListener(this);
        vista.btnGuardar.addActionListener(this);
        vista.btnCancelar.addActionListener(this);
        vista.btnBorrar.addActionListener(this);
        vista.btnCerrar.addActionListener(this);
        vista.btnLimpiar.addActionListener(this);
        vista.btnBuscar.addActionListener(this);

        
        deshabilitar();
        limpiar();

        
        try {
            DefaultTableModel model = db.mostrarTabla();
            if (model == null) {
                model = new DefaultTableModel(
                    new Object[][]{},
                    new String[]{"IdCliente","NumCliente","Nombre","Teléfono","Fecha","Domicilio","Ciudad","Estado"}
                );
            }
            vista.tblRegistros.setModel(model);
        } catch (Exception ex) {
            vista.tblRegistros.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"IdCliente","NumCliente","Nombre","Teléfono","Fecha","Domicilio","Ciudad","Estado"}
            ));
            JOptionPane.showMessageDialog(
                vista,
                "No se pudo cargar la lista de clientes." + ex.getMessage(),
                "Clientes",
                JOptionPane.WARNING_MESSAGE
            );
        }
        vista.tblRegistros.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        
        vista.tblRegistros.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int i = vista.tblRegistros.getSelectedRow();
            if (i < 0) return;

            DefaultTableModel m = (DefaultTableModel) vista.tblRegistros.getModel();
            Clientes c = new Clientes();

            
            c.setNumCliente(String.valueOf(m.getValueAt(i, 1)));
            c.setNombre(String.valueOf(m.getValueAt(i, 2)));
            c.setTelefono(String.valueOf(m.getValueAt(i, 3)));
            c.setFechaRegistro(String.valueOf(m.getValueAt(i, 4)));
            c.setDomicilio(String.valueOf(m.getValueAt(i, 5)));
            c.setCiudad(String.valueOf(m.getValueAt(i, 6)));
            c.setEstado(String.valueOf(m.getValueAt(i, 7)));

            ponerModeloEnFormulario(c);
            habilitar();
            vista.btnGuardar.setEnabled(true);
            vista.btnBorrar.setEnabled(true);
        });
    }

    

    private void habilitar() {
        vista.txtNumCliente.setEnabled(true);
        vista.txtNomCliente.setEnabled(true);
        vista.txtTelCliente.setEnabled(true);
        vista.JdcRegistro.setEnabled(true);
        vista.txtDomicilio.setEnabled(true);
        vista.txtCiudad.setEnabled(true);
        vista.txtEstado.setEnabled(true);
        vista.btnGuardar.setEnabled(true);
    }

    private void deshabilitar() {
        vista.txtNumCliente.setEnabled(!true);
        vista.txtNomCliente.setEnabled(!true);
        vista.txtTelCliente.setEnabled(!true);
        vista.JdcRegistro.setEnabled(!true);
        vista.txtDomicilio.setEnabled(!true);
        vista.txtCiudad.setEnabled(!true);
        vista.txtEstado.setEnabled(!true);
        vista.btnGuardar.setEnabled(!true);
        vista.btnBorrar.setEnabled(!true);
    }

    private void limpiar() {
        vista.txtNumCliente.setText("");
        vista.txtNomCliente.setText("");
        vista.txtTelCliente.setText("");
        vista.JdcRegistro.setDate(null);
        vista.txtDomicilio.setText("");
        vista.txtCiudad.setText("");
        vista.txtEstado.setText("");
        vista.tblRegistros.clearSelection();
    }

 

    private boolean validar() {
        if (vista.txtNumCliente.getText().trim().isEmpty()) return false;
        if (vista.txtNomCliente.getText().trim().isEmpty()) return false;
        if (vista.txtTelCliente.getText().trim().isEmpty()) return false;
        if (vista.txtDomicilio.getText().trim().isEmpty()) return false;
        if (vista.txtCiudad.getText().trim().isEmpty()) return false;
        if (vista.txtEstado.getText().trim().isEmpty()) return false;
        return vista.JdcRegistro.getDate() != null;
    }

    private void ponerModeloEnFormulario(Clientes c) {
        vista.txtNumCliente.setText(nvl(c.getNumCliente()));
        vista.txtNomCliente.setText(nvl(c.getNombre()));
        vista.txtTelCliente.setText(nvl(c.getTelefono()));
        vista.txtDomicilio.setText(nvl(c.getDomicilio()));
        vista.txtCiudad.setText(nvl(c.getCiudad()));
        vista.txtEstado.setText(nvl(c.getEstado()));

        
        try {
            if (c.getFechaRegistro() != null && !c.getFechaRegistro().isBlank()) {
                Date d = new SimpleDateFormat("yyyy-MM-dd").parse(c.getFechaRegistro());
                vista.JdcRegistro.setDate(d);
            } else {
                vista.JdcRegistro.setDate(null);
            }
        } catch (Exception ex) {
            vista.JdcRegistro.setDate(null);
        }
    }

    
    private void tomarFormularioEnModelo() {
        if (this.clientes == null) this.clientes = new Clientes();
        clientes.setNumCliente(vista.txtNumCliente.getText().trim());
        clientes.setNombre(vista.txtNomCliente.getText().trim());
        clientes.setTelefono(vista.txtTelCliente.getText().trim());
        clientes.setDomicilio(vista.txtDomicilio.getText().trim());
        clientes.setCiudad(vista.txtCiudad.getText().trim());
        clientes.setEstado(vista.txtEstado.getText().trim());

        Date fecha = vista.JdcRegistro.getDate();
        if (fecha != null) {
            clientes.setFechaRegistro(new SimpleDateFormat("yyyy-MM-dd").format(fecha));
        } else {
            clientes.setFechaRegistro(null);
        }
    }

    private void recargarTabla() {
        vista.tblRegistros.setModel(db.mostrarTabla());
    }

    private static String nvl(String s) { return s == null ? "" : s; }

    

    private boolean cerrarVista() {
        int opcion = JOptionPane.showConfirmDialog(
                vista, "¿Deseas cerrar la vista?", "Clientes",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE
        );
        return opcion == JOptionPane.YES_OPTION;
    }

    private void buscarPorNumCliente() {
        String num = vista.txtNumCliente.getText().trim();
        if (num.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el número de cliente.");
            return;
        }
        Clientes c = new Clientes();
        c.setNumCliente(num);
        c = (Clientes) db.consultar(c);
        if (c == null || c.getNumCliente() == null) {
            JOptionPane.showMessageDialog(vista, "No se encontró ese cliente.");
        } else {
            ponerModeloEnFormulario(c);
            habilitar();
            vista.btnGuardar.setEnabled(true);
            vista.btnBorrar.setEnabled(true);
            vista.txtNomCliente.requestFocus();
        }
    }

    private void guardar() {
        if (!validar()) {
            JOptionPane.showMessageDialog(vista, "Faltó capturar información.");
            return;
        }

        tomarFormularioEnModelo();

        
        Clientes existente = (Clientes) db.consultar(clientes);

        if (existente == null) {
            
            if (db.registrar(clientes) > 0) {
                JOptionPane.showMessageDialog(vista,
                        "Se registró el cliente " + clientes.getNumCliente() + " con éxito.",
                        "Clientes", JOptionPane.INFORMATION_MESSAGE);
                recargarTabla();
                limpiar();
                deshabilitar();
            } else {
                JOptionPane.showMessageDialog(vista,
                        "No fue posible guardar el cliente.",
                        "Clientes", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            
            int r = JOptionPane.showConfirmDialog(vista,
                    "El cliente " + clientes.getNumCliente() + " Ya existe. ¿Deseas actualizar?",
                    "Clientes", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (r == JOptionPane.YES_OPTION) {
                if (db.actualizar(clientes) > 0) {
                    JOptionPane.showMessageDialog(vista,
                            "Se actualizaron los datos del cliente. " + clientes.getNumCliente() + ".",
                            "Clientes", JOptionPane.INFORMATION_MESSAGE);
                    recargarTabla();
                    limpiar();
                    deshabilitar();
                } else {
                    JOptionPane.showMessageDialog(vista,
                            "No fue posible actualizar el cliente.",
                            "Clientes", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void desActivar() {
        String num = vista.txtNumCliente.getText().trim();
        if (num.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el número de cliente.");
            return;
        }
        Clientes c = new Clientes();
        c.setNumCliente(num);
        int r = db.desActivar(c);
        if (r == -1) {
            JOptionPane.showMessageDialog(vista, "No se pudo desactivar.");
        } else {
            JOptionPane.showMessageDialog(vista, "Cliente desactivado.");
            recargarTabla();
            limpiar();
            deshabilitar();
        }
    }

    

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnLimpiar) {
            limpiar();
        }

        if (e.getSource() == vista.btnCancelar) {
            limpiar();
            deshabilitar();
        }

        if (e.getSource() == vista.btnCerrar) {
            if (cerrarVista()) vista.dispose();
        }

        if (e.getSource() == vista.btnNuevo) {
            this.clientes = new Clientes();
            limpiar();
            habilitar();
            vista.JdcRegistro.setDate(new Date());
            vista.txtNumCliente.requestFocus();
        }

        if (e.getSource() == vista.btnGuardar) {
            guardar();
        }

        if (e.getSource() == vista.btnBuscar) {
            buscarPorNumCliente();
        }

        if (e.getSource() == vista.btnBorrar) {
            int r = JOptionPane.showConfirmDialog(vista,
                    "¿Deseas deshabilitar al cliente? " + nvl(clientes != null ? clientes.getNumCliente() : "") + "?",
                    "Clientes", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (r == JOptionPane.YES_OPTION) {
                desActivar();
            }
        }
    }
}
