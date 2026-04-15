package com.practica.fundamentos.Herencia;

public class Moto extends Vehiculo {
    public int cilindraje;

    public void hacerPique() {
        System.out.println("La moto " + marca + " de " + cilindraje + "cc está haciendo un pique.");
    }
}