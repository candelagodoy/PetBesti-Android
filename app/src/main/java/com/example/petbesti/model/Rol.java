package com.example.petbesti.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Rol implements Serializable {

    @SerializedName("idRol")
    private int idRol;

    @SerializedName("tipoRol")
    private String tipoRol;

    public Rol() {}

    public Rol(int idRol, String tipoRol) {
        this.idRol = idRol;
        this.tipoRol = tipoRol;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getTipoRol() {
        return tipoRol;
    }

    public void setTipoRol(String tipoRol) {
        this.tipoRol = tipoRol;
    }
}
