/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.Date;
/**
 *
 * @author mauri
 */
public class Productos {
    private int idProducto;
    private String nombre;
    private double precio;
    private Date fechaCaducidad;
    private int cantidad;
    private String proveedor;
    
    public Productos() {
        this.idProducto = 0;
        this.nombre = "";
        this.precio = 0;
        this.fechaCaducidad = new Date();
        this.cantidad = 0;
        this.proveedor = "";
    }

    public Productos(int idProducto, String nombre, double precio, Date fechaCaducidad, int cantidad, String proveedor) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.fechaCaducidad = fechaCaducidad;
        this.cantidad = cantidad;
        this.proveedor = proveedor;
    }
    
    
    public Productos(Productos x) {
        this.idProducto = x.idProducto;
        this.nombre = x.nombre;
        this.precio = x.precio;
        this.fechaCaducidad = x.fechaCaducidad;
        this.cantidad = x.cantidad;
        this.proveedor = x.proveedor;
    }
    
    
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Date getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(Date fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }
    
    
    
    
}
