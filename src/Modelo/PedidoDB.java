package Modelo;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;


public class PedidoDB extends ManejadorDB {

    public PedidoDB() {
    }

    
    @Override
    public int crearTabla() {
        this.strConsulta
                = "CREATE TABLE IF NOT EXISTS pedido ("
                + "idPedido INT PRIMARY KEY AUTO_INCREMENT,"
                + "folioCliente VARCHAR(20),"
                + "nombreCliente VARCHAR(100) NOT NULL,"
                + "telefono VARCHAR(15),"
                + "fecha DATE,"
                + "nombreProducto VARCHAR(100) NOT NULL,"
                + "cantidad INT NOT NULL,"
                + "status INT DEFAULT 0"
                + ")";
        int fila = 0;
        try {
            if (this.abrir()) {
                this.pstm = this.conexion.prepareStatement(strConsulta);
                fila = this.pstm.executeUpdate();
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Error al crear tabla pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int registrar(Object obj) {
        if (!(obj instanceof Pedido)) {
            return 0;
        }
        int fila = 0;
        Pedido p = (Pedido) obj;

        this.strConsulta = "INSERT INTO pedido (folioPedido, nombreCliente, telefono, fecha, nombreProducto, cantidad, status) VALUES (?, ?, ?, ?, ?, ?, 0)";
        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);

            this.pstm.setString(1, p.getFolioPedido());
            this.pstm.setString(2, p.getNombreCliente());
            this.pstm.setString(3, p.getTelefono());
            this.pstm.setString(4, p.getFecha());
            this.pstm.setString(5, p.getNombreProducto());
            this.pstm.setInt(6, p.getCantidad());

            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al registrar pedido: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public int actualizar(Object obj) {
        if (!(obj instanceof Pedido)) {
            return 0;
        }
        int fila = 0;
        Pedido p = (Pedido) obj;
        

        this.strConsulta = "UPDATE pedido "
                + "SET nombreCliente = ?, telefono = ?, fecha = ?, nombreProducto = ?, cantidad = ?, status = 0 "
                + "WHERE folioPedido = ?";
        this.abrir();
        try {

            this.pstm = this.conexion.prepareStatement(this.strConsulta);

            this.pstm.setString(1, p.getNombreCliente());
            this.pstm.setString(2, p.getTelefono());
            this.pstm.setString(3, p.getFecha());
            this.pstm.setString(4, p.getNombreProducto());
            this.pstm.setInt(5, p.getCantidad());
            this.pstm.setString(6, p.getFolioPedido());
            fila = pstm.executeUpdate();
            this.cerrar();

        } catch (SQLException e) {
            System.err.println("Error al actualizar pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int activar(Object obj) {
        if (!(obj instanceof Pedido)) {
            return 0;
        }
        int fila = 0;
        Pedido p = (Pedido) obj;
        

        this.strConsulta = "UPDATE pedido SET status = 0 WHERE folioPedido = ?";
        this.abrir();
        try {

            this.pstm = this.conexion.prepareStatement(strConsulta);
            this.pstm.setString(1, p.getFolioPedido());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al activar pedido: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int desActivar(Object obj) {
        if (!(obj instanceof Pedido)) {
            return 0;
        }
        int fila = 0;
        Pedido p = (Pedido) obj;
        

        this.strConsulta = "UPDATE pedido SET status=1 WHERE folioPedido=?";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getFolioPedido());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al desactivar pedido: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public Object consultar(Object obj) {
        if (!(obj instanceof Pedido)) {
            return null;
        }
        Pedido p = (Pedido) obj;
       
        this.strConsulta = "SELECT * FROM pedido WHERE status = 0 AND folioPedido = ?";
        this.abrir();
        try {

            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getFolioPedido());
            registros = this.pstm.executeQuery();
            if (registros.next()) {
                p.setNombreCliente(registros.getString("nombreCliente"));
                p.setTelefono(registros.getString("telefono"));
                p.setFecha(registros.getString("fecha"));
                p.setNombreProducto(registros.getString("nombreProducto"));
                p.setCantidad(registros.getInt("cantidad"));

            } else {
                p = null;
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al consultar pedido: " + e.getMessage());
        }
        return p;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta = "SELECT * FROM pedido WHERE status = ?";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
            
        } catch (SQLException e) {
            System.err.println("Error al listar pedidos: " + e.getMessage());
        }
        return registros;
    }

    @Override
    public int contarReg(int status) {
        int n = 0;
        this.strConsulta = "SELECT COUNT(*) AS n FROM pedido WHERE status=?";
        this.abrir();
        try {

            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);

            registros = this.pstm.executeQuery();
            if (registros.next()) {
                n = registros.getInt("n");
            }

        } catch (SQLException e) {
            System.err.println("Error al contar pedidos: " + e.getMessage());
        }
        return n;
    }

    public DefaultTableModel mostrarTabla() {
        DefaultTableModel modelo = new DefaultTableModel();

        PedidoDB db = new PedidoDB();
        ResultSet reg = db.todos(0);
        modelo.addColumn("folioPedido");
        modelo.addColumn("nombreCliente");
        modelo.addColumn("telefono");
        modelo.addColumn("fecha");
        modelo.addColumn("nombreProducto");
        modelo.addColumn("cantidad");
        
        try {
            ResultSetMetaData metaData = reg.getMetaData();
            int columnas = metaData.getColumnCount();

            modelo.setColumnCount(0);
          
            for (int i = 1; i <= columnas; i++) {
                modelo.addColumn(metaData.getColumnLabel(i));
            }

            while (reg.next()) {
                Object[] fila = new Object[columnas];
                for (int i = 1; i <= columnas; i++) {
                    fila[i - 1] = reg.getObject(i);
                }
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Surgio un error" + e.getMessage());
        }
        return modelo;
    }
}

