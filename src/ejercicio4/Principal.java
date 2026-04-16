package ejercicio4;


import java.util.Random;
import java.util.Set;

public class Principal {
    public static void main(String[] args) {
        String [] nombreAsignaturas = {"Lengua", "Mates", "Física", "Química", "Música"};
        Random aleatorio = new Random();

        Estudiante estudiante1 = new Estudiante("John");
        Estudiante estudiante2 = new Estudiante("Wick");

        for (String asig : nombreAsignaturas) {
            estudiante1.cursarAsignatura(asig, aleatorio.nextBoolean());
            estudiante2.cursarAsignatura(asig, aleatorio.nextBoolean());
        }

        estudiante1.mostrarEstudiante();
        estudiante2.mostrarEstudiante();

        Set<String> suspensasJohn = estudiante1.getSuspensas();

        if (!suspensasJohn.isEmpty()) {
            String asignaturaAprobar = suspensasJohn.iterator().next();
            System.out.println("Asignatura aprobada a John: " + asignaturaAprobar);

            estudiante1.cursarAsignatura(asignaturaAprobar, true);

            System.out.println("Nuevas aprobadas de John: " + estudiante1.getAprobadas());
        }else {
            System.out.println("John no tiene ninguna asignatura pendiente.");
        }
    }
}
