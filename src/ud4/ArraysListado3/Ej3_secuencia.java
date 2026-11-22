package ud4.ArraysListado3;

import java.util.Scanner;

public class Ej3_secuencia {

	public static void main(String[] args) {
//		Crea un programa que permita al usuario almacenar una secuencia aritmética
//		en un array y luego mostrarla. Una secuencia aritmética es una serie de
//		números que comienza por un valor inicial V, y continúa con incrementos de I.
//		Por ejemplo, con V=1 e I=2, la secuencia sería 1, 3, 5, 7, 9… Con V=7 e I=10,
//		la secuencia sería 7, 17, 27, 37… El programa solicitará al usuario V, I además
//		de N (nº de valores a crear)

		Scanner entrada = new Scanner(System.in);

		System.out.print("Indícame el valor inicial (V): ");
		int v = entrada.nextInt();

		System.out.print("Indícame el incremento (I): ");
		int inc = entrada.nextInt();

		System.out.print("Indícame cuántos valores crear (N): ");
		int n = entrada.nextInt();

		int secuencia[] = new int[n];

		// Rellenar la secuencia
		for (int i = 0; i < secuencia.length; i++) {
			secuencia[i] = v + i * inc;
		}

		// Mostrar la secuencia
		System.out.println("La secuencia es:");
		for (int i = 0; i < secuencia.length; i++) {
			System.out.print(secuencia[i] + " ");
		}
		System.out.println();

		entrada.close();
	}
}