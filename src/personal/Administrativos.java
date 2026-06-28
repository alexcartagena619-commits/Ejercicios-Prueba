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
    private String departamento;
    private String jornada;
    
    public Administrativos() {
        super();
    }
    
    public Administrativos(String nombre, String apellido, String cedula, String correo, String telefono, int totalHijos, int hijosMenoresEdad, String departamento, String jornada) {
        super(nombre, apellido, cedula, correo, telefono, totalHijos, hijosMenoresEdad);
        this.departamento = departamento;
        this.jornada = jornada;
    }
    
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getJornada() { return jornada; }
    public void setJornada(String jornada) { this.jornada = jornada; }
    
    // Lógica del cálculo de sueldo
    public double calcularSueldo() {
        double sueldo = 850.0;
        
        if (jornada.equalsIgnoreCase("matutina") || jornada.equalsIgnoreCase("vespertina")) {
            sueldo += 3.5; 
        }
        
        // Bonificaciones por hijos
        sueldo += (getTotalHijos() * 20);
        sueldo += (getHijosMenoresEdad() * 15);
        
        return sueldo;
    }
  
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println(" ADMINISTRATIVO ");
        System.out.println("Departamento: " + departamento);
        System.out.println("Jornada: " + jornada);
        System.out.println("Sueldo a recibir: $" + calcularSueldo());
        System.out.println();
    }
}