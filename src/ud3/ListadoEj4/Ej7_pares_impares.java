package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej7_pares_impares {

	public static void main(String[] args) {
//		Realiza un programa que pida dos números enteros A y B, 
//		siendo B mayor que A. 
//		Luego visualiza los números desde A hasta B 
//		e indicar cuantos hay que sean pares
//		
//		dime un numero
//		5
//		dime un número mayor al anterior
//		11
//		5 6 7 8 9 10 11
//		La cantidad de pares son: 3
		
		
		Scanner sc = new Scanner(System.in);
		int pares = 0;

		System.out.println("dime un numero");
		int a = sc.nextInt();

		System.out.println("dime un número mayor al anterior");
		int b = sc.nextInt();

		// Si B no es mayor que A, se vuelve a pedir
		while (b <= a) {
			System.out.println("Debe ser mayor que " + a + ". Inténtalo de nuevo:");
			b = sc.nextInt();
		}

		// Mostramos los números de A a B y contamos los pares
		for (int i = a; i <= b; i++) {
			System.out.print(i + " ");
			if (i % 2 == 0) {
				pares++;
			}
		}

		System.out.println();
		System.out.println("La cantidad de pares son: " + pares);

		sc.close();
	}

}
