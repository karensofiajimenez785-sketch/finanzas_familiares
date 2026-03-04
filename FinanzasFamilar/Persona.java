package FinanzasFamilar;

public class Persona {
    private String nombre;
    private String rol;

    public Persona(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRol() {
        return rol;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " - Rol: " + rol;
    }

}
