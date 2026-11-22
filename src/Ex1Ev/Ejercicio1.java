package Ex1Ev;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Constante: el número secreto que hay que adivinar (entre 1 y 10)
		final int SECRETO = 7;

		int opcion;

		// El menú se repite hasta que el usuario elige 4 (Salir)
		do {
			System.out.println("--- MENÚ ---");
			System.out.println("1. Análisis numérico");
			System.out.println("2. Vocal o dígito");
			System.out.println("3. Código secreto");
			System.out.println("4. Salir");
			System.out.print("Elige una opción: ");
			opcion = sc.nextInt();

			switch (opcion) {

			case 1:
				// ---------- ANÁLISIS NUMÉRICO ----------
				int numero;
				int cantidad = 0; // cuántos valores se han introducido (sin el 0)
				int especiales = 0; // múltiplos de 3 o de 5 que además son menores que 7

				System.out.print("Introduce un número (0 para terminar): ");
				numero = sc.nextInt();

				while (numero != 0) {
					cantidad++;

					// (múltiplo de 3 O múltiplo de 5) Y menor que 7
					if ((numero % 3 == 0 || numero % 5 == 0) && numero < 7) {
						especiales++;
					}

					System.out.print("Introduce un número (0 para terminar): ");
					numero = sc.nextInt();
				}

				System.out.println("Valores recibidos: " + cantidad);
				System.out.println("Múltiplos de 3 o 5 menores que 7: " + especiales);
				break;

			case 2:
				// ---------- VOCAL O DÍGITO ----------
				System.out.print("Introduce un carácter: ");
				char c = sc.next().charAt(0); // cogemos solo la primera letra escrita

				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I'
						|| c == 'O' || c == 'U') {
					System.out.println("Es una vocal.");
				} else if (c >= '0' && c <= '9') {
					System.out.println("Es un dígito numérico.");
				} else {
					System.out.println("No es ni vocal ni dígito.");
				}
				break;

			case 3:
				// ---------- CÓDIGO SECRETO ----------
				boolean acertado = false;
				int intento;

				// Máximo 5 intentos; paramos antes si acierta
				for (int i = 1; i <= 5 && !acertado; i++) {
					System.out.print("Intento " + i + " de 5. Adivina el número (1-10): ");
					intento = sc.nextInt();

					if (intento == SECRETO) {
						acertado = true;
					}
				}

				if (acertado) {
					System.out.println("ACIERTO");
				} else {
					System.out.println("FALLO");
				}
				break;

			case 4:
				System.out.println("Fin del programa.");
				break;

			default:
				System.out.println("Opción no válida.");
			}

		} while (opcion != 4);

		sc.close();
	}
}
