package Modelo;

import java.util.Date;

public class Pedido {
    private String folioPedido;        // Integer para AUTO_INCREMENT
    private String nombreCliente;
    private String telefono;
    private String fecha;              // null por defecto
    private String nombreProducto;
    private int cantidad;

    public Pedido() {
        this.folioPedido = "";
        this.nombreCliente = "";
        this.telefono = "";
        this.fecha = null;
        this.nombreProducto = "";
        this.cantidad = 0;
    }

    public Pedido(String folioPedido, String nombreCliente, String telefono, String fecha, String nombreProducto, int cantidad) {
        this.folioPedido = folioPedido;
        this.nombreCliente = nombreCliente;
        this.telefono = telefono;
        this.fecha = fecha;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
    }
    
    
    
    public Pedido(Pedido X) {
        this.folioPedido = X.folioPedido;
        this.nombreCliente = X.nombreCliente;
        this.telefono = X.telefono;
        this.fecha = X.fecha;
        this.nombreProducto = X.nombreProducto;
        this.cantidad = X.cantidad;
    }
    
    

    public String getFolioPedido() {
        return folioPedido;
    }

    public void setFolioPedido(String folioPedido) {
        this.folioPedido = folioPedido;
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

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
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