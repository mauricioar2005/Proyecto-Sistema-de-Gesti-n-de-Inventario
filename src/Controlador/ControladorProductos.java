/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Productos;
import Modelo.ProductosDB;
import Vista.JifProductos;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mauri
 */
public class ControladorProductos implements ActionListener {

    private Productos productos;
    private JifProductos vista;
    private final ProductosDB db = new ProductosDB();

    public ControladorProductos(Productos productos, JifProductos vista) {
        this.productos = productos;
        this.vista = vista;

        vista.BtnNuevo.addActionListener(this);
        vista.BtnGuardar.addActionListener(this);
        vista.BtnCancelar.addActionListener(this);
        vista.BtnBorrar.addActionListener(this);
        vista.BtnCerrar.addActionListener(this);
        vista.BtnLimpiar.addActionListener(this);
        vista.BtnBuscar.addActionListener(this);
        
        vista.TblProductos.setModel(db.mostrarTabla());
    }

    public Productos getProductos() {
        return productos;
    }

    public void setProductos(Productos productos) {
        this.productos = productos;
    }

    public JifProductos getVista() {
        return vista;
    }

    public void setVista(JifProductos vista) {
        this.vista = vista;
    }

    private void habilitar() {
        vista.txtFolio.setEnabled(true);
        vista.txtNombre.setEnabled(true);
        vista.txtPrecio.setEnabled(true);
        vista.JdcCaducidad.setEnabled(true);
        vista.txtCantidad.setEnabled(true);
        vista.txtProveedor.setEnabled(true);
        vista.BtnGuardar.setEnabled(true);
    }

    private void deshabilitar() {
        vista.txtFolio.setEnabled(!true);
        vista.txtNombre.setEnabled(!true);
        vista.txtPrecio.setEnabled(!true);
        //vista.JdcCaducidad.setEnabled(!true);
        vista.txtCantidad.setEnabled(!true);
        vista.txtProveedor.setEnabled(!true);
        vista.BtnGuardar.setEnabled(!true);
    }

    private void limpiar() {
        vista.txtFolio.setText("");
        vista.txtNombre.setText("");
        vista.txtPrecio.setText("");
        vista.JdcCaducidad.setDate(new java.util.Date());
        vista.txtCantidad.setText("");
        vista.txtProveedor.setText("");
        
    }

    private boolean validar() {
        try{
            if(vista.txtFolio.getText().trim().isEmpty()
            || vista.txtNombre.getText().trim().isEmpty()
            || vista.txtPrecio.getText().trim().isEmpty()
            || vista.txtCantidad.getText().trim().isEmpty()
            || vista.txtProveedor.getText().trim().isEmpty()
            || vista.JdcCaducidad.getDate() == null)
                return false;
            Float.parseFloat(vista.txtPrecio.getText().trim());
            Integer.parseInt(vista.txtCantidad.getText().trim());
            return true;
        } catch(NumberFormatException ex){
            return false;
        }
        
    }

    
    private void ponerModeloEnFormulario(Productos p) {
        vista.txtFolio.setText(String.valueOf(p.getFolio()));
        vista.txtNombre.setText(p.getNombre());
        vista.txtPrecio.setText(String.valueOf(p.getPrecio()));
        vista.JdcCaducidad.setDateFormatString(String.valueOf(p.getFechaCaducidad()));
        vista.txtCantidad.setText(String.valueOf(p.getCantidad()));
        vista.txtProveedor.setText(p.getProveedor());
    }

    private void recargarTabla() {
        vista.TblProductos.setModel(db.mostrarTabla());
        if(db.actualizar(productos) > 0){
            JOptionPane.showMessageDialog(vista, "Se actualizaron los Productos con folio " + productos.getFolio());
            recargarTabla();
        }
        
    }

    private void buscarPorFolio() {
        String folioTxt = vista.txtFolio.getText().trim();
        if (folioTxt.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el Folio de producto.");
            return;
        }
        Productos p = new Productos();
        p.setFolio(vista.txtFolio.getText());
        p = (Productos) db.consultar(p);
        if (p.getFolio() == null) {
            JOptionPane.showMessageDialog(vista, "No se encontró ese Folio.");
        } else {
            ponerModeloEnFormulario(p);
            habilitar();
            vista.txtNombre.requestFocus();
        }

    }

    private boolean cerrarVista() {
        boolean exito = true;
        int opcion = JOptionPane.showConfirmDialog(vista, "¿ deseas cerrar la vista ?",
                "Productos", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (opcion == JOptionPane.YES_NO_OPTION) {
            return exito;
        }
        return !exito;
    }

    private void guardar() {
        productos.setFolio(vista.txtFolio.getText());
        productos.setNombre(vista.txtNombre.getText());
        productos.setPrecio(Float.parseFloat(vista.txtPrecio.getText()));
        productos.setFechaCaducidad(this.fechaMysql());
        productos.setProveedor((vista.txtProveedor.getText()));
        productos.setCantidad(Integer.parseInt(vista.txtCantidad.getText()));
        
    }

    private void mostrarDatos() {

        vista.txtFolio.setText((productos.getFolio()));
        vista.txtNombre.setText(productos.getNombre());
        vista.txtPrecio.setText(String.valueOf(productos.getPrecio()));
        
        vista.txtCantidad.setText(String.valueOf(productos.getCantidad()));
        vista.txtProveedor.setText(productos.getProveedor());

        try {
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            Date fecha = formato.parse(productos.getFechaCaducidad());
            vista.JdcCaducidad.setDate(fecha); 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "surgio un error al convertir fecha",
                    "Pedido", JOptionPane.ERROR_MESSAGE);
        }

        vista.TblProductos.setModel(db.mostrarTabla());

    }

    private void desActivar() {
        String idTxt = vista.txtFolio.getText().trim();
        if (idTxt.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el Folio.");
            return;
        }
        Productos p = new Productos();
        p.setFolio(vista.txtFolio.getText());
        int r = db.desActivar(p);
        if (r == -1) {
            JOptionPane.showMessageDialog(vista, "No se pudo desactivar.");
        } else {
            JOptionPane.showMessageDialog(vista, "Producto desactivado.");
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
            vista.txtFolio.requestFocus();
        }

        if (e.getSource() == vista.BtnGuardar) {

            Productos prod = null;

            if (this.validar()) {
                this.guardar();
                prod = (Productos) db.consultar(productos);

                if (prod == null) {

                    if (db.registrar(productos) > 0) {
                        JOptionPane.showMessageDialog(vista, "Se registro el folio "
                                + productos.getFolio() + "Con existo", "Productos",
                                JOptionPane.INFORMATION_MESSAGE);
                        
                        vista.TblProductos.setModel(db.mostrarTabla());
                    } else {
                        JOptionPane.showMessageDialog(vista, "No fue posible guardar los productos",
                                "Productos", JOptionPane.ERROR_MESSAGE);
                    }

                } else {
                    if (JOptionPane.showConfirmDialog(vista, "El folio ya existe "
                            + vista.txtFolio.getText() + "Deseas Actualizar ?", "Productos",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION) {

                        this.guardar();
                        if (db.actualizar(productos) > 0) {

                            JOptionPane.showMessageDialog(vista, "Se actualizaron los productos con folio "
                                    + productos.getFolio() + productos.getNombre()
                                    + "Con existo", "Productos", JOptionPane.INFORMATION_MESSAGE);
                            vista.TblProductos.setModel(db.mostrarTabla());
                        } else {
                            JOptionPane.showMessageDialog(vista, "No fue posible actualizar los productos",
                                    "Productos", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
                this.mostrarDatos();
                this.limpiar();
                this.deshabilitar();
            } else {
                JOptionPane.showMessageDialog(vista, "Falto capturar informacion");
                }

        }

        if (e.getSource() == vista.BtnBuscar) {
            //validar
            if (vista.txtFolio.getText().equals("")) {
                JOptionPane.showMessageDialog(vista, "Faltó capturar el folio",
                        "Productos", JOptionPane.ERROR_MESSAGE);
                vista.txtFolio.requestFocus();
            } else {

                productos = new Productos();
                productos.setFolio(vista.txtFolio.getText());
                productos = (Productos) db.consultar(productos);
                if (productos != null) {
                    this.mostrarDatos();
                    vista.BtnGuardar.setEnabled(true);
                    vista.BtnBorrar.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(vista, "No se encontraron los productos con el folio:",
                            "Productos", JOptionPane.INFORMATION_MESSAGE);
                }

                
            }

        }

        if (e.getSource() == vista.BtnBorrar) {

            if (JOptionPane.showConfirmDialog(vista, "¿Desea deshabilitar el folio? "
                    + productos.getFolio(), "Productos", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)
                    == JOptionPane.YES_OPTION) {
                db.desActivar(productos);
                vista.TblProductos.setModel(db.mostrarTabla());
                this.limpiar();
            }
        }
    }

    private String fechaMysql() {
        String fec = null;
        Date fechaSeleccionada = vista.JdcCaducidad.getDate();

        if (fechaSeleccionada != null) {
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            
            fec = formato.format(fechaSeleccionada);
        } else {
            JOptionPane.showMessageDialog(vista, "Se requiere seleccionar una fecha",
                    "Productos", JOptionPane.INFORMATION_MESSAGE);
        }
        return fec;
    }

}
