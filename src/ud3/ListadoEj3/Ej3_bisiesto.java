package ud3.ListadoEj3;

import java.util.Scanner;

public class Ej3_bisiesto {

	public static void main(String[] args) {
//		Escribe un programa que lea un año e indique si es bisiesto, 
//		teniendo en cuenta que un año es bisiesto si: 
//			 es un número divisible por 4 pero no es divisible por 100 
//			 si es divisible por 400.

		Scanner entrada = new Scanner(System.in);
		int anio;
		boolean bisiesto = true;

		System.out.println("Indicame el año: ");
		anio = entrada.nextInt();

		if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
			bisiesto = true;
		} else {
			bisiesto = false;
		}

		if (bisiesto) {
			System.out.println("El " + anio + " es bisiesto");
		} else {
			System.out.println("El " + anio + " no es bisiesto");

		}
		;

		entrada.close();
	}

}
