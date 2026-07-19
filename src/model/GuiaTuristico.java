package model;

public class GuiaTuristico extends Persona {
    private String idioma;

    public GuiaTuristico(String nombre, String apellido, Rut rut, Direccion direccion, String idioma) {
        super(nombre, apellido, rut, direccion);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "[GUÍA] " + super.toString() + " | Idioma: " + idioma;
    }
    @Override
    public void registrar() {
        System.out.println("Guía registrado: " + getNombre() + " " + getApellido());
    }
}
