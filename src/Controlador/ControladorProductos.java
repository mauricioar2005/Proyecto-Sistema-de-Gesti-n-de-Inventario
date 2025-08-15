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
    private Productos modelo = new Productos();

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

        deshabilitar();
        recargarTabla();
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
        vista.TxtId.setEnabled(true);
        vista.TxtNombre.setEnabled(true);
        vista.TxtPrecio.setEnabled(true);
        vista.JdcCaducidad.setEnabled(true);
        vista.TxtCantidad.setEnabled(true);
        vista.TxtProveedor.setEnabled(true);
        vista.BtnGuardar.setEnabled(true);
    }

    private void deshabilitar() {
        vista.TxtId.setEnabled(!true);
        vista.TxtNombre.setEnabled(!true);
        vista.TxtPrecio.setEnabled(!true);
        vista.JdcCaducidad.setEnabled(!true);
        vista.TxtCantidad.setEnabled(!true);
        vista.TxtProveedor.setEnabled(!true);
        vista.BtnGuardar.setEnabled(!true);
    }

    private void limpiar() {
        vista.TxtId.setText("");
        vista.TxtNombre.setText("");
        vista.TxtPrecio.setText("");
        vista.JdcCaducidad.setDate(new Date());
        vista.TxtCantidad.setText("");
        vista.TxtProveedor.setText("");
        vista.TxtBuscar.setText("");
        vista.TxtId.requestFocus();
    }

    private boolean validar() {
        try {
            if (vista.TxtNombre.getText().trim().isEmpty()
             || vista.TxtPrecio.getText().trim().isEmpty()
             || vista.JdcCaducidad.getDate() == null
             || vista.TxtCantidad.getText().trim().isEmpty())
                return false;

            Double.parseDouble(vista.TxtPrecio.getText().trim());
            Integer.parseInt(vista.TxtCantidad.getText().trim());
            return true;
        } catch (NumberFormatException ex) { return false; }
    }

    private void leerFormularioEnModelo() {
        modelo.setNombre(vista.TxtNombre.getText().trim());
        modelo.setPrecio(Double.parseDouble(vista.TxtPrecio.getText().trim()));
        modelo.setFechaCaducidad(vista.JdcCaducidad.getDate());
        modelo.setCantidad(Integer.parseInt(vista.TxtCantidad.getText().trim()));
        modelo.setProveedor(vista.TxtProveedor.getText().trim());
        String id = vista.TxtId.getText().trim();
        modelo.setIdProducto(id.isEmpty() ? 0 : Integer.parseInt(id));
    }

    private void ponerModeloEnFormulario(Productos p) {
        vista.TxtId.setText(String.valueOf(p.getIdProducto()));
        vista.TxtNombre.setText(p.getNombre());
        vista.TxtPrecio.setText(String.valueOf(p.getPrecio()));
        vista.JdcCaducidad.setDate(p.getFechaCaducidad());
        vista.TxtCantidad.setText(String.valueOf(p.getCantidad()));
        vista.TxtProveedor.setText(p.getProveedor());
    }

    private void recargarTabla() {
        DefaultTableModel m = new DefaultTableModel(
            new Object[]{"ID","Nombre","Precio","Caducidad","Cantidad","Proveedor"}, 0);
        vista.TblProductos.setModel(db.mostrarTabla());                    // <<--- USANDO TblProductos

        ResultSet rs = db.todos(0);
        try {
            while (rs != null && rs.next()) {
                m.addRow(new Object[]{
                    rs.getInt("idProducto"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getDate("fechaCaducidad"),
                    rs.getInt("cantidad"),
                    rs.getString("proveedor")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error cargando productos: " + e.getMessage(),
                    "Productos", JOptionPane.ERROR_MESSAGE);
        } finally { db.cerrar();
}
    }

    private void buscarPorId() {
        String idTxt = vista.TxtId.getText().trim();
        if (idTxt.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el ID de producto.");
            return;
        }
        Productos p = new Productos();
        p.setIdProducto(Integer.parseInt(idTxt));
        p = (Productos) db.consultar(p);
        if (p.getIdProducto() == -1) {
            JOptionPane.showMessageDialog(vista, "No se encontró ese ID.");
        } else {
            ponerModeloEnFormulario(p);
            habilitar();
            vista.TxtNombre.requestFocus();
        }
    }

    private void guardar() {
        if (!validar()) { JOptionPane.showMessageDialog(vista, "Completa nombre, precio, fecha y cantidad."); return; }
        leerFormularioEnModelo();

        int r = (modelo.getIdProducto() == 0) ? db.registrar(modelo) : db.actualizar(modelo);
        if (r == -1) {
            JOptionPane.showMessageDialog(vista, "Error al guardar.");
        } else {
            JOptionPane.showMessageDialog(vista, "Producto guardado.");
            recargarTabla();
            deshabilitar();
            limpiar();
        }
    }

    private void desactivar() {
        String idTxt = vista.TxtId.getText().trim();
        if (idTxt.isEmpty()) { JOptionPane.showMessageDialog(vista, "Ingresa el ID."); return; }
        Productos p = new Productos();
        p.setIdProducto(Integer.parseInt(idTxt));
        int r = db.desActivar(p);
        if (r == -1) JOptionPane.showMessageDialog(vista, "No se pudo desactivar.");
        else {
            JOptionPane.showMessageDialog(vista, "Producto desactivado.");
            recargarTabla(); limpiar(); deshabilitar();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object s = e.getSource();
        if (s == vista.BtnNuevo) { habilitar(); limpiar(); vista.TxtNombre.requestFocus(); }
        else if (s == vista.BtnGuardar) { guardar(); }
        else if (s == vista.BtnCancelar) { deshabilitar(); limpiar(); }
        else if (s == vista.BtnBorrar) { desactivar(); }
        else if (s == vista.BtnLimpiar) { limpiar(); }
        else if (s == vista.BtnCerrar) { vista.dispose(); }
        else if (s == vista.BtnBuscar) { buscarPorId(); }
    }
}
