package ud4.ArraysListado2;

import java.util.Scanner;

public class Ej5_sumaArray {

	public static void main(String[] args) {
//		Crea un programa que pida veinte números reales por teclado, los almacene en
//		un array y luego lo recorra para calcular y mostrar la media: (suma de valores) /
//		nº de valores

		Scanner entrada = new Scanner(System.in);

		double valores[] = new double[20];
		double suma = 0;
		double media;

		// Pedir los valores
		for (int i = 0; i < valores.length; i++) {
			System.out.print("Indícame el valor " + (i + 1) + ": ");
			valores[i] = entrada.nextDouble();
		}

		// Recorrer el array acumulando la suma
		for (int i = 0; i < valores.length; i++) {
			suma += valores[i];
		}

		// Media = suma de valores / nº de valores
		media = suma / valores.length;

		System.out.println("La media es: " + media);

		entrada.close();
	}
}