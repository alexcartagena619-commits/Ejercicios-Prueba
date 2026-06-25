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
        // Operativos
        Operativos operativos = new Operativos();
       
        
        // Personal
        Personal p1 = new Personal("Becan", "Sandoval", "1005896749", "becan@email.com", "0987654321");
        Personal p2 = new Personal("David", "Pupiales", "1005742364", "david@email.com", "0912345678");
        
        // Administrativos
        Administrativos a1 = new Administrativos("Carlos", "Sandoval", "1005236149", "carlos@email.com", "0958711236", "Recursos Humanos", 920);
        
        Administrativos a2 = new Administrativos("Luis", "Ortiz", "1005237134", "luis@email.com", "0987456213", "Contabilidad", 900);
        
        Administrativos a3 = new Administrativos("Javier", "Sandoval", "1005271845", "javier@email.com", "0985123674", "Recursos Humanos", 935);
        
        // Agregar personal
        System.out.println("--- Agregando personas ---");
        operativos.getClass Personal = (p1);
        operativos.agregarPersonal(p2);
        operativos.agregarAdministrativos(a1);
        operativos.agregarAdministrativos(a2);
        operativos.agregarAdministrativos(a3);
        
        // Listar personal
        Operativos.listarPersonal();
        
        // Listar administrativos
        Operativos.listarAdministrativos();
        
        // Mostrar estadísticas
        Operativos.mostrarEstadisticas();
        
        // Buscar por cédula
        System.out.println("--- Buscando persona con cédula 1111111111 ---");
        Personal encontrada = operativos.buscarPorCedula("1111111111");
        if (encontrada != null) {
            encontrada.imprimir();
        }
        
        // Contar por departamento
        System.out.println("--- Conteo por departamento ---");
        int conteoRH = Operativos.contarPorDepartamento("Recursos Humanos");
        System.out.println("Personas en Recursos Humanos: " + conteoRH);
        System.out.println("Nómina total de administrativos: $" + Operativos.calcularNominaTotal());
        System.out.println();
    }
}

