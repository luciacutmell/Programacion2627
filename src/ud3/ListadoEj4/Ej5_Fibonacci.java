package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej5_Fibonacci {

	public static void main(String[] args) {
//		Realiza un programa que permita al usuario pasar N números enteros positivos 
//		(donde N también es pasado por el usuario). 
//		Para cada número pasado, el programa deberá determinar: 
//			 Si es primo. 
//			 Si es perfecto (la suma de sus divisores propios es igual al número). 
//			 Si pertenece a la secuencia de Fibonacci. 
//			1 Al finalizar el análisis, el programa debe mostrar: 
//				 Cuántos números son primos.  Cuántos son perfectos. 
//				 Cuántos pertenecen a la serie de Fibonacci. 
//				Finalmente, debe permitir al usuario elegir (mediante un menú) si desea:
//					a. Volver a analizar una nueva lista de números. b. Salir del programa. 

		Scanner sc = new Scanner(System.in);
		String opcion;

		do {
			int primos = 0;
			int perfectos = 0;
			int fibonacci = 0;

			System.out.println("¿Cuántos números quieres analizar?");
			int n = sc.nextInt();

			for (int i = 1; i <= n; i++) {
				System.out.println("Dime un número positivo:");
				int numero = sc.nextInt();

				// ¿Es primo?
				boolean esPrimo = true;
				if (numero < 2) {
					esPrimo = false;
				}
				for (int j = 2; j < numero; j++) {
					if (numero % j == 0) {
						esPrimo = false;
					}
				}

				// ¿Es perfecto?
				int suma = 0;
				for (int j = 1; j < numero; j++) {
					if (numero % j == 0) {
						suma = suma + j;
					}
				}
				boolean esPerfecto = false;
				if (suma == numero) {
					esPerfecto = true;
				}

				// ¿Es de Fibonacci?
				int a = 0;
				int b = 1;
				while (b < numero) {
					int siguiente = a + b;
					a = b;
					b = siguiente;
				}
				boolean esFibonacci = false;
				if (b == numero) {
					esFibonacci = true;
				}

				// Sumamos a los contadores
				if (esPrimo) {
					primos++;
				}
				if (esPerfecto) {
					perfectos++;
				}
				if (esFibonacci) {
					fibonacci++;
				}
			}

			System.out.println("Números primos: " + primos);
			System.out.println("Números perfectos: " + perfectos);
			System.out.println("Números de Fibonacci: " + fibonacci);

			// Menú
			System.out.println("a. Analizar una nueva lista de números");
			System.out.println("b. Salir");
			opcion = sc.next();

		} while (opcion.equals("a"));

		System.out.println("Programa finalizado");
		sc.close();
	}
}
