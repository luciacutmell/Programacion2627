package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej3_menorMayor {

	public static void main(String[] args) {
//		Crea un programa que pida diez números reales por teclado, los almacene en
//		un array, y luego lo recorra para averiguar el máximo y mínimo y mostrarlos por
//		pantalla.

		Scanner entrada = new Scanner(System.in);

		double valores[] = new double[10];
		double mayor, menor;

		// Pedir los valores
		for (int i = 0; i < valores.length; i++) {
			System.out.print("Indícame el valor " + (i + 1) + ": ");
			valores[i] = entrada.nextDouble();
		}

		// Inicializamos con el primer elemento del array
		mayor = valores[0];
		menor = valores[0];

		// Recorremos el array buscando el máximo y el mínimo
		for (int i = 1; i < valores.length; i++) {
			if (valores[i] > mayor) {
				mayor = valores[i];
			}
			if (valores[i] < menor) {
				menor = valores[i];
			}
		}

		System.out.println("El máximo es: " + mayor);
		System.out.println("El mínimo es: " + menor);

		entrada.close();
	}
}
		


