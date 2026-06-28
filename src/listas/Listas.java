/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listas;

import java.util.ArrayList;

/**
 *
 * @author chach
 */
public class Listas {
    public static void main(String[] args) {
        System.out.println("=== LISTA DE LISTAS ===\n");

        // Crear una lista de listas de numeros
        ArrayList<ArrayList<Integer>> listaDeListas = new ArrayList<>();

        // Crear 3 listas internas
        ArrayList<Integer> lista1 = new ArrayList<>();
        lista1.add(1); lista1.add(2); lista1.add(3);

        ArrayList<Integer> lista2 = new ArrayList<>();
        lista2.add(4); lista2.add(5); lista2.add(6);

        ArrayList<Integer> lista3 = new ArrayList<>();
        lista3.add(7); lista3.add(8); lista3.add(9);

        // Agregar las listas a la lista principal
        listaDeListas.add(lista1);
        listaDeListas.add(lista2);
        listaDeListas.add(lista3);

        // Recorrer la lista de listas
        for (int i = 0; i < listaDeListas.size(); i++) {
            System.out.println("Lista " + (i + 1) + ":");
            ArrayList<Integer> listaInterna = listaDeListas.get(i);
            for (int j = 0; j < listaInterna.size(); j++) {
                System.out.println("  [" + j + "] = " + listaInterna.get(j));
            }
            System.out.println();
        }

        System.out.println("Total de listas internas: " + listaDeListas.size());
    }
}
