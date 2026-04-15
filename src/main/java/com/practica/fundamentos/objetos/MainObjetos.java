package com.practica.fundamentos.objetos;

public class MainObjetos {
    public static void main(String[] args) {

        Celular miTelefono = new Celular();

        miTelefono.marca = "Apple";
        miTelefono.modelo = "iPhone 15";


        miTelefono.mostrarEstado();

        Celular tuTelefono = new Celular();
        tuTelefono.marca = "Samsung";
        tuTelefono.modelo = "S24";
        tuTelefono.mostrarEstado();
    }
}