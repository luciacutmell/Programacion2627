package ud4.ArraysListado2;

import java.util.Scanner;

public class Eje10_mediaAltura {

	public static void main(String[] args) {
//		Crea un programa para realizar cálculos relacionados con la altura (en metros)
//		de personas. Pedirá un valor N y luego almacenará en un array N alturas
//		introducidas por teclado. Luego mostrará la altura media, máxima y mínima así
//		como cuántas personas miden por encima y por debajo de la media.

		Scanner entrada = new Scanner(System.in);

		System.out.print("¿Cuántas alturas quieres introducir (N)? ");
		int n = entrada.nextInt();

		double alturas[] = new double[n];

		// Pedir las alturas
		for (int i = 0; i < alturas.length; i++) {
			System.out.print("Indícame la altura " + (i + 1) + " (en metros): ");
			alturas[i] = entrada.nextDouble();
		}

		// Calcular suma, máximo y mínimo
		double suma = 0;
		double maxima = alturas[0];
		double minima = alturas[0];

		for (int i = 0; i < alturas.length; i++) {
			suma += alturas[i];
			if (alturas[i] > maxima) {
				maxima = alturas[i];
			}
			if (alturas[i] < minima) {
				minima = alturas[i];
			}
		}

		double media = suma / alturas.length;

		// Contar cuántas están por encima y por debajo de la media
		int porEncima = 0;
		int porDebajo = 0;

		for (int i = 0; i < alturas.length; i++) {
			if (alturas[i] > media) {
				porEncima++;
			} else if (alturas[i] < media) {
				porDebajo++;
			}
		}

		System.out.println("Altura media: " + media);
		System.out.println("Altura máxima: " + maxima);
		System.out.println("Altura mínima: " + minima);
		System.out.println("Personas por encima de la media: " + porEncima);
		System.out.println("Personas por debajo de la media: " + porDebajo);

		entrada.close();
	}
}