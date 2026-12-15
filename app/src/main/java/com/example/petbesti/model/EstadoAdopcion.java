package com.example.petbesti.model;

import java.io.Serializable;

public class EstadoAdopcion implements Serializable {
    private int idEstado;
    private String nombreEstado;

    public EstadoAdopcion() {
    }

    public EstadoAdopcion(int IdEstado, String NombreEstado) {
        this.idEstado = IdEstado;
        this.nombreEstado = NombreEstado;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int IdEstado) {
        this.idEstado = IdEstado;
    }

    public String getNombreEstado() {
        return nombreEstado;
    }

    public void setNombreEstado(String NombreEstado) {
        this.nombreEstado = NombreEstado;
    }

}
