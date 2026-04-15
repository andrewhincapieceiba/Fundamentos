package com.practica.fundamentos.colecciones;

import java.util.*;

public class coleccion {
    public static void main(String[] args) {


        List<String> lista = new ArrayList<>();
        lista.add("Andrew");
        lista.add("Andrew");
        lista.add("Andrés");

        System.out.println("--- LISTA (ArrayList) ---");
        System.out.println("Permite duplicados y mantiene orden: " + lista);
        System.out.println("Elemento en la posición 1: " + lista.get(1));


        Set<String> conjunto = new HashSet<>();
        conjunto.add("Andrew");
        conjunto.add("Andrew");
        conjunto.add("Andrés");

        System.out.println("\n--- SET (HashSet) ---");
        System.out.println("No permite duplicados: " + conjunto);


        Map<Integer, String> mapa = new HashMap<>();
        mapa.put(101, "Andrew Hincapié");
        mapa.put(102, "Juan Pérez");
        mapa.put(101, "Andrew Actualizado");

        System.out.println("\n--- MAP (HashMap) ---");
        System.out.println("Diccionario de datos: " + mapa);
        System.out.println("Buscando al ID 101: " + mapa.get(101));
    }
}