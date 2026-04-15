package com.practica.fundamentos.excepciones;

public class EjemploExcepciones {
    public static void main(String[] args) {

        System.out.println("--- Calculadora de Divisiones Segura ---");


        int dividendo = 100;
        int divisor = 0;

        try {
            System.out.println("Intentando dividir: " + dividendo + " entre " + divisor);


            int cociente = dividendo / divisor;

            System.out.println("El resultado (cociente) es: " + cociente);

        } catch (ArithmeticException errorAritmetico) {

            System.err.println("¡error !");
            System.err.println("Razón: " + errorAritmetico.getMessage());
            System.out.println(" divisor no puede ser 0");
        }

        System.out.println("--- fin ---");
    }
}