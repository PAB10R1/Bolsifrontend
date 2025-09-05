
package com.umg.spotify.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown =true)//lo que hace esto es descartar los atributos que no vengan de la api, en nuestro caso el created at y updated at creo que era
public class ProveedorModel {
    private Integer id_proveedor;
    private String nombre;
    private String telefono;
    private String email;
    private String direccion;
    
    public ProveedorModel(){
    }

    public Integer getId_proveedor() {
        return id_proveedor;
    }

    public void setId_proveedor(Integer id_proveedor) {
        this.id_proveedor = id_proveedor;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direcion) {
        this.direccion = direcion;
    }
    
    @Override
    public String toString() {
        return nombre;
    }
    
    
}
