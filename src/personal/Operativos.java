/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal;

/**
 *
 * @author chach
 */
public class Operativos {
    private Personal[] listaPersonas;
    private Administrativos[] listaAdministrativos;
    private int conteoPersonas;
    private int conteoAdministrativos;
    
    // Constructor
    public Operativos() {
        this.listaPersonas = new Personal[100]; 
        this.listaAdministrativos = new Administrativos[100];
        this.conteoPersonas = 0;
        this.conteoAdministrativos = 0;
    }
    
    // OPERACIONES CON PERSONAS
    
    /**
     * Agregar una persona a la lista
     */
    public void agregarPersona(Personal = Personal) {
        if (conteoPersonas < listaPersonas.length) {
            listaPersonas[conteoPersonas] = persona;
            conteoPersonas++;
            System.out.println("✓ Persona agregada correctamente");
        } else {
            System.out.println("❌ Lista de personas llena");
        }
    }
    
    /**
     * Obtener una persona por índice
     */
    public Personal obtenerPersonal(int indice) {
        if (indice >= 0 && indice < conteoPersonas) {
            return listaPersonas[indice];
        }
        System.out.println("❌ Índice inválido");
        return null;
    }
    
    /**
     * Eliminar una persona por índice
     */
    public void eliminarPersona(int indice) {
        if (indice >= 0 && indice < conteoPersonas) {
            // Desplazar elementos hacia la izquierda
            for (int i = indice; i < conteoPersonas - 1; i++) {
                listaPersonas[i] = listaPersonas[i + 1];
            }
            listaPersonas[conteoPersonas - 1] = null;
            conteoPersonas--;
            System.out.println("✓ Persona eliminada");
        } else {
            System.out.println("❌ Índice inválido");
        }
    }
    
    /**
     * Contar total de personas
     */
    public int contarPersonas() {
        return conteoPersonas;
    }
    
    /**
     * Listar todas las personas
     */
    public void listarPersonas() {
        if (conteoPersonas == 0) {
            System.out.println("❌ No hay personas registradas\n");
            return;
        }
        System.out.println("===== LISTA DE PERSONAS =====");
        for (int i = 0; i < conteoPersonas; i++) {
            System.out.println("--- Persona " + (i + 1) + " ---");
            listaPersonas[i].imprimir();
        }
    }
    
    // OPERACIONES CON ADMINISTRATIVOS
    
    /**
     * Agregar un administrativo
     */
    public void agregarAdministrativo(Administrativo admin) {
        if (conteoAdministrativos < listaAdministrativos.length) {
            listaAdministrativos[conteoAdministrativos] = admin;
            conteoAdministrativos++;
            // También agregamos a la lista general de personas
            agregarPersona(admin);
            System.out.println("✓ Administrativo agregado correctamente");
        } else {
            System.out.println("❌ Lista de administrativos llena");
        }
    }
    
    /**
     * Obtener un administrativo por índice
     */
    public Administrativos obtenerAdministrativos(int indice) {
        if (indice >= 0 && indice < conteoAdministrativos) {
            return listaAdministrativos[indice];
        }
        System.out.println("❌ Índice inválido");
        return null;
    }
    
    /**
     * Listar todos los administrativos
     */
    public void listarAdministrativos() {
        if (conteoAdministrativos == 0) {
            System.out.println("❌ No hay administrativos registrados\n");
            return;
        }
        System.out.println("===== LISTA DE ADMINISTRATIVOS =====");
        for (int i = 0; i < conteoAdministrativos; i++) {
            System.out.println("--- Administrativo " + (i + 1) + " ---");
            listaAdministrativos[i].imprimir();
        }
    }
    
    /**
     * Calcular nómina total de administrativos
     */
    public double calcularNominaTotal() {
        double total = 0;
        for (int i = 0; i < conteoAdministrativos; i++) {
            total += listaAdministrativos[i].getSalario();
        }
        return total;
    }
    
    /**
     * Contar administrativos por departamento
     */
    public int contarPorDepartamento(String departamento) {
        int contador = 0;
        for (int i = 0; i < conteoAdministrativos; i++) {
            if (listaAdministrativos[i].getDepartamento().equalsIgnoreCase(departamento)) {
                contador++;
            }
        }
        return contador;
    }
    
    /**
     * Buscar persona por cédula
     */
    public Persona buscarPorCedula(String cedula) {
        for (int i = 0; i < conteoPersonas; i++) {
            if (listaPersonas[i].getCedula().equals(cedula)) {
                return listaPersonas[i];
            }
        }
        System.out.println("❌ Persona no encontrada");
        return null;
    }
    
    /**
     * Mostrar estadísticas
     */
    public void mostrarEstadisticas() {
        System.out.println("\n===== ESTADÍSTICAS =====");
        System.out.println("Total de personas: " + contarPersonas());
        System.out.println("Total de administrativos: " + conteoAdministrativos);
        System.out.println("Nómina total: $" + calcularNominaTotal());
        System.out.println();
    }
}

