package com.example.petbesti.model;

public class EstadoMascota {
    private int IdEstado;
    private String NombreEstado;

    public EstadoMascota() {
    }

    public EstadoMascota(int idEstado, String nombreEstado) {
        this.IdEstado = idEstado;
        this.NombreEstado = nombreEstado;
    }

    public int getIdEstado() {
        return IdEstado;
    }

    public void setIdEstado(int idEstado) {
        this.IdEstado = idEstado;
    }

    public String getNombreEstado() {
        return NombreEstado;
    }

    public void setNombreEstado(String nombreEstado) {
        this.NombreEstado = nombreEstado;
    }

}
