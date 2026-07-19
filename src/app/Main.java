package app;

import data.GestorPersonas;
import model.Registrable;
import utils.LectorArchivos;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GestorPersonas gestor = new GestorPersonas();

        List<Registrable> personasCargadas = LectorArchivos.leerPersonas("src/personas.txt");
        gestor.agregarTodos(personasCargadas);
        System.out.println("Se cargaron " + personasCargadas.size() + " personas desde el archivo.\n");

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- SISTEMA LLANQUIHUE TOUR ---");
            System.out.println("1. Mostrar todas las personas");
            System.out.println("2. Mostrar solo clientes");
            System.out.println("3. Mostrar solo guías");
            System.out.println("4. Mostrar solo proveedores");
            System.out.println("5. Buscar por nombre");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = sc.nextLine();

            if (opcion.equals("1")) {
                gestor.mostrarTodos();
            } else if (opcion.equals("2")) {
                gestor.mostrarPorTipo("CLIENTE");
            } else if (opcion.equals("3")) {
                gestor.mostrarPorTipo("GUIA");
            } else if (opcion.equals("4")) {
                gestor.mostrarPorTipo("PROVEEDOR");
            } else if (opcion.equals("5")) {
                System.out.print("Ingrese el nombre a buscar: ");
                String nombre = sc.nextLine();
                gestor.buscarPorNombre(nombre);
            } else if (opcion.equals("6")) {
                continuar = false;
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }
}