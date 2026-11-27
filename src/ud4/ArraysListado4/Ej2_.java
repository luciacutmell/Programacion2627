package ud4.ArraysListado4;

import java.util.Scanner;

public class Ej2_ {

	public static void main(String[] args) {
//		 Crea un array de 5 enteros y desplaza todos sus elementos una posición a la
//		 izquierda. El primer elemento pasará a la última posición.
//		 Original: [1, 2, 3, 4, 5]
//		 Resultado: [2, 3, 4, 5, 1]
		
		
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

		
		
		entrada.close();
	}

}
