package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej4_positivoNegativo {

	public static void main(String[] args) {
//		Crea un programa que pida veinte números enteros por teclado, los almacene
//		en un array y luego muestre por separado la suma de todos los valores
//		positivos y negativos.

		Scanner entrada = new Scanner(System.in);

		int valores[] = new int[20];
		int sumaPositivos = 0;
		int sumaNegativos = 0;

		// Pedir los valores
		for (int i = 0; i < valores.length; i++) {
			System.out.print("Indícame el valor " + (i + 1) + ": ");
			valores[i] = entrada.nextInt();
		}

		// Recorrer el array y acumular según el signo
		for (int i = 0; i < valores.length; i++) {
			if (valores[i] > 0) {
				sumaPositivos += valores[i];
			} else if (valores[i] < 0) {
				sumaNegativos += valores[i];
			}
		}

		System.out.println("Suma de los positivos: " + sumaPositivos);
		System.out.println("Suma de los negativos: " + sumaNegativos);

		entrada.close();
	}
}