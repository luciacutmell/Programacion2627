package ud4.MatricesListado1;

public class Ej2_matriz5x5 {

	public static void main(String[] args) {
		// 2. Crea una matriz de 5x5 con números aleatorios entre 1 y 100 y muéstrala.

		// 3 filas - 4 columnas
		int[][] numeros = new int[5][5];

		// se recorre filas
		for (int i = 0; i < numeros.length; i++) {

			// se recorre columnas
			for (int j = 0; j < numeros[0].length; j++) {
				numeros[i][j] = (int) (1 + Math.random() * (100 - 1 + 1));

			}
		}

		for (int i = 0; i < numeros.length; i++) {

			for (int j = 0; j < numeros[0].length; j++) {
				System.out.print(numeros[i][j] + "\t");

			}
			System.out.println();
		}

	}

}
