/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.*;

/**
 *
 * @author Manuel
 */
   public class UsuarioDAO extends ManejadorDB {

    /** Crea tabla si no existe (útil en desarrollo) */
    @Override
    public int crearTabla() {
        int filas = 0;
        strConsulta =
            "CREATE TABLE IF NOT EXISTS usuarios (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " usuario VARCHAR(50) UNIQUE NOT NULL," +
            " password VARCHAR(100) NOT NULL," +
            " status TINYINT NOT NULL DEFAULT 1" +
            ")";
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

    /** === API que usará el controlador para el login === */
    public boolean validar(String usuario, String contrasenia) {
        boolean ok = false;
        strConsulta = "SELECT password, status FROM usuarios WHERE usuario=?";
        try {
            if (abrir()) {
                pstm = conexion.prepareStatement(strConsulta);
                pstm.setString(1, usuario);
                registros = pstm.executeQuery();
                if (registros.next()) {
                    String passBD = registros.getString("password");
                    int status = registros.getInt("status");
                    ok = (status == 1) && contrasenia.equals(passBD);
                }
            }
        } catch (SQLException e) {
            System.err.println("validar(): " + e.getMessage());
        } finally { cerrarSilencioso(); }
        return ok;
    }

    /* ===== Implementaciones mínimas de los abstractos ===== */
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

