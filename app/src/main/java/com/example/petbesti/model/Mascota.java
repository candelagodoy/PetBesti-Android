package com.example.petbesti.model;

import java.io.Serializable;

public class Mascota implements Serializable {
    private int idMascota;
    private int idUsuario;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String unidadEdad;
    private String tamanio;
    private String foto;
    private String fechaPublicacion;
    private int idEstado;
    private EstadoMascota estado;
    private String nombreEstado;
    private String descripcion;

    public Mascota() {
    }

    public Mascota(int idMascota, int idUsuario, String nombre, String especie, String raza, int edad, String unidadEdad, String tamanio, String foto, String fechaPublicacion, int idEstado, EstadoMascota estado, String nombreEstado, String descripcion){
        this.idMascota = idMascota;
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.unidadEdad = unidadEdad;
        this.tamanio = tamanio;
        this.foto = foto;
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getUnidadEdad() {
        return unidadEdad;
    }

    public void setUnidadEdad(String unidadEdad) {
        this.unidadEdad = unidadEdad;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }

    public EstadoMascota getEstado() {
        return estado;
    }

    public void setEstado(EstadoMascota estado) {
        this.estado = estado;
    }

    public String getEstadoMascota() {
        return nombreEstado;
    }

    public void setEstadoMascota(String nombreEstado) {
        this.nombreEstado = nombreEstado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
