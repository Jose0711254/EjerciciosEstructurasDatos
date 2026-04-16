package ejercicio4;

import java.util.HashSet;
import java.util.ServiceConfigurationError;
import java.util.Set;

public class Estudiante {

    private final String nombre;
    private final Set<String> aprobadas;
    private final Set<String> pendientes;

    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.aprobadas = new HashSet<>();
        this.pendientes = new HashSet<>();
    }

    public void cursarAsignatura(String asignatura, boolean aprobada) {
        if (aprobadas.contains(asignatura)) {
            System.out.println("Ya has cursado esa asignatura. (" +  asignatura + ")");
        }
        if (aprobada) {
            pendientes.remove(asignatura);
            aprobadas.add(asignatura);
        }else{
            pendientes.add(asignatura);
        }
    }

    public void mostrarEstudiante() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Aprobadas: " + this.aprobadas);
        System.out.println("Pendientes: " + this.pendientes);
    }

    public Set<String> getSuspensas() {
        return pendientes;
    }
    public Set<String> getAprobadas() {
        return aprobadas;
    }

    public Set<String> todas(){
        Set<String> todas = new HashSet<>();
        todas.addAll(pendientes);
        return todas;
    }
}
