package Controlador;

import Modelo.Estudiante;
import Modelo.Docente;
import Modelo.Administrador;
import Modelo.Curso;
import Modelo.PeriodoAcademico;

public class Controlador {
    public static void main(String[] args) {
        // Crear usuarios
        Estudiante e1 = new Estudiante("E001", "Ana Pérez", "ana@unipro.edu");
        Estudiante e2 = new Estudiante("E002", "Luis Gómez", "luis@unipro.edu");
        Docente d1 = new Docente("D001", "Carlos Ruiz", "carlos@unipro.edu");
        Administrador admin = new Administrador("A001", "Marta López", "marta@unipro.edu");

        // Crear período
        PeriodoAcademico p1 = new PeriodoAcademico("2025-1", "Primer Semestre 2025", true);

        // Crear curso
        Curso c1 = new Curso("MAT101", "Matemáticas I", d1, 2);
        p1.agregarCurso(c1);

        // Inscribir estudiantes
        if (p1.isActivo()) {
            c1.inscribirEstudiante(e1);
            c1.inscribirEstudiante(e2);
        }

        // Mostrar información
        e1.mostrarInformacion();
        d1.mostrarInformacion();
        admin.mostrarInformacion();
        p1.mostrarPeriodo();
    }
}
