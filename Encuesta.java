/*
 * Encuesta.java
 * Examen tipo A
 */

import java.util.*;
public class Encuesta {
	
	public static void main (String[] args) {
		
		Map<String, Integer> votacion = new HashMap();
		Scanner scanner = new Scanner(System.in);
		
		String nombreCandidato = "";
		do {
			int voto = 1;
			System.out.print("Introduce el nombre del candidato (FIN para terminar):  ");
			nombreCandidato = scanner.nextLine().toLowerCase();
			if (nombreCandidato.equalsIgnoreCase("Fin"))
				break; //se terminó la votacióm
			if (votacion.containsKey(nombreCandidato)){
				voto = votacion.get(nombreCandidato);
				voto++;
			}
			votacion.put(nombreCandidato, voto);
		} while (true); //nos salimos en el break
		scanner.close();
		
		mostrarResultados(votacion);
		
		obtenerGanador(votacion);
		
		//obtener el array de las claves del Map
		Set<String> sNombresCandidatos = votacion.keySet();
		String[] aNombresCandidatos = new String[sNombresCandidatos.size()];
		int contador = 0;
		for (String candidato : sNombresCandidatos) 
			aNombresCandidatos[contador++] = candidato;
		System.out.println(Arrays.toString(aNombresCandidatos));
		
	}
	private static void mostrarResultados(Map<String, Integer> votacion) {
		System.out.println("===== RESULTADOS DE LA ENCUESTA =====");
		Set<String> nombresCandidatos = votacion.keySet();
		for (String nombreCandidato : nombresCandidatos) 
			System.out.printf("%s: %d voto/s%n", nombreCandidato, votacion.get(nombreCandidato));
	}
	private static void obtenerGanador(Map<String, Integer> votacion) {
		//El candidato ganador es: Ana
		int mayorVotos = 0;
		//String ganador = "";
		Set<String> nombresCandidatos = votacion.keySet();
		/*for (String nombreCandidato : nombresCandidatos) {
			if (votacion.get(nombreCandidato) > mayorVotos) {
				mayorVotos = votacion.get(nombreCandidato);
				ganador    = nombreCandidato;
			}
		}
		System.out.printf("El candidato ganador es: %s%n" , ganador); */
		List<String> ganadores = new ArrayList(); //en el caso de que haya más de un ganador
		for (String nombreCandidato : nombresCandidatos) {
			if (votacion.get(nombreCandidato) == mayorVotos) {
				ganadores.add(nombreCandidato); 
			} else if (votacion.get(nombreCandidato) > mayorVotos) {
				ganadores.clear(); //limpiamos la lista
				ganadores.add(nombreCandidato); 
				mayorVotos = votacion.get(nombreCandidato);
			} 
		}
		System.out.println("Ganador/es: " + ganadores);
	}
}

