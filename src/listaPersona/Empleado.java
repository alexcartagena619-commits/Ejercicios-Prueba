/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listaPersona;

/**
 *
 * @author chach
 */
public class Empleado extends Persona {
    private String cargo;
    private double sueldo;

    public Empleado() {
    }

    public Empleado(int id, String nombre, String apellido, String cargo, double sueldo) {
        super(id, nombre, apellido);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Cargo: " + cargo);
        System.out.println("Sueldo: $" + sueldo);
    }
}
