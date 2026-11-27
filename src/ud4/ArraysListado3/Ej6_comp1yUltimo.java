package ud4.ArraysListado3;

import java.util.Scanner;

public class Ej6_comp1yUltimo {

	public static void main(String[] args) {

		// Pide 10 enteros y comprueba si el primero y el último son iguales.

		boolean igual = true;
		int numeros[] = new int[5];

		Scanner entrada = new Scanner(System.in);

		// Rellenar array
		for (int i = 0; i < numeros.length; i++) {
			System.out.print("Indica el número:");
			numeros[i] = entrada.nextInt();
		}

		// Comparar
		if (numeros[0] == numeros[numeros.length - 1]) {
			igual = true;
		} else {
			igual = false;
		}

		if (igual) {
			System.out.println("El primer y último número SI son iguales");
		} else {
			System.out.println("El primer y último número NO son iguales");
		}

// 		if(numeros[0] == numeros[4]) {
// 		System.out.println("Son iguales");
// 	}	else {
// 		System.out.println("No son iguales");
// 	} 

		entrada.close();

	}

}