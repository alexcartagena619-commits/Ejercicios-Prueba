/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listaPersona;

import java.util.ArrayList;

/**
 *
 * @author chach
 */
public class MainListaPersona {
    public static void main(String[] args) {
        System.out.println("=== COMPROBACION: Lista de Persona (SuperClase) ===\n");

        // 2a) En una listaPersona de tipo Persona (SuperClase)
        //     es posible almacenar un objeto de tipo Empleado
        // RESPUESTA: SI, porque Empleado hereda de Persona

        ArrayList<Persona> listaPersona = new ArrayList<>();

        listaPersona.add(new Persona(1, "Carlos", "Perez"));
        listaPersona.add(new Empleado(2, "Ana", "Lopez", "Cajera", 850.0));
        listaPersona.add(new Empleado(3, "Luis", "Mora", "Supervisor", 1200.0));

        System.out.println("Lista de Personas (con Empleados incluidos):");
        for (int i = 0; i < listaPersona.size(); i++) {
            listaPersona.get(i).imprimir();
            System.out.println();
        }

        System.out.println("CONCLUSION: En una lista de tipo Persona (SuperClase)");
        System.out.println("SI se puede almacenar un objeto de tipo Empleado (SubClase).");
        System.out.println("Esto se llama POLIMORFISMO.\n");

        // 3) Lista de listas
        System.out.println("=== LISTA DE LISTAS ===\n");
        ArrayList<ArrayList<Persona>> listaDeListas = new ArrayList<>();

        ArrayList<Persona> grupo1 = new ArrayList<>();
        grupo1.add(new Persona(4, "Maria", "Gomez"));
        grupo1.add(new Persona(5, "Jose", "Vega"));

        ArrayList<Persona> grupo2 = new ArrayList<>();
        grupo2.add(new Empleado(6, "Sofia", "Rios", "Vendedora", 950.0));

        listaDeListas.add(grupo1);
        listaDeListas.add(grupo2);

        System.out.println("Recorriendo lista de listas:");
        for (int i = 0; i < listaDeListas.size(); i++) {
            System.out.println("Grupo " + (i + 1) + ":");
            ArrayList<Persona> grupo = listaDeListas.get(i);
            for (int j = 0; j < grupo.size(); j++) {
                grupo.get(j).imprimir();
            }
            System.out.println();
        }
    }
}
