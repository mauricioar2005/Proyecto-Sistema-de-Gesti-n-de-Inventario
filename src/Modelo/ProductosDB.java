/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.*;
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
            "  idProducto INT PRIMARY KEY AUTO_INCREMENT," +
            "  nombre           VARCHAR(100) NOT NULL," +
            "  precio           DOUBLE NOT NULL," +
            "  fechaCaducidad   DATE NOT NULL," +
            "  cantidad         INT NOT NULL," +
            "  proveedor        VARCHAR(100)," +
            "  status           INT DEFAULT 0" +
            ");";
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

        this.strConsulta =
            "INSERT INTO producto(idProducto, nombre, precio, fechaCaducidad, cantidad, proveedor, status) " +
            "VALUES (NULL, ?, ?, ?, ?, ?, 0);";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNombre());
            this.pstm.setDouble(2, p.getPrecio());

            // java.util.Date -> java.sql.Date
            this.pstm.setDate(3, new java.sql.Date(p.getFechaCaducidad().getTime()));

            this.pstm.setInt(4, p.getCantidad());
            this.pstm.setString(5, p.getProveedor());

            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al registrar producto: " + e.getMessage());
            fila = -1;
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
            "cantidad = ?, proveedor = ? " +
            "WHERE idProducto = ? AND status = 0";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNombre());
            this.pstm.setDouble(2, p.getPrecio());
            this.pstm.setDate(3, new java.sql.Date(p.getFechaCaducidad().getTime()));
            this.pstm.setInt(4, p.getCantidad());
            this.pstm.setString(5, p.getProveedor());
            this.pstm.setInt(6, p.getIdProducto());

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

        this.strConsulta = "UPDATE producto SET status = 0 WHERE idProducto = ?";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, p.getIdProducto());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al activar producto: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int desActivar(Object obj) {
        if (!(obj instanceof Productos)) return 0;

        int fila = 0;
        Productos p = (Productos) obj;

        this.strConsulta = "UPDATE producto SET status = 1 WHERE idProducto = ?";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, p.getIdProducto());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al desactivar producto: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public Object consultar(Object obj) {
        if (!(obj instanceof Productos)) return null;

        Productos p = (Productos) obj;

        this.strConsulta =
            "SELECT idProducto, nombre, precio, fechaCaducidad, cantidad, proveedor " +
            "FROM producto WHERE status = 0 AND idProducto = ?";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, p.getIdProducto());
            registros = this.pstm.executeQuery();

            if (registros.next()) {
                p.setNombre(registros.getString("nombre"));
                p.setPrecio(registros.getDouble("precio"));
                java.sql.Date f = registros.getDate("fechaCaducidad");
                p.setFechaCaducidad(f == null ? null : new java.util.Date(f.getTime()));
                p.setCantidad(registros.getInt("cantidad"));
                p.setProveedor(registros.getString("proveedor"));
            } else {
                p.setIdProducto(-1); // no encontrado
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al consultar producto: " + e.getMessage());
        }
        return p;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta =
            "SELECT idProducto, nombre, precio, fechaCaducidad, cantidad, proveedor, status " +
            "FROM producto WHERE status = ? ORDER BY idProducto DESC";
        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
        return registros; // cierra quien consuma el ResultSet
    }

    @Override
    public int contarReg(int status) {
        int cantidad = 0;
        this.strConsulta = "SELECT COUNT(*) AS cantidad FROM producto WHERE status = ?";
        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
            if (registros.next()) cantidad = registros.getInt("cantidad");
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al contar productos: " + e.getMessage());
        }
        return cantidad;
    }
}
