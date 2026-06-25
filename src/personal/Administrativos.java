/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal;

/**
 *
 * @author chach
 */
public class Administrativos extends Personal {
    // Atributos específicos
    private String departamento;
    private double salario;
    
    // Constructor vacío
    public Administrativos() {
        super();
    }
    
    // Constructor con parámetros
    public Administrativos(String nombre, String apellido, String cedula, String correo, String telefono, String departamento, double salario) {
        super(nombre, apellido, cedula, correo, telefono);
        this.departamento = departamento;
        this.salario = salario;
    }
    
    // Getters y Setters
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
  
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("=== ADMINISTRATIVO ===");
        System.out.println("Departamento: " + departamento);
        System.out.println("Salario: $" + salario);
        System.out.println();
    }
}

