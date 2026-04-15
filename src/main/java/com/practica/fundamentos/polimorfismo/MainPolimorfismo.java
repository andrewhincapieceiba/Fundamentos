package com.practica.fundamentos.polimorfismo;

public class MainPolimorfismo {
    public static void main(String[] args) {

        Animal miMascota;


        miMascota = new Perro();
        miMascota.hacerSonido();


        miMascota = new Gato();
        miMascota.hacerSonido();
    }
}