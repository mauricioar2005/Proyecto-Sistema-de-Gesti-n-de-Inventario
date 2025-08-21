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
    private String folio;
    private String nombre;
    private float precio;
    private String fechaCaducidad;
    private int cantidad;
    private String proveedor;

    public Productos() {
        this.folio = "";
        this.nombre = "";
        this.precio = 0.0f;
        this.fechaCaducidad = fechaCaducidad;
        this.cantidad = 0;
        this.proveedor = "";
    }
    
    public Productos(String folio, String nombre, float precio, String fechaCaducidad, int cantidad, String proveedor) {
        this.folio = folio;
        this.nombre = nombre;
        this.precio = precio;
        this.fechaCaducidad = fechaCaducidad;
        this.cantidad = cantidad;
        this.proveedor = proveedor;
    }
    
    public Productos(Productos x) {
        this.folio = x.folio;
        this.nombre = x.nombre;
        this.precio = x.precio;
        this.fechaCaducidad = x.fechaCaducidad;
        this.cantidad = x.cantidad;
        this.proveedor = x.proveedor;
    }
    

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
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