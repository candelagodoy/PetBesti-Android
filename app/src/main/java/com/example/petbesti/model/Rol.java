package com.example.petbesti.model;

public class Rol {
    private int IdRol;
    private String TipoRol;

    public Rol() {
    }

    public Rol(int idRol, String tipoRol) {
        this.IdRol = idRol;
        this.TipoRol = tipoRol;
    }

    public int getIdRol() {
        return IdRol;
    }

    public void setIdRol(int idRol) {
        this.IdRol = idRol;
    }

    public String getTipoRol() {
        return TipoRol;
    }

    public void setTipoRol(String tipoRol) {
        this.TipoRol = tipoRol;
    }
}
