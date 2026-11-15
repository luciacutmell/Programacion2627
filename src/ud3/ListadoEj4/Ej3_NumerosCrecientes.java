package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej3_NumerosCrecientes {

	public static void main(String[] args) {
//		Realiza un programa que lea y acepte únicamente aquellos que sean mayores
//		que el último dado.
//		La introducción de números finaliza con la introducción de un 0.
//		Al final se mostrará: El total de números introducidos, excluido el 0.
//		El total de números fallados.
//
//		dime un número inicial
//		20
//		dime un número
//		21
//		dime un número
//		8
//		Fallo es menor
//		Dime un número
//		15
//		dime un número
//		0
//		total de números introducidos: 4
//		números fallados: 1

		Scanner sc = new Scanner(System.in);
		int ultimo;
		int numero;
		int total = 0;
		int fallos = 0;

		System.out.println("dime un número inicial");
		ultimo = sc.nextInt();

		if (ultimo != 0) {
			total++;

			System.out.println("dime un número");
			numero = sc.nextInt();

			while (numero != 0) {
				total++;

				if (numero <= ultimo) {
					System.out.println("Fallo es menor");
					fallos++;
				}

				ultimo = numero;

				System.out.println("dime un número");
				numero = sc.nextInt();
			}
		}

		System.out.println("total de números introducidos: " + total);
		System.out.println("números fallados: " + fallos);

		sc.close();
	}

}