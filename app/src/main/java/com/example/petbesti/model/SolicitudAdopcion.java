package com.example.petbesti.model;

import java.io.Serializable;
import java.util.Date;

public class SolicitudAdopcion implements Serializable {
    private int IdAdopcion;
    private int IdUsuario;
    private Usuario Usuario;
    private int IdMascota;
    private Mascota Mascota;
    private int IdEstado;
    private EstadoAdopcion EstadoAdopcion;
    private Date FechaSolicitud;

    public SolicitudAdopcion() {

    }

    public SolicitudAdopcion(int IdAdopcion, int IdUsuario, Usuario Usuario, int IdMascota, Mascota Mascota, int IdEstado, EstadoAdopcion EstadoAdopcion, Date FechaSolicitud) {
        this.IdAdopcion = IdAdopcion;
        this.IdUsuario = IdUsuario;
        this.Usuario = Usuario;
        this.IdMascota = IdMascota;
        this.Mascota = Mascota;
        this.IdEstado = IdEstado;
        this.EstadoAdopcion = EstadoAdopcion;
        this.FechaSolicitud = FechaSolicitud;
    }

    public int getIdAdopcion() {
        return IdAdopcion;
    }

    public void setIdAdopcion(int IdAdopcion) {
        this.IdAdopcion = IdAdopcion;
    }

    public int getIdUsuario() {
        return IdUsuario;
    }

    public void setIdUsuario(int IdUsuario) {
        this.IdUsuario = IdUsuario;
    }

    public Usuario getUsuario() {
        return Usuario;
    }

    public void setUsuario(Usuario Usuario) {
        this.Usuario = Usuario;
    }

    public int getIdMascota() {
        return IdMascota;
    }

    public void setIdMascota(int IdMascota) {
        this.IdMascota = IdMascota;
    }

    public Mascota getMascota() {
        return Mascota;
    }

    public void setMascota(Mascota Mascota) {
        this.Mascota = Mascota;
    }

    public int getIdEstado() {
        return IdEstado;
    }

    public void setIdEstado(int IdEstado) {
        this.IdEstado = IdEstado;
    }

    public EstadoAdopcion getEstadoAdopcion() {
        return EstadoAdopcion;
    }

    public void setEstadoAdopcion(EstadoAdopcion EstadoAdopcion) {
        this.EstadoAdopcion = EstadoAdopcion;
    }

    public Date getFechaSolicitud() {
        return FechaSolicitud;
    }

    public void setFechaSolicitud(Date FechaSolicitud) {
        this.FechaSolicitud = FechaSolicitud;
    }

}
