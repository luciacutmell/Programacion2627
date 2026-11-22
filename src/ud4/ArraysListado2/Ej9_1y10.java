package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej9_1y10 {

	public static void main(String[] args) {
//		Crea un programa que cree un array de enteros de tamaño 100 y lo rellene con
//		valores enteros aleatorios entre 1 y 10 (utiliza 1 + Math.random()*10). Luego
//		pedirá un valor N y mostrará en qué posiciones del array aparece N.

		Scanner entrada = new Scanner(System.in);

		int valores[] = new int[100];
		boolean encontrado = false;

		// Rellenar el array con enteros aleatorios entre 1 y 10
		for (int i = 0; i < valores.length; i++) {
			valores[i] = (int) (1 + Math.random() * 10);
		}

		System.out.print("Indícame el valor N a buscar: ");
		int n = entrada.nextInt();

		// Recorrer el array mostrando las posiciones donde aparece N
		System.out.println("El valor " + n + " aparece en las posiciones:");
		for (int i = 0; i < valores.length; i++) {
			if (valores[i] == n) {
				System.out.println(i);
				encontrado = true;
			}
		}

		if (!encontrado) {
			System.out.println("El valor " + n + " no aparece en el array.");
		}

		entrada.close();
	}
}