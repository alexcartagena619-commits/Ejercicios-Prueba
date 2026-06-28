/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal;

/**
 *
 * @author chach
 */
public class Main {
    public static void main(String[] args) {
        // Instancia del gestor
        GestionPersonal gestor = new GestionPersonal();
       
        // Personal común (sin roles específicos asignados para el cálculo)
        Personal p1 = new Personal("Becan", "Sandoval", "1005896749", "becan@email.com", "0987654321", 0, 0);
        
        // Administrativos: (..., totalHijos, hijosMenores, departamento, jornada)
        Administrativos a1 = new Administrativos("Carlos", "Sandoval", "1005236149", "carlos@email.com", "0958711236", 2, 1, "Recursos Humanos", "matutina"); 
        // Sueldo esperado: 850 (base) + 3.5 (jornada) + 40 (2 hijos) + 15 (1 menor) = 908.5
        
        Administrativos a2 = new Administrativos("Luis", "Ortiz", "1005237134", "luis@email.com", "0987456213", 0, 0, "Contabilidad", "vespertina");
        // Sueldo esperado: 850 + 3.5 = 853.5

        // Operativos: (..., totalHijos, hijosMenores, area)
        Operativos o1 = new Operativos("Javier", "Sandoval", "1005271845", "javier@email.com", "0985123674", 1, 1, "campo");
        // Sueldo esperado: 920 (base) + 10 (campo) + 20 (1 hijo) + 15 (1 menor) = 965.0
        
        // Agregar personal al gestor
        System.out.println("--- Agregando personas ---");
        gestor.agregarPersona(p1);
        gestor.agregarAdministrativo(a1);
        gestor.agregarAdministrativo(a2);
        gestor.agregarOperativo(o1);
        
        // Listar toda la organización
        gestor.listarPersonas();
        
        // Mostrar estadísticas de la nómina
        gestor.mostrarEstadisticas();
        
        // Contar por departamento
        System.out.println("--- Conteo por departamento ---");
        int conteoRH = gestor.contarPorDepartamento("Recursos Humanos");
        System.out.println("Personas en Recursos Humanos: " + conteoRH);
    }
}
