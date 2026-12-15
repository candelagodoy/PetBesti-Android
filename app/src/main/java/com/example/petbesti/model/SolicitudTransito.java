package com.example.petbesti.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class SolicitudTransito implements Serializable {
    private int idTransito;
    private int idUsuario;
    private Usuario usuario;
    private int idMascota;
    private Mascota mascota;
    private int idEstado;
    @SerializedName("estado")
    private EstadoTransito estadoTransito;
    private String fechaInicio;
    private String fechaFin;

    public SolicitudTransito() {
    }

    public SolicitudTransito (int idTransito, int idUsuario, Usuario usuario, int idMascota, Mascota mascota, int idEstado, EstadoTransito estadoTransito, String fechaInicio, String fechaFin) {
        this.idTransito = idTransito;
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.idMascota = idMascota;
        this.mascota = mascota;
        this.idEstado = idEstado;
        this.estadoTransito = estadoTransito;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;

    }

    public int getIdTransito() {
        return idTransito;

    }

    public void setIdTransito(int idTransito) {
        this.idTransito = idTransito;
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

    public EstadoTransito getEstadoTransito() {
        return estadoTransito;
    }

    public void setEstadoTransito(EstadoTransito estadoTransito) {
        this.estadoTransito = estadoTransito;
    }
    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

}
