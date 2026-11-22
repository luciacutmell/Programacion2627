package ud4.ArraysListado3;

public class Ej8_valoresDistintoseIguales {

	public static void main(String[] args) {

// Crea un array aleatorio de 20 enteros entre 1 y 10 y muestra qué valores
// distintos aparecen y cuántas veces aparece cada uno.

		int numeros[] = new int[20];
		int contadores[] = new int[10]; // contadores[0] cuenta los 1, contadores[9] cuenta los 10

		// Rellenar el array con enteros aleatorios entre 1 y 10
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = (int) (1 + Math.random() * 10);
		}

		// Mostrar el array
		System.out.println("Array generado:");
		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i] + " ");
		}
		System.out.println();

		// Contar las apariciones de cada valor
		for (int i = 0; i < numeros.length; i++) {
			contadores[numeros[i] - 1]++;
		}

		// Mostrar solo los valores que aparecen
		System.out.println("Valores distintos y número de apariciones:");
		for (int i = 0; i < contadores.length; i++) {
			if (contadores[i] > 0) {
				System.out.println("El " + (i + 1) + " aparece " + contadores[i] + " veces");
			}
		}
	}
}