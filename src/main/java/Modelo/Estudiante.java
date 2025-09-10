package Modelo;

public class Estudiante extends Usuario {
    public Estudiante(String id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Estudiante: " + getNombre() + " | Correo: " + getCorreo());
    }
}
