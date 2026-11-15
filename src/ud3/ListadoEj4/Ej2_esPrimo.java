package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej2_esPrimo {

	public static void main(String[] args) {
		// Realiza un programa en java que pida un número entero positivo
		// y nos diga si es primo o no.
		// Dime un número:13
		// Es primo

		Scanner sc = new Scanner(System.in);
		int numero;
		boolean esPrimo = true;

		System.out.print("Dime un número:");
		numero = sc.nextInt();

		if (numero < 2) {
			esPrimo = false;
		} else {
			for (int i = 2; i <= Math.sqrt(numero); i++) {
				if (numero % i == 0) {
					esPrimo = false;
					break;
				}
			}
		}

		if (esPrimo) {
			System.out.println("Es primo");
		} else {
			System.out.println("No es primo");
		}

		sc.close();
	}

}
