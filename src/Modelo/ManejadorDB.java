/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author mauri
 */
public abstract class ManejadorDB {
    protected Connection conexion;
    protected PreparedStatement pstm;
    protected ResultSet registros;
    protected String strConsulta;
    
    //constantes
    final static String DATABASE = "sistema";
    final static String IP_SERVER = "localhost";
    final static String USER = "root";
    final static String PASSWORD = "NewVegas21";
    final static String URL = "jdbc:mysql://"
            + IP_SERVER + ":3306/" + DATABASE;
    
    //metodos de persistencias
    public abstract int crearTabla();
    public abstract int registrar(Object obj);
    public abstract int actualizar(Object obj);
    public abstract int activar(Object obj);
    public abstract int desActivar(Object obj);
    
    //metodos de proyeccion
    
    public abstract Object consultar(Object obj);
    public abstract ResultSet todos(int status);
    public abstract int contarReg(int status);
    
    public boolean abrir(){
        boolean exito = false;
        
        try{
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            if(conexion!=null)exito = true;
        
        }catch (SQLException e){
            
            System.err.println("Surgio un error al Abrir la base de datos " + e.getMessage());
        
        
        }
        return exito;
        
    }
    public void cerrar() throws SQLException{
        if(!conexion.isClosed())
            conexion.close();
    }
}
