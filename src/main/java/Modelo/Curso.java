package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String codigo;
    private String nombre;
    private Docente docente;
    private List<Estudiante> inscritos;
    private int cupoMaximo;

    public Curso(String codigo, String nombre, Docente docente, int cupoMaximo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.docente = docente;
        this.cupoMaximo = cupoMaximo;
        this.inscritos = new ArrayList<>();
    }

    public void inscribirEstudiante(Estudiante e) {
        if (inscritos.size() < cupoMaximo) {
            inscritos.add(e);
            System.out.println("Estudiante " + e.getNombre() + " inscrito en " + nombre);
        } else {
            System.out.println("No hay cupos disponibles en el curso " + nombre);
        }
    }

    public void mostrarCurso() {
        System.out.println("\nCurso: " + nombre + " | Código: " + codigo);
        docente.mostrarInformacion();
        System.out.println("Inscritos:");
        for (Estudiante e : inscritos) {
            e.mostrarInformacion();
        }
    }
}

