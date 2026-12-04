/*
 Ejercicio: Gestión de temperaturas por ciudades
Desarrolla un programa en Java que almacene las temperaturas medias de diferentes ciudades utilizando un diccionario (Map<String, Double>).

El programa deberá mostrar un menú con las siguientes opciones:
1. Mostrar temperaturas: visualizar todas las ciudades y sus temperaturas.
2. Consultar temperatura: solicitar una ciudad y mostrar su temperatura, si está registrada.
3. Añadir ciudad: incorporar una nueva ciudad con su temperatura.
4. Modificar temperatura: actualizar la temperatura de una ciudad existente.
5. Ciudad más cálida: mostrar la ciudad que tiene la temperatura más alta.
6. Salir: finalizar el programa.
Condiciones:
- Utilizar Map<String, Double> y HashMap.
- Inicializar el diccionario con Map.of().
- Utilizar los métodos put(), get(), containsKey() y entrySet() o keySet().
- Organizar las operaciones mediante métodos independientes.
*/


import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;
public class ProgramaTemperaturasHash {

    // Mostrar todas las ciudades y sus temperaturas
    public static void mostrarTemperaturas(Map<String, Double> temperaturas) {
        //System.out.println(temperaturas);
        Set<String> claves = temperaturas.keySet();
        //System.out.println(claves);
        System.out.println("\n--Ciudades/Temperaturas--");
        for (String clave : claves){
			double valor = temperaturas.get(clave);
			System.out.printf("%-13S%5.2f%n", clave, valor);
		}
    }

    // Consultar la temperatura de una ciudad
    public static void consultarTemperatura(Map<String, Double> temperaturas,
                                            String ciudad) {
		Double temperatura = temperaturas.get(ciudad);
		if (temperatura != null)
			System.out.printf("La Tª de %S es %.2f ºC%n", ciudad, temperatura);
		else
			System.out.println("Esa ciudad no está registrada");
        //código
    }

    // Mostrar la ciudad con mayor temperatura
    public static void mostrarTemperaturaMaxima(Map<String, Double> temperaturas) {
		double temperaturaMax = -273; //cero kelvin
		Set<String> ciudades = temperaturas.keySet();
		String ciudadTMaxima = null;
		for (String ciudad : ciudades) {
			if (temperaturaMax < temperaturas.get(ciudad)) {
				temperaturaMax = temperaturas.get(ciudad);
				ciudadTMaxima  = ciudad;
			}
		}
		System.out.printf("La ciduad con mayor Tª es %S y su valor es %.2f%n", ciudadTMaxima, temperaturaMax);
     //código
    }

    public static void main(String[] args) {

        // Datos iniciales
        Map<String, Double> temperaturas = new HashMap<>(Map.of(
            "Jaén", 18.5,
            "Granada", 16.2,
            "Córdoba", 21.4,
            "Sevilla", 23.1,
            "Málaga", 22.5
        ));

        Scanner teclado = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n====== MENÚ ======");
            System.out.println("1. Mostrar temperaturas");
            System.out.println("2. Consultar temperatura");
            System.out.println("3. Añadir ciudad");
            System.out.println("4. Modificar temperatura");
            System.out.println("5. Mostrar ciudad más cálida");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1 -> mostrarTemperaturas(temperaturas);

                case 2 -> {
                    System.out.print("Introduce la ciudad: ");
                    String ciudad = teclado.nextLine();

                    consultarTemperatura(temperaturas, ciudad);
                }

                case 3 -> {
                    System.out.print("Introduce la ciudad: ");
                    String ciudad = teclado.nextLine();

                    System.out.print("Introduce la temperatura: ");
                    double temperatura = teclado.nextDouble();
                    teclado.nextLine();

                    temperaturas.put(ciudad, temperatura);
                    System.out.println("Ciudad añadida correctamente.");
                }

                case 4 -> {
                    System.out.print("Introduce la ciudad: ");
                    String ciudad = teclado.nextLine();

                    if (temperaturas.containsKey(ciudad)) {
                        System.out.print("Nueva temperatura: ");
                        double temperatura = teclado.nextDouble();
                        teclado.nextLine();

                        temperaturas.put(ciudad, temperatura);
                        System.out.println("Temperatura modificada.");
                    } else {
                        System.out.println("La ciudad no está registrada.");
                    }
                }

                case 5 -> mostrarTemperaturaMaxima(temperaturas);

                case 6 -> System.out.println("Fin del programa.");

                default -> System.out.println("Opción incorrecta.");
            }

        } while (opcion != 6);

        teclado.close();
    }
}
