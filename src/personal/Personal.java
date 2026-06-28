/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal;

/**
 *
 * @author chach
 */
public class Personal {
    private String nombre;
    private String apellido;
    private String cedula;
    private String correo;
    private String telefono;
    private int totalHijos;
    private int hijosMenoresEdad;
    
    public Personal() {
    }
    
    public Personal(String nombre, String apellido, String cedula, String correo, String telefono, int totalHijos, int hijosMenoresEdad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.correo = correo;
        this.telefono = telefono;
        this.totalHijos = totalHijos;
        this.hijosMenoresEdad = hijosMenoresEdad;
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public int getTotalHijos() { return totalHijos; }
    public void setTotalHijos(int totalHijos) { this.totalHijos = totalHijos; }

    public int getHijosMenoresEdad() { return hijosMenoresEdad; }
    public void setHijosMenoresEdad(int hijosMenoresEdad) { this.hijosMenoresEdad = hijosMenoresEdad; }
    
    
    
    public void imprimir() {
        System.out.println(" PERSONA ");
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Cédula: " + cedula);
        System.out.println("Hijos totales: " + totalHijos + " (Menores de edad: " + hijosMenoresEdad + ")");
    }
}