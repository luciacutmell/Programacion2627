package ud4.ArraysListado3;

import java.util.Scanner;

public class Ej2_comprobacion2Arrays {

	public static void main(String[] args) {
//		Haz un programa que cree dos arrays y comprueba si contienen exactamente
//		los mismos valores en las mismas posiciones.

		Scanner entrada = new Scanner(System.in);

		int tamanio = 5;
		int array1[] = new int[tamanio];
		int array2[] = new int[tamanio];

		// Rellenar el primer array
		System.out.println("Primer array:");
		for (int i = 0; i < array1.length; i++) {
			System.out.print("Indícame el valor " + (i + 1) + ": ");
			array1[i] = entrada.nextInt();
		}

		// Rellenar el segundo array
		System.out.println("Segundo array:");
		for (int i = 0; i < array2.length; i++) {
			System.out.print("Indícame el valor " + (i + 1) + ": ");
			array2[i] = entrada.nextInt();
		}

		// Comparar posición a posición
		boolean iguales = true;

		if (array1.length != array2.length) {
			iguales = false;
		} else {
			for (int i = 0; i < array1.length; i++) {
				if (array1[i] != array2[i]) {
					iguales = false;
				}
			}
		}

		if (iguales) {
			System.out.println("Los dos arrays son iguales.");
		} else {
			System.out.println("Los dos arrays son distintos.");
		}

		entrada.close();
	}
}