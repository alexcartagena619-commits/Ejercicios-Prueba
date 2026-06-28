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
class Vehiculo {
    private String placa;
    private String marca;

    public Vehiculo() {
    }

    public Vehiculo(String placa, String marca) {
        this.placa = placa;
        this.marca = marca;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public void imprimir() {
        System.out.println("Vehiculo - Placa: " + placa + ", Marca: " + marca);
    }
}

class Carro extends Vehiculo {
    private int numPuertas;

    public Carro() {
    }

    public Carro(String placa, String marca, int numPuertas) {
        super(placa, marca);
        this.numPuertas = numPuertas;
    }

    public int getNumPuertas() { return numPuertas; }
    public void setNumPuertas(int numPuertas) { this.numPuertas = numPuertas; }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Carro - Puertas: " + numPuertas);
    }
}

public class listaCarro {
    public static void main(String[] args) {
        System.out.println("=== COMPROBACION: Lista de Carro (SubClase) ===");
        System.out.println();

        // En una listaCarro de tipo Carro(SubClase)
        // es posible almacenar un objeto tipo Vehiculo?
        // RESPUESTA: NO, una subclase no puede almacenar un objeto de la superclase

        ArrayList<Carro> listaCarro = new ArrayList<>();
        listaCarro.add(new Carro("ABC-123", "Toyota", 4));
        listaCarro.add(new Carro("XYZ-789", "Honda", 2));
        // listaCarro.add(new Vehiculo("DEF-456", "Chevrolet"));
        // La linea anterior NO compila porque Vehiculo es superclase de Carro

        System.out.println("Lista de Carros:");
        for (int i = 0; i < listaCarro.size(); i++) {
            listaCarro.get(i).imprimir();
        }

        System.out.println();
        System.out.println("CONCLUSION: En una lista de tipo Carro (SubClase)");
        System.out.println("NO se puede almacenar un objeto de tipo Vehiculo (SuperClase).");
        System.out.println("Solo al reves: lista de Vehiculo SI acepta Carro.");
    }
}
