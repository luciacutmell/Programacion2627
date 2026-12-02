package ud4.MatricesListado1;

import java.util.Scanner;

public class Ej5_media {

	public static void main(String[] args) {
//		Calcula la media aritmética de todos los elementos.
		
		Scanner entrada = new Scanner(System.in);
		int fila, columna, suma = 0, media=0;

		System.out.print("Indica el valor de la fila: ");
		fila = entrada.nextInt();

		System.out.print("Indica el valor de la columna: ");
		columna = entrada.nextInt();

		int[][] numeros = new int[fila][columna];

		// se recorre fila
		for (int i = 0; i < numeros.length; i++) {

			// se recorre columna
			for (int j = 0; j < numeros[0].length; j++) {
				numeros[i][j] = entrada.nextInt();
				suma = suma + numeros[i][j];
				media=suma/(fila*columna);
			}
			

		}
		
		System.out.println(media);
		
		entrada.close();
	}

}
