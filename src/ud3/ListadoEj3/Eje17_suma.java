package ud3.ListadoEj3;

import java.util.Scanner;

public class Eje17_suma {

	public static void main(String[] args) {
//		Crear un programa que solicite y vaya sumando los números introducidos 
//		por teclado hasta que se introduzca el valor 0. 
//		Al finalizar debe mostrar el total de números introducidos y la suma. 
//
//		introduce un número
//		5
//		introduce un número
//		4
//		introduce un número
//		6
//		introduce un número
//		0
//		Se han introducido 3 números que suman: 15
		
		Scanner sc = new Scanner(System.in);
        int numero;
        int contador = 0;
        int suma = 0;

        do {
            System.out.println("introduce un número");
            numero = sc.nextInt();

            if (numero != 0) {
                contador++;
                suma += numero;
            }
        } while (numero != 0);

        System.out.println("Se han introducido " + contador + " números que suman: " + suma);

        sc.close();
    }
}
		
		
