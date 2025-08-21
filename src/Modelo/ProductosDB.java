/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mauri
 */
public class ProductosDB extends ManejadorDB{
    public ProductosDB(){
        
    }

    @Override
    public int crearTabla() {
        this.strConsulta =
            "CREATE TABLE IF NOT EXISTS producto (" +
            "idProducto (idProducto INT PRIMARY KEY AUTO_INCREMENT," +
            "folio VARCHAR(20)," +
            "nombre VARCHAR(100) NOT NULL," +
            "precio FLOAT," +
            "fechaCaducidad DATE," +
            "cantidad INT NOT NULL," +
            "proveedor VARCHAR(100)," +
            "status INT DEFAULT (0));";
        int fila = 0;
        try {
            if (this.abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                fila = this.pstm.executeUpdate();
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Error al crear la tabla producto: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int registrar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        int fila = 0;
        Productos p = (Productos) obj;

        this.strConsulta = "INSERT INTO producto VALUES (NULL,?, ?, ?, ?, ?, ?, 0);";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            
            this.pstm.setString(1, p.getFolio());
            this.pstm.setString(2, p.getNombre());
            this.pstm.setFloat(3, p.getPrecio());
            this.pstm.setString(4, p.getFechaCaducidad());
            this.pstm.setInt(5, p.getCantidad());
            this.pstm.setString(6, p.getProveedor());

            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al registrar producto: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public int actualizar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        int fila = 0;
        Productos p = (Productos) obj;

        this.strConsulta =
            "UPDATE producto SET nombre = ?, precio = ?, fechaCaducidad = ?, " +
            "cantidad = ?, proveedor = ?, status = 0 " +
            "WHERE folio = ?";
        this.abrir();
        try {
            
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNombre());
            this.pstm.setFloat(2, p.getPrecio());
            this.pstm.setString(3, p.getFechaCaducidad());
            this.pstm.setInt(4, p.getCantidad());
            this.pstm.setString(5, p.getProveedor());
            this.pstm.setString(6, p.getFolio());


            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al actualizar producto: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int activar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        int fila = 0;
        Productos p = (Productos) obj;
        this.strConsulta = "UPDATE producto SET status = 0 WHERE folio = ?";
        this.abrir();

        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getFolio());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al activar producto: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public int desActivar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        int fila = 0;
        Productos p = (Productos) obj;
        this.strConsulta = "UPDATE producto SET status = 1 WHERE folio = ?";
        this.abrir();
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getFolio());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al desactivar producto: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public Object consultar(Object obj) {
        if (!(obj instanceof Productos)) return null;
        Productos p = (Productos) obj;
        this.strConsulta =
            "SELECT * FROM producto WHERE status = 0 AND folio = ?";
        this.abrir();
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getFolio());
            registros = this.pstm.executeQuery();
            if (registros.next()) {
                p.setNombre(registros.getString("nombre"));
                p.setPrecio(registros.getFloat("precio"));
                p.setFechaCaducidad(registros.getString("fechaCaducidad"));
                p.setCantidad(registros.getInt("cantidad"));
                p.setProveedor(registros.getString("proveedor"));
            } else p = null;
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al consultar producto: " + e.getMessage());
        }
        return p;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta = "SELECT * FROM producto WHERE status = ?";
        this.abrir();        
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
        return registros;
    }

    @Override
    public int contarReg(int status) {
        int cantidad = 0;
        this.strConsulta = "SELECT COUNT(*) AS cantidad FROM producto WHERE status = ?";
        this.abrir();      
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            
            registros = this.pstm.executeQuery();
            if (registros.next()) cantidad = registros.getInt("cantidad");
            
        } catch (SQLException e) {
            System.err.println("Error al contar productos: " + e.getMessage());
        }
        return cantidad;
    }
    
    public DefaultTableModel mostrarTabla(){
        DefaultTableModel modelo = new DefaultTableModel();
        
        ProductosDB db = new ProductosDB();
        ResultSet reg = db.todos(0);
        modelo.addColumn("folio");
        modelo.addColumn("nombre");
        modelo.addColumn("precio");
        modelo.addColumn("fechaCaducidad");
        modelo.addColumn("cantidad");
        modelo.addColumn("Proveedor");
        
        
        
        try{
            ResultSetMetaData metaData = reg.getMetaData();
            int columnas = metaData.getColumnCount();
            
            modelo.setColumnCount(0);
                for (int i = 1; i <= columnas; i++){
                    modelo.addColumn(metaData.getColumnLabel(i));
                }

                while(reg.next()){
                    Object[] fila = new Object[columnas];
                    for (int i = 1; i <= columnas; i++){
                        fila[i - 1] = reg.getObject(i);
                    }
                    modelo.addRow(fila); 
                }
        } catch (SQLException e){
            System.err.println("Surgio un error" + e.getMessage());
        }
        return modelo;
    }

    
}
