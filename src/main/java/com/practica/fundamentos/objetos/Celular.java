package com.practica.fundamentos.objetos;

public class Celular {

    public String marca;
    public String modelo;
    public int bateria = 100;


    public void mostrarEstado() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Batería: " + bateria + "%");
    }
}