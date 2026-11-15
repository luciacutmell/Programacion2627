package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej6_asteriscos {

	public static void main(String[] args) {
//		Realiza un programa que lea un número y a continuación escriba 
//		el carácter “*” tantas veces igual al valor numérico leído. 
//		En aquellos casos en que el valor leído no sea positivo 
//		se deberá escribir un único asterisco. 
//		dame un número: 5
//		*****

		Scanner sc = new Scanner(System.in);

		System.out.print("dame un número: ");
		int numero = sc.nextInt();

		// Si no es positivo, se escribe un único asterisco
		if (numero <= 0) {
			System.out.print("*");
		} else {
			for (int i = 1; i <= numero; i++) {
				System.out.print("*");
			}
		}

		sc.close();
	}

}
