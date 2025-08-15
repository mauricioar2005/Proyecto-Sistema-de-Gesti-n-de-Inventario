/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.*;
/**
 *
 * @author cresp
 */
public class PedidoDB extends ManejadorDB {

    public PedidoDB() {
    }

    @Override
    public int crearTabla() {
        this.strConsulta =
            "CREATE TABLE IF NOT EXISTS pedido (" +
            "  idPedido INT PRIMARY KEY AUTO_INCREMENT," +
            "  nombreCliente   VARCHAR(100) NOT NULL," +
            "  telefono        VARCHAR(20)," +
            "  fecha           DATE NOT NULL," +
            "  nombreProducto  VARCHAR(100) NOT NULL," +
            "  cantidad        INT NOT NULL," +
            "  status          INT DEFAULT 0" +
            ");";
        int fila = 0;
        try {
            if(this.abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                fila = this.pstm.executeUpdate();
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Surgió un error al crear la tabla pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int registrar(Object obj) {
        if (!(obj instanceof Pedido)) return 0;

        int fila = 0;
        Pedido p = (Pedido) obj;

        this.strConsulta =
            "INSERT INTO pedido(idPedido, nombreCliente, telefono, fecha, nombreProducto, cantidad, status) " +
            "VALUES (NULL, ?, ?, ?, ?, ?, 0);";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNombreCliente());
            this.pstm.setString(2, p.getTelefono());

            if (p.getFecha() == null) {
                this.pstm.setNull(3, Types.DATE);
            } else {
                this.pstm.setDate(3, new java.sql.Date(p.getFecha().getTime()));
            }

            this.pstm.setString(4, p.getNombreProducto());
            this.pstm.setInt(5, p.getCantidad());

            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al registrar pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int actualizar(Object obj) {
        if (!(obj instanceof Pedido)) return 0;

        int fila = 0;
        Pedido p = (Pedido) obj;

        this.strConsulta =
            "UPDATE pedido SET nombreCliente = ?, telefono = ?, fecha = ?, " +
            "nombreProducto = ?, cantidad = ? " +
            "WHERE idPedido = ? AND status = 0";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNombreCliente());
            this.pstm.setString(2, p.getTelefono());

            if (p.getFecha() == null) {
                this.pstm.setNull(3, Types.DATE);
            } else {
                this.pstm.setDate(3, new java.sql.Date(p.getFecha().getTime()));
            }

            this.pstm.setString(4, p.getNombreProducto());
            this.pstm.setInt(5, p.getCantidad());
            this.pstm.setInt(6, p.getIdPedido());

            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al actualizar pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int activar(Object obj) {
        if (!(obj instanceof Pedido)) return 0;

        int fila = 0;
        Pedido p = (Pedido) obj;

        this.strConsulta = "UPDATE pedido SET status = 0 WHERE idPedido = ?";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, p.getIdPedido());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al activar pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int desActivar(Object obj) {
        if (!(obj instanceof Pedido)) return 0;

        int fila = 0;
        Pedido p = (Pedido) obj;

        this.strConsulta = "UPDATE pedido SET status = 1 WHERE idPedido = ?";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, p.getIdPedido());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al desactivar pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public Object consultar(Object obj) {
        if (!(obj instanceof Pedido)) return null;

        Pedido p = (Pedido) obj;

        this.strConsulta =
            "SELECT idPedido, nombreCliente, telefono, fecha, nombreProducto, cantidad " +
            "FROM pedido WHERE status = 0 AND idPedido = ?";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, p.getIdPedido());
            registros = this.pstm.executeQuery();

            if (registros.next()) {
                p.setNombreCliente(registros.getString("nombreCliente"));
                p.setTelefono(registros.getString("telefono"));
                java.sql.Date f = registros.getDate("fecha");
                p.setFecha(f == null ? null : new java.util.Date(f.getTime()));
                p.setNombreProducto(registros.getString("nombreProducto"));
                p.setCantidad(registros.getInt("cantidad"));
            } else {
                p.setIdPedido(-1); // no encontrado
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al consultar pedido: " + e.getMessage());
        }
        return p;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta =
            "SELECT idPedido, nombreCliente, telefono, fecha, nombreProducto, cantidad, status " +
            "FROM pedido WHERE status = ? ORDER BY idPedido DESC";
        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
        } catch (SQLException e) {
            System.err.println("Surgió un error al listar pedidos: " + e.getMessage());
        }
        return registros; // cierra quien consuma el ResultSet
    }

    @Override
    public int contarReg(int status) {
        int cantidad = 0;
        this.strConsulta = "SELECT COUNT(*) AS cantidad FROM pedido WHERE status = ?";
        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
            if (registros.next()) cantidad = registros.getInt("cantidad");
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al contar pedidos: " + e.getMessage());
        }
        return cantidad;
    }
}
