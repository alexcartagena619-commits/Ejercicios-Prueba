/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal;

/**
 *
 * @author chach
 */
public class GestionPersonal {
    private Personal[] listaPersonas;
    private Administrativos[] listaAdministrativos;
    private Operativos[] listaOperativos;
    private int conteoPersonas;
    private int conteoAdministrativos;
    private int conteoOperativos;

    public GestionPersonal() {
        this.listaPersonas = new Personal[100]; 
        this.listaAdministrativos = new Administrativos[100];
        this.listaOperativos = new Operativos[100];
        this.conteoPersonas = 0;
        this.conteoAdministrativos = 0;
        this.conteoOperativos = 0;
    }
    
    public void agregarPersona(Personal persona) {
        if (conteoPersonas < listaPersonas.length) {
            listaPersonas[conteoPersonas] = persona;
            conteoPersonas++;
            System.out.println("✓ Persona agregada correctamente");
        } else {
            System.out.println("❌ Lista de personas llena");
        }
    }
    
    public void agregarAdministrativo(Administrativos admin) {
        if (conteoAdministrativos < listaAdministrativos.length) {
            listaAdministrativos[conteoAdministrativos] = admin;
            conteoAdministrativos++;
            agregarPersona(admin);
        } else {
            System.out.println("❌ Lista de administrativos llena");
        }
    }

    public void agregarOperativo(Operativos op) {
        if (conteoOperativos < listaOperativos.length) {
            listaOperativos[conteoOperativos] = op;
            conteoOperativos++;
            agregarPersona(op);
        } else {
            System.out.println("❌ Lista de operativos llena");
        }
    }
    
    public void listarPersonas() {
        if (conteoPersonas == 0) {
            System.out.println("❌ No hay personas registradas\n");
            return;
        }
        System.out.println("\n===== LISTA DE PERSONAL =====");
        for (int i = 0; i < conteoPersonas; i++) {
            listaPersonas[i].imprimir();
        }
    }
    
    public double calcularNominaTotal() {
        double total = 0;
        for (int i = 0; i < conteoAdministrativos; i++) {
            total += listaAdministrativos[i].calcularSueldo();
        }
        for (int i = 0; i < conteoOperativos; i++) {
            total += listaOperativos[i].calcularSueldo();
        }
        return total;
    }
    
    public int contarPorDepartamento(String departamento) {
        int contador = 0;
        for (int i = 0; i < conteoAdministrativos; i++) {
            if (listaAdministrativos[i].getDepartamento().equalsIgnoreCase(departamento)) {
                contador++;
            }
        }
        return contador;
    }
    
    public void mostrarEstadisticas() {
        System.out.println("\n===== ESTADÍSTICAS =====");
        System.out.println("Total de personas: " + conteoPersonas);
        System.out.println("Total de administrativos: " + conteoAdministrativos);
        System.out.println("Total de operativos: " + conteoOperativos);
        System.out.println("Nómina total a pagar: $" + calcularNominaTotal());
        System.out.println();
    }
}
