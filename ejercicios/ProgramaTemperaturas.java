/*Ejercicio: Consulta de temperaturas registradas
Desarrolla un programa en Java que almacene un conjunto de temperaturas utilizando Set.of().

El programa deberá realizar las siguientes operaciones:
1. Mostrar todas las temperaturas registradas.
2. Indicar cuántas temperaturas diferentes contiene el conjunto.
3. Solicitar una temperatura al usuario y comprobar si está registrada.
4. Mostrar todas las temperaturas ordenadas de menor a mayor.

Nota: recuerda que los conjuntos creados con Set.of() son inmutables, 
por lo que no permiten añadir ni eliminar elementos.
*/ 


// establecer los imports, sin usar *
import java.util.Scanner;
import java.util.Set;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
public class ProgramaTemperaturas {

    public static void main(String[] args) {

        Set<Double> temperaturas = Set.of(
            12.5, 15.0, 18.5, 20.0, 22.0, 16.5, 14.0
        );

        Scanner teclado = new Scanner(System.in);

        //mostrar las temperaturas de la siguiente forma:
        //Temperaturas registradas: [12.5, 22.0, 18.5, 15.0, 16.5, 20.0, 14.0]
        System.out.println(temperaturas);

        //mostrar el número de temperaturas diferentes, de la siguiente forma:
        //Número de temperaturas diferentes: 7
        System.out.printf("Número de temperaturas diferentes: %d%n", temperaturas.size());

        System.out.print("Introduce una temperatura para buscar: ");
        double temperatura = teclado.nextDouble();

        //buscar si la temperatura se encuentra registrada, de la siguiente forma:
        //Introduce una temperatura para buscar: 22
		//La temperatura está registrada.    (en caso contrario diría que no está registrada)
		if (temperaturas.contains(temperatura))
			System.out.println("La temperatura está registrada");
		else
			System.out.println("La temperatura NO está registrada");
			

       //mostrar las temperaturas ordenadas: 
       /*Temperaturas ordenadas:
		12.5
		14.0
		15.0
		16.5
		18.5
		20.0
		22.0
		*/
		//Collections.sort(temperaturas); solo funciona con List, y List mutables además
		//usamos toArry de la clase Set y te devuelve un array de Doubles
		//lo ordenamos con Arrays.sort(...) y lo mostramos con Arrays.toString(...)
		Double[] temperaturasArray = temperaturas.toArray(new Double[0]);
		Arrays.sort(temperaturasArray);
		System.out.println(Arrays.toString(temperaturasArray));	
			
		//otra forma, definir una List<Double> vacía, recorrer el Set y rellenar la lista
		//ordenamos simplemento con Collections.sort(...) y mostramos con sout(lista)
		//al final no hace falta, porque el constructor de ArrayList se traga el Set
		List<String> listaTemperaturas = new ArrayList(temperaturas);
		System.out.println(listaTemperaturas);
		Collections.sort(listaTemperaturas);
		System.out.println(listaTemperaturas);
        teclado.close();
    }
}
