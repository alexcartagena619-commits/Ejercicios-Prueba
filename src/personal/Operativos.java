/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal;

/**
 *
 * @author chach
 */
public class Operativos extends Personal {
    private String area; // "campo" o "papeleo"

    public Operativos() {
        super();
    }

    public Operativos(String nombre, String apellido, String cedula, String correo, String telefono, int totalHijos, int hijosMenoresEdad, String area) {
        super(nombre, apellido, cedula, correo, telefono, totalHijos, hijosMenoresEdad);
        this.area = area;
    }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public double calcularSueldo() {
        double sueldo = 920.0;

        if (area.equalsIgnoreCase("campo")) {
            sueldo += 10;
        } else if (area.equalsIgnoreCase("papeleo")) {
            sueldo += 5;
        }

        sueldo += (getTotalHijos() * 20);
        sueldo += (getHijosMenoresEdad() * 15);

        return sueldo;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("=== OPERATIVO ===");
        System.out.println("Área: " + area);
        System.out.println("Sueldo a recibir: $" + calcularSueldo());
        System.out.println();
    }
}