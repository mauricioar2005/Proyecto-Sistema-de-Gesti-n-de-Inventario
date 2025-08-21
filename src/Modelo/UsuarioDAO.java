/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Modelo.ManejadorDB;
import java.sql.*;

/**
 * DAO de usuarios: esquema mínimo (id, usuario, password)
 */
public class UsuarioDAO extends ManejadorDB {

    private static final boolean USAR_HASH_SHA256 = false;

    
    @Override
    public int crearTabla() {
        int filas = 0;
        strConsulta =
            "CREATE TABLE IF NOT EXISTS usuarios (" +
            "  id INT UNSIGNED NOT NULL AUTO_INCREMENT," +
            "  usuario VARCHAR(50) UNIQUE NOT NULL," +
            "  `password` VARCHAR(255) NOT NULL," +
            "  PRIMARY KEY (id)" +
            ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;";
        try {
            if (abrir()) {
                pstm = conexion.prepareStatement(strConsulta);
                filas = pstm.executeUpdate();
            }
        } catch (SQLException e) {
            System.err.println("crearTabla(): " + e.getMessage());
        } finally { cerrarSilencioso(); }
        return filas;
    }
    
    public boolean validar(String usuario, String contrasenia) {
        boolean ok = false;
        strConsulta = USAR_HASH_SHA256
            ? "SELECT 1 FROM usuarios WHERE usuario=? AND `password`=SHA2(?,256) LIMIT 1"
            : "SELECT 1 FROM usuarios WHERE usuario=? AND `password`=? LIMIT 1";
        try {
            if (abrir()) {
                pstm = conexion.prepareStatement(strConsulta);
                pstm.setString(1, usuario);
                pstm.setString(2, contrasenia);
                registros = pstm.executeQuery();
                ok = registros.next();
            }
        } catch (SQLException e) {
            System.err.println("validar(): " + e.getMessage());
        } finally { cerrarSilencioso(); }
        return ok;
    }

    
    public int registrar(String usuario, String contrasenia) {
        int filas = 0;
        strConsulta = USAR_HASH_SHA256
            ? "INSERT INTO usuarios (usuario, `password`) VALUES (?, SHA2(?,256))"
            : "INSERT INTO usuarios (usuario, `password`) VALUES (?, ?)";
        try {
            if (abrir()) {
                pstm = conexion.prepareStatement(strConsulta);
                pstm.setString(1, usuario);
                pstm.setString(2, contrasenia);
                filas = pstm.executeUpdate();
            }
        } catch (SQLException e) {
            System.err.println("registrar(usuario,pass): " + e.getMessage());
        } finally { cerrarSilencioso(); }
        return filas;
    }

    
    @Override public int registrar(Object obj) { return 0; }
    @Override public int actualizar(Object obj) { return 0; }
    @Override public int activar(Object obj) { return 0; }
    @Override public int desActivar(Object obj) { return 0; }
    @Override public Object consultar(Object obj) { return null; }
    @Override public ResultSet todos(int status) { return null; }
    @Override public int contarReg(int status) { return 0; }

    private void cerrarSilencioso() {
        try { if (registros != null) registros.close(); } catch (Exception ignore) {}
        try { if (pstm != null) pstm.close(); } catch (Exception ignore) {}
        cerrar();
    }
}


