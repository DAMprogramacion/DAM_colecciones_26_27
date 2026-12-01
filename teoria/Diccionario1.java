/*
 * Diccionario1.java
 * Recorriendo diccionarios
 */

import java.util.Map;
import java.util.Set;
import java.util.Collection;

public class Diccionario1 {
	
	public static void main (String[] args) {
		Map<Integer, String> futbolistas = Map.of(1, "De Gea", 2, "Sergio Ramos", 6, "Pedri", 
				9, "Fernando Torres");
		System.out.println("diccionario: " + futbolistas);
	
	
		//recordar el método get devuelve el valor dada la clave, ejemplo:
		//1 -> De Gea, 2 -> Sergio Ramos
	/*	int dorsal_ = 9;
		System.out.printf("El jugador %s tiene el dorsal %d%n%n%n", futbolistas.get(dorsal_), dorsal_);*/
	
		Set<Integer> dorsales = futbolistas.keySet();
		System.out.println("claves: " + dorsales);
		
		Collection<String> nombreFutbolistas = futbolistas.values();
		System.out.println("nombre futbolistas: " + nombreFutbolistas);
		
		/*for (int dorsal : dorsales) {
			System.out.printf("dorsal: %d, fulbolista: %s%n", dorsal, futbolistas.get(dorsal));
		}*/
		for (int dorsal : futbolistas.keySet()) {
			System.out.printf("dorsal: %d, fulbolista: %s%n", dorsal, futbolistas.get(dorsal));
		}
	}
}

