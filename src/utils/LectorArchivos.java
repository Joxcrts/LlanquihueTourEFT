package utils;

import model.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorArchivos {

    public static List<Registrable> leerPersonas(String rutaArchivo) {
        List<Registrable> personas = new ArrayList<>();

        try {
            BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));
            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(";");

                Rut rut = new Rut(partes[3], partes[4]);
                Direccion direccion = new Direccion(partes[5], partes[6], partes[7]);

                if (partes[0].equals("CLIENTE")) {
                    personas.add(new Cliente(partes[1], partes[2], rut, direccion, partes[8]));
                } else if (partes[0].equals("GUIA")) {
                    personas.add(new GuiaTuristico(partes[1], partes[2], rut, direccion, partes[8]));
                } else if (partes[0].equals("PROVEEDOR")) {
                    personas.add(new Proveedor(partes[1], partes[2], rut, direccion, partes[8]));
                }
            }
            lector.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        } catch (RutInvalidoException e) {
            System.out.println("RUT inválido en el archivo: " + e.getMessage());
        }

        return personas;
    }
}