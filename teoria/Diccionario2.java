/*
 * Diccionario2.java
 */

import java.util.*;

public class Diccionario2 {
	
	public static void main (String[] args) {
		Map<String, Float> productos = Map.of
						("pan", 1.05f, "leche", 1f, "huevos",3.75f, "galletas", 16.5f);
		System.out.println("Productos: " + productos);
		Set<String> nombreProductos = productos.keySet();
		System.out.println("Nombre productos: " + nombreProductos);
		Collection<Float> precioProductos = productos.values();
		System.out.println("Precio productos: " + precioProductos);
		
		float precioMasCaro        = 0;
		String productoMasCaro     = "";
		float precioMasBarato      = 10_000_000;
		String productoMasBarato   = "";
		float sumaPrecioProductos = 0;
		
		for (String nombreProducto : nombreProductos) {
			if (precioMasCaro < productos.get(nombreProducto)) {
				precioMasCaro = productos.get(nombreProducto);
				productoMasCaro = nombreProducto;
			}
			if (precioMasBarato > productos.get(nombreProducto)) {
				precioMasBarato = productos.get(nombreProducto);
				productoMasBarato = nombreProducto;
			}
			sumaPrecioProductos += productos.get(nombreProducto);
			System.out.printf("%-10S->%10.2f%n", nombreProducto, productos.get(nombreProducto));
		}
		System.out.printf("El producto más caro es: %s y su precio es %.2f €%n", 
							productoMasCaro, precioMasCaro);  
		System.out.printf("El producto más barato es: %s y su precio es %.2f €%n", 
							productoMasBarato, precioMasBarato);
		System.out.printf("El precio medio de los productos es %.2f%n", sumaPrecioProductos / productos.size());
		/*float precioMasCaro = Collections.max(precioProductos);
		System.out.printf("El precio más caro es:  %.2f%n", precioMasCaro);*/
		
		

	}
}

