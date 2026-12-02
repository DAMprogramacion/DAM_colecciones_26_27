/*Ejercicio: Consulta de temperaturas registradas
Desarrolla un programa en Java que almacene un conjunto de temperaturas utilizando Set.of().

El programa deberá realizar las siguientes operaciones:
1. Mostrar todas las temperaturas registradas.
2. Indicar cuántas temperaturas diferentes contiene el conjunto.
3. Solicitar una temperatura al usuario y comprobar si está registrada.
4. Mostrar todas las temperaturas ordenadas de menor a mayor.

Nota: recuerda que los conjuntos creados con Set.of() son inmutables, por lo que no permiten añadir ni eliminar elementos.
*/ 


// establecer los imports, sin usar *

public class ProgramaTemperaturas {

    public static void main(String[] args) {

        Set<Double> temperaturas = Set.of(
            12.5, 15.0, 18.5, 20.0, 22.0, 16.5, 14.0
        );

        Scanner teclado = new Scanner(System.in);

        //mostrar las temperaturas de la siguiente forma:
        //Temperaturas registradas: [12.5, 22.0, 18.5, 15.0, 16.5, 20.0, 14.0]

       //mostrar el número de temperaturas diferentes, de la siguiente forma:
       //Número de temperaturas diferentes: 7

        System.out.print("Introduce una temperatura para buscar: ");
        double temperatura = teclado.nextDouble();

        //buscar si la temperatura se encuentra registrada, de la siguiente forma:
        //Introduce una temperatura para buscar: 22
		//La temperatura está registrada.    (en caso contrario diría que no está registrada)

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

        teclado.close();
    }
}
