package com.example.mi_base_app;

public class Personita {
    String nombre;
    public Personita() {

    }
    public Personita(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    @Override
    public String toString() {
        return nombre;
    }
}
