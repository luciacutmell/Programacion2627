package ud4.MatricesListado1;

import java.util.Scanner;

public class Ej1_matriz3x4 {

	public static void main(String[] args) {
//		Crea una matriz de 3x4 de enteros, introduce los valores por teclado (por filas)
//		y muéstrala en formato de tabla

		Scanner entrada = new Scanner(System.in);
		// 3 filas - 4 columnas
		int[][] valores = new int[3][4];

		// se recorre filas
		for (int i = 0; i < valores.length; i++) {

			// se recorre columnas
			for (int j = 0; j < valores[0].length; j++) {
				valores[i][j] = entrada.nextInt();

			}
		}

		for (int i = 0; i < valores.length; i++) {

			for (int j = 0; j < valores[0].length; j++) {
				System.out.print(valores[i][j] + "\t");

			}
			System.out.println();
		}

		entrada.close();
	}

}
