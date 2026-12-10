/*
 * Cafeteria.java
 * Examen tipo B 
  */

import java.util.*;
public class Cafeteria {
	
	public static void main (String[] args) {
		
		Map<Integer, String> productos = new HashMap();
		Scanner scanner = new Scanner(System.in);
		
		while(true) { //nos salimos en el break
			System.out.print("Introduce el identificador del producto (-1 para terminar): ");
			int identificadorProducto = scanner.nextInt();
			if (productos.containsKey(identificadorProducto)){
				System.out.println("Ya existe el producto");
				continue; //continua empezando de nuevo el while
			}
			if (identificadorProducto == -1)
				break; //sale del bucle while
			scanner.nextLine();
			System.out.print("Introduce el nombre del producto: ");
			String nombreProducto = scanner.nextLine();
			productos.put(identificadorProducto, nombreProducto); //añadimos los datos al Map
		}
		
		mostrarProductos(productos); //mostramos los productos
		
		System.out.print("Introduce el identificador del producto (-1 para terminar): ");
		int identificador = scanner.nextInt();
		scanner.close();
		String nombreProducto = obtenerNombreProducto(productos, identificador);
		String nombre = nombreProducto == null ? "no existe el producto" : nombreProducto; //si no está cambiamos el null
		System.out.printf("El producto con identificador %d es: %s%n", identificador, nombre);
		
		//obtenemos un array de los productos, que son los valores en el Map
		Collection<String> cProductos = productos.values();
		String[] aProductos = new String[cProductos.size()];
		int contador = 0;
		for (String producto : cProductos) 
			aProductos[contador++] = producto;
		System.out.println(Arrays.toString(aProductos));
	}
	
	private static void mostrarProductos(Map<Integer, String> productos) {
		Set<Integer> identificadores = productos.keySet();
		System.out.println("===== PRODUCTOS DE LA CAFETERÍA =====");
		for (int identificador : identificadores)
			System.out.printf("%d: %s%n", identificador, productos.get(identificador));
	}
	
	private static String obtenerNombreProducto(Map<Integer, String> productos, int identificador) {
		return productos.get(identificador); //devuelve un null si no existe el identificador
	}
	
}

