package com.example.petbesti.model;

import java.io.Serializable;

public class Usuario implements Serializable {

    private int IdUsuario;
    private String Nombre;
    private String Apellido;
    private String Direccion;
    private String Telefono;
    private String Email;
    private String Clave;
    private boolean Estado;
    private String FechaRegistro;
    private Rol IdRol;

    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String apellido, String direccion, String telefono,
                   String email, String clave, boolean estado, String fechaRegistro, Rol idRol){
        this.IdUsuario = idUsuario;
        this.Nombre = nombre;
        this.Apellido = apellido;
        this.Direccion = direccion;
        this.Telefono = telefono;
        this.Email = email;
        this.Clave = clave;
        this.Estado = estado;
        this.FechaRegistro = fechaRegistro;
        this.IdRol = idRol;

    }

    public int getIdUsuario() {
        return IdUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.IdUsuario = idUsuario;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        this.Apellido = apellido;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        this.Direccion = direccion;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String telefono) {
        this.Telefono = telefono;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public String getClave() {
        return Clave;
    }

    public void setClave(String clave) {
        this.Clave = clave;
    }

    public boolean getEstado() {
        return Estado;
    }

    public void setEstado(boolean estado) {
        this.Estado = estado;
    }

    public String getFechaRegistro() {
        return FechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.FechaRegistro = fechaRegistro;
    }
    public Rol getIdRol() {
        return IdRol;
    }

    public void setIdRol(Rol idRol) {
        this.IdRol = idRol;
    }
}
