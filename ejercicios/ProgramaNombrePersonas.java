/*Ejercicio: Gestión de una lista de nombres de personas
Desarrolla un programa en Java que lea los nombres de las personas almacenados en un fichero de texto y los guarde en una colección ArrayList<String>.

Una vez cargados los datos, el programa mostrará un menú que permita realizar las siguientes operaciones:
1. Contar personas: mostrar el número total de nombres almacenados en la lista.
2. Seleccionar una persona aleatoria: obtener y mostrar aleatoriamente uno de los nombres de la lista.
3. Buscar una persona: solicitar un nombre al usuario y comprobar si se encuentra en la lista, sin distinguir entre mayúsculas y minúsculas.
4. Salir: finalizar la ejecución del programa.
El programa deberá organizar las operaciones mediante métodos independientes y utilizar un menú que permita repetir las consultas hasta que el usuario decida finalizar.

Condición: los nombres se introducirán a través de la entrada estándar, utilizando la redirección de entrada desde un fichero (java ProgramaNombrePersonas < fichero.txt).*/

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ThreadLocalRandom;

public class ProgramaNombrePersonas {

    // Método para mostrar el número de personas
    public static void mostrarNumeroPersonas(List<String> personas) {
    	//código
    }

    // Método para obtener una persona aleatoria
    public static void mostrarPersonaAleatoria(List<String> personas) {
	//código, hay que comprobar previamente que la lista no está vacía
    }

    // Método para comprobar si existe un nombre
    public static boolean existeNombre(List<String> personas, String nombre) {
	//código
    }

    // Método principal
    public static void main(String[] args) throws Exception {

        // Crear la lista
        List<String> personas = //código

        // Leer los nombres desde la entrada estándar
        Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8);

        while (entrada.hasNextLine()) {
            String nombre = entrada.nextLine().trim();

            if (!nombre.isEmpty()) {
                personas.add(nombre);
            }
        }

        System.out.println("Fichero leído correctamente.");

        // Abrir el terminal para interactuar con el usuario
        Scanner teclado = new Scanner(
            new FileInputStream("/dev/tty"), StandardCharsets.UTF_8
        );

        // Definir el menú utilizando un Text Block
        String menu = """
                
                ========== MENÚ ==========
                1. Número de personas
                2. Persona aleatoria
                3. Buscar una persona
                4. Salir
                ==========================
                """;

        int opcion;

        do {
            System.out.println(menu);
            System.out.print("Selecciona una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1 -> mostrarNumeroPersonas(personas);

                case 2 -> mostrarPersonaAleatoria(personas);

                case 3 -> {
                    System.out.print("Introduce el nombre que deseas buscar: ");
                    String nombre = teclado.nextLine().trim();

                    if (existeNombre(personas, nombre)) {
                        System.out.println("El nombre existe en la lista.");
                    } else {
                        System.out.println("El nombre no existe en la lista.");
                    }
                }

                case 4 -> System.out.println("Fin del programa.");

                default -> System.out.println("Opción incorrecta.");
            }

        } while (opcion != 4);

        teclado.close();
    }
}
