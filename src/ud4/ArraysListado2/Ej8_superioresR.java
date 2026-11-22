package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej8_superioresR {

	public static void main(String[] args) {
//		Crea un programa que cree un array con 100 números reales aleatorios entre
//		0.0 y 1.0, utilizando Math.random(), y luego le pida al usuario un valor real R.
//		Por último, mostrará cuántos valores del array son igual o superiores a R

		Scanner entrada = new Scanner(System.in);

		double valores[] = new double[100];
		int contador = 0;

		// Rellenar el array con números aleatorios entre 0.0 y 1.0
		for (int i = 0; i < valores.length; i++) {
			valores[i] = Math.random();
		}

		System.out.print("Indícame el valor R: ");
		double r = entrada.nextDouble();

		// Contar los valores iguales o superiores a R
		for (int i = 0; i < valores.length; i++) {
			if (valores[i] >= r) {
				contador++;
			}
		}

		System.out.println("Hay " + contador + " valores iguales o superiores a " + r);

		entrada.close();
	}
}