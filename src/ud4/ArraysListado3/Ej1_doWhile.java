package ud4.ArraysListado3;

import java.util.Scanner;

public class Ej1_doWhile {

	public static void main(String[] args) {
//		Crea un programa que cree un array de 10 enteros y luego muestre el siguiente
//		menú con distintas opciones:
//		a. Mostrar valores.
//		b. Introducir valor.
//		c. Salir.
//		La opción 'a' mostrará todos los valores por pantalla. La opción 'b' pedirá un
//		valor V y una posición P, luego escribirá V en la posición P del array. El menú
//		se repetirá indefinidamente hasta que el usuario elija la opción 'c' que terminará
//		el programa.

		Scanner entrada = new Scanner(System.in);

		int valores[] = new int[10];
		char opcion;

		do {
			System.out.println();
			System.out.println("a. Mostrar valores");
			System.out.println("b. Introducir valor");
			System.out.println("c. Salir");
			System.out.print("Elige una opción: ");
			opcion = entrada.next().toLowerCase().charAt(0);

			switch (opcion) {
			case 'a':
				for (int i = 0; i < valores.length; i++) {
					System.out.println("Posición " + i + ": " + valores[i]);
				}
				break;

			case 'b':
				System.out.print("Indícame el valor (V): ");
				int v = entrada.nextInt();

				System.out.print("Indícame la posición (P) entre 0 y " + (valores.length - 1) + ": ");
				int p = entrada.nextInt();

				if (p >= 0 && p < valores.length) {
					valores[p] = v;
					System.out.println("Valor guardado.");
				} else {
					System.out.println("Posición no válida.");
				}
				break;

			case 'c':
				System.out.println("Fin del programa.");
				break;

			default:
				System.out.println("Opción no válida.");
			}

		} while (opcion != 'c');

		entrada.close();
	}
}