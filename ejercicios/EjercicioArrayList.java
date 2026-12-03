import java.util.*;

public class EjercicioArrayList {

    public static void main(String[] args) {

        List<String> nombres = new ArrayList();

        // Añadir elementos
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Marta");
        nombres.add("Pedro");
        nombres.add("Lucía");

       // Mostrar la lista
        System.out.println(nombres);

         // Número de elementos
        System.out.println("Número de nombres: " + nombres.size());

       // Comprobar si existe un nombre
        System.out.println("¿Está Marta? " + nombres.contains("Marta") );
        System.out.println("¿Está Carlos? " + nombres.contains("Carlos") );

         // Obtener un elemento por su posición
        System.out.println("Nombre en posición 2: " + nombres.get(2));

        // Modificar un elemento
        int posicion = 0;
        if (posicion < nombres.size())
			nombres.set(posicion, "Pepa");
        System.out.println("Después de modificar: " + nombres);

        // Eliminar un elemento
        nombres.remove("Pepa");
        System.out.println("Después de eliminar: " + nombres);

        // Añadir un nuevo elemento en una posición concreta
        posicion = 0;
        if (posicion < nombres.size())
			nombres.set(posicion, "Gabriel");
        System.out.println("Después de insertar: " + nombres);

        // Recorrer la lista
        System.out.println("\nNombres de la lista:");
        for (String nombre : nombres)
			System.out.println(nombre);

        // Comprobar si la lista está vacía
        System.out.println("\n¿Lista vacía? " + nombres.isEmpty());

        // Eliminar todos los elementos
        nombres.clear();
        System.out.println("Después de clear(): " + nombres);
    }
}
