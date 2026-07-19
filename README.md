# LlanquihueTourApp – Evaluación Final Transversal

Prototipo de sistema modular en Java para la agencia de turismo Llanquihue Tour, desarrollado para el curso Desarrollo Orientado a Objetos I (PRY2202).

## Descripción general

El sistema permite gestionar las personas vinculadas a la agencia (clientes, guías turísticos y proveedores) a partir de datos cargados desde un archivo de texto. Aplica encapsulamiento, composición, herencia, polimorfismo, interfaces, colecciones y manejo de excepciones personalizadas.

## Estructura del proyecto

- **model**: clases del dominio (`Persona`, `Cliente`, `GuiaTuristico`, `Proveedor`, `Rut`, `Direccion`) y la interfaz `Registrable`.
- **utils**: `LectorArchivos` (lectura del archivo de datos) y `RutInvalidoException` (excepción personalizada).
- **data**: `GestorPersonas`, que administra la colección de entidades.
- **app**: `Main`, con el menú principal del sistema.

## Clases principales

- **Registrable** (interfaz): declara `registrar()` y `mostrarDatos()`.
- **Persona**: clase base con nombre, apellido y composición con `Rut` y `Direccion`. Implementa `Registrable` e incluye sobrecarga de constructores.
- **Cliente, GuiaTuristico, Proveedor**: heredan de `Persona` y sobrescriben `toString()` y `registrar()` con `@Override`.
- **Rut**: valida el número mediante la excepción `RutInvalidoException`.
- **Direccion**: representa calle, número y comuna.
- **LectorArchivos**: lee `personas.txt` y convierte cada línea en el objeto correspondiente.
- **GestorPersonas**: gestiona un `List<Registrable>` con operaciones de agregar, mostrar, filtrar por tipo (usando `instanceof`) y buscar por nombre.

## Cómo clonar y ejecutar

1. Clonar el repositorio:
   `git clone <URL_DEL_REPOSITORIO>`
2. Abrir el proyecto en IntelliJ IDEA.
3. Verificar que el archivo `personas.txt` esté dentro de la carpeta `src`.
4. Ejecutar la clase `Main` del paquete `app`.
5. Usar el menú por consola:
    - `1`: Mostrar todas las personas
    - `2`: Mostrar solo clientes
    - `3`: Mostrar solo guías
    - `4`: Mostrar solo proveedores
    - `5`: Buscar por nombre
    - `6`: Salir
   