/*
 * ENUNCIADO:
 *
 * Desarrollar un programa en Java que cree un array de números enteros
 * cuyo tamaño debe estar comprendido entre 20 y 100, ambos inclusive.
 *
 * El array se rellenará automáticamente con números aleatorios entre
 * -10 y 10, ambos inclusive.
 *
 * A continuación, se mostrará un menú con las siguientes opciones:
 *
 * 1. Mostrar todos los elementos del array.
 * 2. Mostrar el valor máximo y mínimo.
 * 3. Calcular y mostrar la media de los elementos.
 * 4. Calcular y mostrar la suma de los elementos.
 * 5. Salir del programa.
 *
 * El menú se repetirá hasta que el usuario seleccione la opción 5.
 *
 * REQUISITOS:
 * - Utilizar métodos estáticos independientes para cada operación.
 * - Utilizar switch con la sintaxis moderna (->).
 * - Utilizar un Text Block (""") para definir el menú.
 * - Utilizar bucles para recorrer el array y gestionar el menú.
 */


import java.util.Scanner;

public class ArrayMain {

    // Método para mostrar el contenido del array
    public static void mostrarArray(int[] numeros) {
    	for (int numero : numeros)
			System.out.printf("%4d", numero);
    }

    // Método para mostrar el valor máximo y mínimo
    public static void mostrarMaximoMinimo(int[] numeros) {
    	int maximo = -11;
    	int minimo = 11;
    	for (int numero : numeros) {
			if(numero > maximo)
				maximo = numero;
			if (numero < minimo)
				minimo = numero;
		}
		System.out.printf("El nº mas pequeño es %d%n", minimo);
		System.out.printf("El nº mas grade es   %d%n", maximo);

    }

    // Método para calcular y mostrar la media
    public static void mostrarMedia(int[] numeros) {
    	double suma = 0;
    	for (int numero : numeros)
			suma += numero;
		System.out.printf("El valor medio es %.2f%n", suma / numeros.length);

    }

    // Método para calcular y mostrar la suma
    public static void mostrarSuma(int[] numeros) {
    	int suma = 0;
    	for (int numero : numeros)
			suma += numero;
		System.out.printf("La suma vale %d%n", suma);
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int tamanio;

        // Solicitar el tamaño del array
         do {
			System.out.println("Introduce un nº comprendido entre 20 y 100, ambos inclusive");
			tamanio = teclado.nextInt();
         } while (tamanio < 20 || tamanio > 100);

     // Crear el array
        int[] numeros = new int[tamanio];

         // Rellenar el array con números aleatorios entre -10 y 10
       for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 21) - 10;
		}

        // Definir el menú utilizando un Text Block
        String menu = """
                
                ========== MENÚ ==========
                1. Mostrar el array
                2. Mostrar máximo y mínimo
                3. Mostrar la media
                4. Mostrar la suma
                5. Salir
                ==========================
                """;

        int opcion;

        // Menú principal
        do {
            System.out.println(menu);
            System.out.print("Selecciona una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1 -> mostrarArray(numeros);

                case 2 -> mostrarMaximoMinimo(numeros);

                case 3 -> mostrarMedia(numeros);

                case 4 -> mostrarSuma(numeros);

                case 5 -> System.out.println("Fin del programa.");

                default -> System.out.println("Opción incorrecta. Inténtalo de nuevo.");
            }

        } while (opcion != 5);

        teclado.close();
    }
}
