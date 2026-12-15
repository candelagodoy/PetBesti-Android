package com.example.petbesti.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class SolicitudAdopcion implements Serializable {
    private int idAdopcion;
    private int idUsuario;
    private Usuario usuario;
    private int idMascota;
    private Mascota mascota;
    private int idEstado;

    @SerializedName("estado")
    private EstadoAdopcion estadoAdopcion;
    private String fechaSolicitud;

    public SolicitudAdopcion() {

    }

    public SolicitudAdopcion(int idAdopcion, int idUsuario, Usuario usuario, int idMascota, Mascota mascota, int idEstado, EstadoAdopcion estadoAdopcion, String fechaSolicitud) {
        this.idAdopcion = idAdopcion;
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.idMascota = idMascota;
        this.mascota = mascota;
        this.idEstado = idEstado;
        this.estadoAdopcion = estadoAdopcion;
        this.fechaSolicitud = fechaSolicitud;
    }

    public int getIdAdopcion() {
        return idAdopcion;
    }

    public void setIdAdopcion(int idAdopcion) {
        this.idAdopcion = idAdopcion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }

    public EstadoAdopcion getEstadoAdopcion() {
        return estadoAdopcion;
    }

    public void setEstadoAdopcion(EstadoAdopcion estadoAdopcion) {
        this.estadoAdopcion = estadoAdopcion;
    }

    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(String fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }




}
