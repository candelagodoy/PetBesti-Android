package com.example.petbesti.model;

public class Resumen {
    private String nombre;
    private String apellido;
    private int idRol;
    private String rol;
    private int transitos;
    private int adopciones;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public int getIdRol(){
        return idRol;
    }

    public void setIdRol(int idRol){
        this.idRol = idRol;
    }


    public String getRol(){
        return rol;
    }

    public void setRol(String rol){
        this.rol = rol;
    }


    public int getTransitos(){
        return transitos;
    }

    public void setTransitos(int transitos){
        this.transitos = transitos;
    }

    public int getAdopciones(){
        return adopciones;
    }

    public void setAdopciones(int adopciones){
        this.adopciones = adopciones;
    }

}
