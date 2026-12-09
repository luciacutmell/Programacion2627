package ud4.MatricesListado6;

import java.util.Scanner;

public class Ej7_ {

	public static void main(String[] args) {
//		7. PIDE UN NÚMERO E INDICA SI ESTÁ EN LA MATRIZ, CUÁNTAS VECES APARECE Y EN QUÉ
//		POSICIONES.
//		MATRIZ:
//		1 2 3
//		4 2 6
//		7 8 2
//		BUSCAR: 2 -> APARECE 3 VECES: (0,1), (1,1), (2,2)
//		BUSCAR: 5 -> NO SE ENCUENTRA EN LA MATRIZ

		Scanner entrada = new Scanner(System.in);

		int numero;
		int cont = 0;

		int matriz[][] = { { 1, 2, 3 }, { 2, 3, 4 }, { 3, 4, 5 } };

		System.out.println("Indicame el número que deseas BUSCAR");
		numero = entrada.nextInt();

		for (int i = 0; i < matriz.length; i++) {
			for (int x = 0; x < matriz[0].length; x++) {
				if(numero == matriz[i][x]) {
					cont++;
				}
			}	
		}	
		if(cont>0) {
			System.out.println(numero+" aparece "+cont+" veces");		
		}else {
			System.out.println("No aparece ese número");
		}


		entrada.close();

	}

}
