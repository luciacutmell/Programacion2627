package ud4.MatricesListado1;

public class Ej6_sumaFila {

	public static void main(String[] args) {
		// Muestra la suma de cada fila.

		int[][] numeros = new int[3][4];
		int suma = 0;

		// se recorre cada fila
		for (int i = 0; i < numeros.length; i++) {

			// cada columna * se tiene que sumar cada columna
			for (int x = 0; x < numeros[0].length; x++) {
				numeros[i][x] = (int) (1 + Math.random() * (100 - 1 + 1));
				suma = suma + numeros[i][x];
				System.out.print(numeros[i][x]+" ");
			}
			System.out.println();
			System.out.println("La suma de la fila "+i+" es: "+suma);
		}

	}

}
