package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej8_pramide {

	public static void main(String[] args) {
//		Realiza un programa que pida un número y construya por pantalla su pirámide. 
//		
//		dime un numero
//		3
//		  *
//		  **
//	      ***
//		 ****
//		 *****
		
		Scanner sc = new Scanner(System.in);

		System.out.println("dime un numero");
		int n = sc.nextInt();

		// Cada vuelta del bucle externo es una fila de la pirámide
		for (int fila = 1; fila <= n; fila++) {

			// Primero escribimos los espacios de la izquierda
			for (int espacios = 1; espacios <= n - fila; espacios++) {
				System.out.print(" ");
			}

			// Después escribimos los asteriscos
			for (int asteriscos = 1; asteriscos <= 2 * fila - 1; asteriscos++) {
				System.out.print("*");
			}

			// Salto de línea para pasar a la siguiente fila
			System.out.println();
		}

		sc.close();

	}

}
