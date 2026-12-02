package ud4.MatricesListado1;

public class Ej4_menorMayor {

	public static void main(String[] args) {
		// 4. Encuentra el mayor y el menor valor de la matriz, indicando su posición
		// (fila y columna).

		int[][] numeros = new int[4][3];
		int max = numeros[0][0];
		int min = numeros[0][0];

		// recorre filas
		for (int i = 0; i < numeros.length; i++) {

			// se recorre columna
			for (int j = 0; j < numeros[0].length; j++) {
				numeros[i][j] = (int) (1 + Math.random() * (100 - 1 + 1));

				if (numeros[i][j] > max) {
					max = numeros[i][j];
				}
				if (numeros[i][j] < min) {
					min = numeros[i][j];
				}
			}

		}

		for (int i = 0; i < numeros.length; i++) {

			for (int j = 0; j < numeros[0].length; j++) {
				System.out.print(numeros[i][j] + " ");

			}
			System.out.println();
		}

		for (int i = 0; i < numeros.length; i++) {

			for (int j = 0; j < numeros[0].length; j++) {

				if (numeros[i][j] == min) {
					System.out.println(
							"El número menor es: " + min + " y está en la fila: " + i + " y en la columna: " + j);
				}
				if (numeros[i][j] == max) {
					System.out.println(
							"El número mayor es: " + max + " y está en la fila: " + i + " y en la columna: " + j);
				}

			}
		}

	}
}
