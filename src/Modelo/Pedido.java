/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.Date;
/**
 *
 * @author cresp
 */
public class Pedido {
    private int idPedido;
    private String nombreCliente;
    private String telefono;
    private Date fecha;
    private String nombreProducto;
    private int cantidad;

    public Pedido() {  
    this.idPedido = 0;
    this.nombreCliente = "";
    this.telefono = "";
    this.fecha = new Date();
    this.nombreProducto = "";
    this.cantidad = 0;
}
    
    
    public Pedido(int idPedido, String nombreCliente, String telefono, Date fecha, String nombreProducto, int cantidad) {
        this.idPedido = idPedido;
        this.nombreCliente = nombreCliente;
        this.telefono = telefono;
        this.fecha = fecha;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
    }

    public Pedido(Pedido x) {
        this.idPedido = x.idPedido;
        this.nombreCliente = x.nombreCliente;
        this.telefono = x.telefono;
        this.fecha = x.fecha;
        this.nombreProducto = x.nombreProducto;
        this.cantidad = x.cantidad;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
}
