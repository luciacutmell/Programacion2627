package ud3.ListadoEj4;

import java.util.Scanner;

public class Ej1_multiplos3 {

	public static void main(String[] args) {
		// Realiza un programa que cuente los múltiplos de 3 
		//desde el 1 hasta un número que introducimos por teclado. 
//		dime un número: 13
//		cantidad de multiplos de 3 :4

	        Scanner sc = new Scanner(System.in);
	        int numero;
	        int contador = 0;

	        System.out.print("dime un número: ");
	        numero = sc.nextInt();

	        for (int i = 1; i <= numero; i++) {
	            if (i % 3 == 0) {
	                contador++;
	            }
	        }

	        System.out.println("cantidad de multiplos de 3 :" + contador);

	        sc.close();
	    
	}

}
