/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 * Modelo de cliente
 */
public class Clientes {
    private String numCliente;
    private String nombre;
    private String telefono;
    private String fechaRegistro;
    private String domicilio;
    private String ciudad;
    private String estado;

    public Clientes() {
        this.numCliente = "";
        this.nombre = "";
        this.telefono = "";
        this.fechaRegistro = "";
        this.domicilio = "";
        this.ciudad = "";
        this.estado = "";
    }

    public Clientes(String numCliente, String nombre, String telefono, String fechaRegistro,
                    String domicilio, String ciudad, String estado) {
        this.numCliente = numCliente;
        this.nombre = nombre;
        this.telefono = telefono;
        this.fechaRegistro = fechaRegistro;
        this.domicilio = domicilio;
        this.ciudad = ciudad;
        this.estado = estado;
    }

    public Clientes(Clientes x) {
        this(x.numCliente, x.nombre, x.telefono, x.fechaRegistro, x.domicilio, x.ciudad, x.estado);
    }

    public String getNumCliente() {
        return numCliente;
    }

    public void setNumCliente(String numCliente) {
        this.numCliente = numCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
