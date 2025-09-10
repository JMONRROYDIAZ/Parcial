package Modelo;

public class Administrador extends Usuario {
    public Administrador(String id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Administrador: " + getNombre() + " | Correo: " + getCorreo());
    }
}
