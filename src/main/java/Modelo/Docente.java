package Modelo;

public class Docente extends Usuario {
    public Docente(String id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Docente: " + getNombre() + " | Correo: " + getCorreo());
    }
}