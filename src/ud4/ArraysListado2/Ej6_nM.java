package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej6_nM {

	public static void main(String[] args) {
//		Crea un programa que pida dos valores enteros N y M, luego cree un array de
//		tamaño N, escriba M en todas sus posiciones y lo muestre por pantalla.

		Scanner entrada = new Scanner(System.in);

		System.out.print("Indícame el tamaño del array (N): ");
		int n = entrada.nextInt();

		System.out.print("Indícame el valor con el que rellenarlo (M): ");
		int m = entrada.nextInt();

		// El array se crea una vez conocido N
		int valores[] = new int[n];

		// Escribir M en todas las posiciones
		for (int i = 0; i < valores.length; i++) {
			valores[i] = m;
		}

		// Mostrar el array
		for (int i = 0; i < valores.length; i++) {
			System.out.println("Posición " + i + ": " + valores[i]);
		}

		entrada.close();
	}
}
