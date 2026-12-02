package ud4.MatricesListado1;

import java.util.Scanner;

public class Ej3_sumaMatriz {

	public static void main(String[] args) {
		// 3. Calcula la suma de todos los elementos de la matriz.
		Scanner entrada = new Scanner(System.in);
		int fila, columna, suma = 0;

		System.out.print("Indica el valor de la fila: ");
		fila = entrada.nextInt();

		System.out.print("Indica el valor de la columna: ");
		columna = entrada.nextInt();

		int[][] numeros = new int[fila][columna];

		// se recorre fila
		for (int i = 0; i < numeros.length; i++) {

			// se recorre columna
			for (int j = 0; j < numeros[0].length; j++) {
				numeros[i][j] = (int) (1 + Math.random() * (100 - 1 + 1));
				suma = suma + numeros[i][j];
			}

			for (int x = 0; x < numeros.length; x++) {
				for (int j = 0; j < numeros[0].length; j++) {
					System.out.print(" "+numeros[x][j]);
				}
				System.out.println();
			}
		}

		System.out.println(suma);

		entrada.close();
	}

}
