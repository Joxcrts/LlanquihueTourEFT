package model;

public class Persona implements Registrable {

    private String nombre;
    private String apellido;
    private Rut rut;
    private Direccion direccion;

    public Persona(String nombre, String apellido, Rut rut, Direccion direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " | RUT: " + rut + " | Dirección: " + direccion;
    }
    @Override
    public void registrar() {
        System.out.println("Persona registrada: " + nombre + " " + apellido);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(toString());
    }

}