package ud4.ArraysListado4;

import java.util.Scanner;

public class Ej4_cambioPoscUsuario {

	public static void main(String[] args) {
//		Pide al usuario un array de 8 enteros. Después, solicita dos posiciones e
//		intercambia los valores que contienen.
//		Original: [1, 2, 3, 4, 5, 6, 7, 8]
//		Posiciones: 1 y 5
//		Resultado: [1, 6, 3, 4, 5, 2, 7, 8]

		Scanner entrada = new Scanner(System.in);

		int num1 = 0, num2 = 0;
		int numeros[] = new int[8];

		// rellenamos array
		for (int i = 0; i < numeros.length; i++) {
			System.out.print("Indicame el valor de la posición " + (i + 1) + " del array: ");
			numeros[i] = entrada.nextInt();
		}
		// mostramos array
		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i] + "  ");
		}

		// solicitar al usuario que posiciones va a modificar
		System.out.println("Indicame las posiciones que quieres cambiar");
		int posic1 = entrada.nextInt();
		int posic2 = entrada.nextInt();

		// modif de posiciones
		num1 = numeros[posic1];
		num2 = numeros[posic2];

		// mostramos array modif
		for (int i = 0; i < numeros.length; i++) {

			if (numeros[i] == numeros[posic1]) {
				numeros[i] = num2;
				numeros[posic2] = num1;
			}

			System.out.print(numeros[i]);
		}


		entrada.close();
	}

}