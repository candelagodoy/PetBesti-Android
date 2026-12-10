package com.example.petbesti.model;

import java.io.Serializable;

public class EstadoAdopcion implements Serializable {
    private int IdEstado;
    private String NombreEstado;

    public EstadoAdopcion() {
    }

    public EstadoAdopcion(int IdEstado, String NombreEstado) {
        this.IdEstado = IdEstado;
        this.NombreEstado = NombreEstado;
    }

    public int getIdEstado() {
        return IdEstado;
    }

    public void setIdEstado(int IdEstado) {
        this.IdEstado = IdEstado;
    }

    public String getNombreEstado() {
        return NombreEstado;
    }

    public void setNombreEstado(String NombreEstado) {
        this.NombreEstado = NombreEstado;
    }

}
