package Modelo;

import java.util.List;
import java.util.ArrayList;

public class PeriodoAcademico {
    private String id;
    private String nombre;
    private boolean activo;
    private List<Curso> cursos;

    public PeriodoAcademico(String id, String nombre, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
        this.cursos = new ArrayList<>();
    }

    public void agregarCurso(Curso c) {
        cursos.add(c);
    }

    public void mostrarPeriodo() {
        System.out.println("\nPeríodo Académico: " + nombre + " (Activo: " + activo + ")");
        for (Curso c : cursos) {
            c.mostrarCurso();
        }
    }

    public boolean isActivo() { return activo; }
}
