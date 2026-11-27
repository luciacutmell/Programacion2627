package ud4.ArraysListado3;

import java.util.Scanner;

public class Ej2_comprobacion2Arrays {

	public static void main(String[] args) {
//		Haz un programa que cree dos arrays y comprueba si contienen exactamente
//		los mismos valores en las mismas posiciones.

		Scanner entrada = new Scanner(System.in);

		int array1[] = new int[5];
		int array2[] = new int[5];

		boolean iguales = true;

		// primer array
		System.out.println("Primer Array:");
		for (int i = 0; i < array1.length; i++) {
			System.out.print("Indicame el valor " + (i + 1) + ": ");
			array1[i] = entrada.nextInt();
		}

		// segundo array
		System.out.println("Segundo Array:");
		for (int i = 0; i < array2.length; i++) {
			System.out.print("Indicame el valor " + (i + 1) + ": ");
			array2[i] = entrada.nextInt();
		}

		// comparar
		if (array1.length != array2.length) {
			iguales = false;
		} else {
			for (int i = 0; i < array1.length; i++) {
				if (array1[i] != array2[i]) {
					iguales = false;
				}
			}
		}

		if (!iguales) {
			System.out.println("Los dos arrays son distintos");
		} else {
			System.out.println("Los dos arrays son iguales");
		}

		entrada.close();
	}
}