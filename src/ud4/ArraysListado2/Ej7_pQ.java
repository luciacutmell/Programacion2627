package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej7_pQ {

	public static void main(String[] args) {
//		Crea un programa que pida dos valores enteros P y Q, luego cree un array que
//		contenga todos los valores desde P hasta Q, y lo muestre por pantalla.

		Scanner entrada = new Scanner(System.in);

		System.out.print("Indícame el valor inicial (P): ");
		int p = entrada.nextInt();

		System.out.print("Indícame el valor final (Q): ");
		int q = entrada.nextInt();

		// Si P es mayor que Q, los intercambiamos para que el rango tenga sentido
		if (p > q) {
			int aux = p;
			p = q;
			q = aux;
		}

		// Tamaño = cantidad de números entre P y Q, ambos incluidos
		int valores[] = new int[q - p + 1];

		// Rellenar el array con los valores desde P hasta Q
		for (int i = 0; i < valores.length; i++) {
			valores[i] = p + i;
		}

		// Mostrar el array
		for (int i = 0; i < valores.length; i++) {
			System.out.println("Posición " + i + ": " + valores[i]);
		}

		entrada.close();
	}
}