package ud4.ArraysListado4;

import java.util.Scanner;

public class Ej1_cambiarPosicion {

	public static void main(String[] args) {
//		Crea un array de 5 enteros e introduce valores por teclado. Desplaza todos los
//		elementos una posición a la derecha. El último elemento pasará a la primera
//		posición.

		// Ori: [1, 2, 3, 4, 5]
		// Rdo: [5, 1, 2, 3, 4]

		Scanner entrada = new Scanner(System.in);

		int[] array1 = new int[5];

		// rellenar array
		for (int i = 0; i < array1.length; i++) {
			System.out.print("Dame el valor " + (i + 1) + " :");
			array1[i] = entrada.nextInt();

		}

		// mostrarlo
		for (int i = 0; i < array1.length; i++) {
			System.out.print(" " + array1[i] + " ");
		}

		System.out.println();

		int numPr = array1[0];
		int numUlt = array1[array1.length - 1];

			array1[0] = numUlt;
			array1[array1.length - 1] = numPr;
		
		for (int i = 0; i < array1.length; i++) {
			System.out.print(" "+array1[i]+" ");
		}
		entrada.close();

	}
}
