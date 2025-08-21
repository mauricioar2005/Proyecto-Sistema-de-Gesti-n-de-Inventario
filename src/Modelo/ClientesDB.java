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
 * @author cresp
 */
public class ClientesDB extends ManejadorDB{
    public ClientesDB(){
        
    }
    
    @Override
    public int crearTabla() {
        this.strConsulta =
            "CREATE TABLE IF NOT EXISTS cliente (" +
            "idCliente INT PRIMARY KEY AUTO_INCREMENT," +
            "numCliente VARCHAR(20)," +
            "nombre VARCHAR(100) NOT NULL," +
            "telefono VARCHAR(15)," +
            "fechaRegistro DATE," +
            "domicilio VARCHAR(100)," +
            "ciudad VARCHAR(25)," +
            "estado VARCHAR(25)," +    
            "status INT DEFAULT (0)" +
            ");";
        int fila = 0;
        try {
            if (this.abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                fila = this.pstm.executeUpdate();
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Error al crear la tabla cliente: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int registrar(Object obj) {
        if (!(obj instanceof Clientes)) return 0;
        int fila = 0;
        Clientes c = (Clientes) obj;

        this.strConsulta = "INSERT INTO cliente (numCliente,nombre,telefono,fechaRegistro,domicilio,ciudad,estado,status) VALUES (?, ?, ?, ?, ?, ?, ?, 0);";

        try {
            this.abrir();
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            
            this.pstm.setString(1, c.getNumCliente());
            this.pstm.setString(2, c.getNombre());
            this.pstm.setString(3, c.getTelefono());
            this.pstm.setString(4, c.getFechaRegistro());
            this.pstm.setString(5, c.getDomicilio());
            this.pstm.setString(6, c.getCiudad());
            this.pstm.setString(7, c.getEstado());

            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al registrar cliente: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public int actualizar(Object obj) {
        if (!(obj instanceof Clientes)) return 0;
        int fila = 0;
        Clientes c = (Clientes) obj;

        this.strConsulta =
            "UPDATE cliente SET nombre = ?, telefono = ?, fechaRegistro = ?, " +
            "domicilio = ?, ciudad = ?, estado = ?, status = 0 " +
            "WHERE numCliente = ?";
        this.abrir();
        try {
            
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, c.getNombre());
            this.pstm.setString(2, c.getTelefono());
            this.pstm.setString(3, c.getFechaRegistro());
            this.pstm.setString(4, c.getDomicilio());
            this.pstm.setString(5, c.getCiudad());
            this.pstm.setString(6, c.getEstado());
            this.pstm.setString(7, c.getNumCliente());


            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int activar(Object obj) {
        if (!(obj instanceof Clientes)) return 0;
        int fila = 0;
        Clientes c = (Clientes) obj;
        this.strConsulta = "UPDATE cliente SET status = 0 WHERE numCliente = ?";
        this.abrir();

        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, c.getNumCliente());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al activar cliente: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public int desActivar(Object obj) {
        if (!(obj instanceof Clientes)) return 0;
        int fila = 0;
        Clientes c = (Clientes) obj;
        this.strConsulta = "UPDATE cliente SET status = 1 WHERE numCliente = ?";
        this.abrir();
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, c.getNumCliente());
            fila = this.pstm.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            fila = -1;
            System.err.println("Error al desactivar cliente: " + e.getMessage());
        }
        return fila;
    }

    @Override
    public Object consultar(Object obj) {
        if (!(obj instanceof Clientes)) return null;
        Clientes c = (Clientes) obj;
        this.strConsulta =
            "SELECT * FROM cliente WHERE status = 0 AND numCliente = ?";
        this.abrir();
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, c.getNumCliente());
            registros = this.pstm.executeQuery();
            if (registros.next()) {
                c.setNombre(registros.getString("nombre"));
                c.setTelefono(registros.getString("telefono"));
                c.setFechaRegistro(registros.getString("fechaRegistro"));
                c.setDomicilio(registros.getString("domicilio"));
                c.setCiudad(registros.getString("ciudad"));
                c.setEstado(registros.getString("estado"));
            } else c= null;
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al consultar cliente: " + e.getMessage());
        }
        return c;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta = "SELECT * FROM cliente WHERE status = ?";
        this.abrir();        
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            registros = this.pstm.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error al listar cliente: " + e.getMessage());
        }
        return registros;
    }
    
    @Override
    public int contarReg(int status) {
        int numCliente = 0;
        this.strConsulta = "SELECT COUNT(*) AS numCliente FROM cliente WHERE status = ?";
        this.abrir();      
        
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            
            registros = this.pstm.executeQuery();
            if (registros.next()) numCliente = registros.getInt("numCliente");
            
            //this.cerrar();
        } catch (SQLException e) {
            System.err.println("Error al contar cliente: " + e.getMessage());
        }
        return numCliente;
    }
    
    public DefaultTableModel mostrarTabla(){
        DefaultTableModel modelo = new DefaultTableModel();
        
        ClientesDB db = new ClientesDB();
        ResultSet reg = db.todos(0);
        modelo.addColumn("numCliente");
        modelo.addColumn("nombre");
        modelo.addColumn("telefono");
        modelo.addColumn("fechaRegistro");
        modelo.addColumn("domicilio");
        modelo.addColumn("ciudad");
        modelo.addColumn("estado");
        
        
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
