package data;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class GestorPersonas {

    private List<Registrable> personas;

    public GestorPersonas() {
        personas = new ArrayList<>();
    }

    public void agregar(Registrable r) {
        personas.add(r);
    }

    public void agregarTodos(List<Registrable> lista) {
        personas.addAll(lista);
    }
    public void mostrarTodos() {
        for (Registrable r : personas) {
            r.mostrarDatos();
        }
    }

    public void mostrarPorTipo(String tipo) {
        for (Registrable r : personas) {
            if (tipo.equals("CLIENTE") && r instanceof Cliente) {
                r.mostrarDatos();
            } else if (tipo.equals("GUIA") && r instanceof GuiaTuristico) {
                r.mostrarDatos();
            } else if (tipo.equals("PROVEEDOR") && r instanceof Proveedor) {
                r.mostrarDatos();
            }
        }
    }
    public void buscarPorNombre(String nombre) {
        boolean encontrado = false;
        for (Registrable r : personas) {
            if (r instanceof Persona) {
                Persona p = (Persona) r;
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    p.mostrarDatos();
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ninguna persona con ese nombre.");
        }
    }
}