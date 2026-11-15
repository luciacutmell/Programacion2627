package LuciaR_CutipaM;

import java.util.Scanner;

public class LaboratorioMatematico {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		// VARIABLES ENTERAS//
		// CASE 1
		int opcion, num, mitad, resto, op, num_pensado;
		int divisores = 0, contador = 0, anterior = 2, sumaA = 0, sumaB = 0, binario = 0, posicion = 1, minimo = 1,
				maximo = 1000;

		// --MENU--//
		System.out.println("========= LABORATORIO MATEMÁTICO =========");
		System.out.println("1. Rombo de asteriscos");
		System.out.println("2. Primos gemelos");
		System.out.println("3. Secuencia de Collatz");
		System.out.println("4. Números amigos");
		System.out.println("5. Decimal a binario ");
		System.out.println("6. Adivino tu número");
		System.out.println("0. Salir");
		System.out.println();
		System.out.println("Indica la opción:");
		opcion = entrada.nextInt();

		switch (opcion) {

//		1. Rombo de asteriscos 
//		El usuario pasará por teclado un número impar entre 1 y 15 
//		y se deberá dibujar un rombo con esa altura. 

		// ESTE NO PUDE REALIZARLO COMPLETO
		case 1:
			System.out.println("Escogiste Rombo de asteriscos");
			System.out.println("Ingresa un número impar entre el 1 y el 15");
			num = entrada.nextInt();

			if (num > 0 && num <= 15 && num % 2 != 0) {
				System.out.println("Se hará un rombo de una altura de: " + num + " Asteriscos");
				mitad = (num / 2) + 1;

				/* MITAD DEL ROMBO */

				for (int i = 1; i <= mitad; i++) {
					for (int x = 0; x <= (mitad - i); x++) {
						System.out.print(" ");
					}
					for (int y = 1; y <= (2 * i - 1); y++) {
						System.out.print("*");
					}
					System.out.println();
				}

			} else {
				System.out.println("Has introducido un valor erróneo");
			}
			break;

//			2. Primos gemelos En matemáticas, 
//			los primos gemelos son pares de números primos que se diferencian exactamente en 2. 
//			Algunos ejemplos son:
//			(3, 5)      (5, 7)       (41, 43)       (59, 61)     
//			(11, 13)      (17, 19)       (29, 31)       
//			Para resolver este algoritmo, pide un número N ≥ 2 
//			y muestra todas las parejas de primos gemelos (p, p+2)
//			con p+2 ≤ N, y cuántas hay. Pista: no hace falta recorrer los números dos veces. 		

		case 2:
			System.out.println("Escogiste Primos Gemelos");
			System.out.println("Ingresa un número mayor o igual a 2:");
			num = entrada.nextInt();

			for (int i = 3; i <= num; i++) {

				divisores = 0;

				for (int j = 2; j <= i; j++) {
					if (i % j == 0) {
						divisores++;
					}
				}

				if (divisores == 1) {
					if (i - anterior == 2) {
						System.out.println("(" + anterior + ", " + i + ")");
						contador++;
					}
					anterior = i;
				}
			}

			System.out.println("Hay " + contador + " parejas de primos gemelos.");

			divisores = 0;

			for (int j = 2; j <= num; j++) {
				if (num % j == 0) {
					divisores++;
				}
			}

			if (divisores == 1) {
				System.out.println(num + " SI ES PRIMO");
			} else {
				System.out.println(num + " NO ES PRIMO");
			}

			break;

//		    3. Secuencia de Collatz La secuencia de Collatz (o problema 3n + 1) 
//			se construye a partir de un número entero positivo n aplicando repetidamente esta regla:
//				 Si n es par, se divide entre 2: n → n / 2 
//				 Si n es impar, se multiplica por 3 y se suma 1: n → 3n + 1 
//				Se repite hasta llegar a 1 (a partir de ahí se entra en el ciclo 1 → 4 → 2 → 1).
//				La conjetura de Collatz afirma que, empieces por el número que empieces, 
//				siempre acabarás llegando a 1. 
//				Ejemplo con n = 6: 6 → 3 → 10 → 5 → 16 → 8 → 4 → 2 → 1 
//				Ejemplo con n = 7: 7 → 22 → 11 → 34 → 17 → 52 → 26 → 13 → 40 → 20 → 10 → 5 → 16 → 8 → 4 → 2 → 1 
//				Para resolver dicho algoritmo, pide un número n > 0. 
//				Aplicas las reglas de par o impar indicadas anteriormente hasta llegar a 1. 
//				Muestra la secuencia, el número de pasos y el valor máximo alcanzado. 
//				Ampliación (+0.5): dado N, indica qué número entre 1 y N genera la secuencia más larga.
		case 3:

			System.out.println("Escogiste Secuencia de Collatz");
			System.out.println("Indicame un número");
			num = entrada.nextInt();
			if (num <= 0) {
				System.out.println("Has puesto un número erróneo tiene que ser un valor positivo y mayor que 0");
				num = entrada.nextInt();

			}
			while (num != 1) {
				if (num > 0 && num % 2 == 0) {
					num = num / 2;
					contador++;
				} else {
					num = (num * 3) + 1;
					contador++;
				}
				System.out.print(" " + num + " ");

			}
			System.out.println();
			System.out.println("Se realizó una secuencia de " + contador + " números");

			break;

//			4. Números amigos Los números amigos son una pareja de números enteros positivos
//			(a, b), distintos entre sí, tales que la suma de los divisores propios de cada uno
//			es igual al otro número. 
//			Los divisores propios de un número son todos sus divisores positivos 
//			excluyendo el propio número (el 1 sí cuenta).
//			Ejemplo clásico: (220, 284) los números 220 y 284 son números amigos. 
//			 Divisores propios de 220: 1, 2, 4, 5, 10, 11, 20, 22, 44, 55, 110 → suma = 284 
//			 Divisores propios de 284: 1, 2, 4, 71, 142 → suma = 220 
//			Otras parejas conocidas: (1184, 1210), (2620, 2924), (5020, 5564), (6232, 6368). 
//			Para resolver este algoritmo, pide un límite N y muestra todas las parejas (a, b)
//			con a < b y a < N. 			

		case 4:
			System.out.println("Escogiste Números Amigos");
			System.out.println("Ingresa un número:");
			num = entrada.nextInt();

			System.out.println("Hay " + contador + " parejas de números amigos.");

			break;

//			5. Decimal a binario Dado un entero que pasará el usuario por teclado, 
//			debemos mostrar su representación binaria correctamente ordenada. 
//			Por ejemplo, 13 → 1101 
//			Pista: ¿qué pasa si empiezas por la potencia de 2 más grande que cabe en n, 
//			es decir, intentar empezar por el bit más significativo, 
//			el de la izquierda, para que los dígitos salgan ya en el orden correcto 
//			y se puedan imprimir directamente. 
		case 5:
			System.out.println("Escogiste Decimal a Binario");
			System.out.println("Ingresa un número entero:");
			num = entrada.nextInt();

			int[] bits = new int[10];

			for (int i = 0; i < 10; i++) {
				bits[i] = num % 2;
				num = num / 2;
			}

			System.out.print("En binario es: ");
			for (int i = 9; i >= 0; i--) {
				System.out.print(bits[i]);
			}
			System.out.println();

			break;

//			6. Adivino tu número El usuario piensa un número del 1 al 1000. 
//			El programa intenta adivinarlo y tras cada intento el usuario responde 1
//			(mi número es mayor), 2 (es menor) o 3 (¡acertaste!).
//			El programa debe acertar en 10 intentos como máximo y mostrar cuántos ha necesitado.
//			Si las respuestas son incoherentes (el rango se queda vacío), 
//			debe detectarlo y avisar de que el usuario ha hecho trampa. 			
		case 6:
			System.out.println("Escogiste Adivino tu número");
			System.out.println("Piensa un número del 1 al 1000 e introdúcelo:");
			num_pensado = entrada.nextInt();

			for (int i = 1; i <= 10; i++) {

				num = (minimo + maximo) / 2;
				System.out.println("Intento " + i + ": ¿Es " + num + " el num que pensaste?");
				System.out.println("1 = mi número es mayor, 2 = es menor, 3 = acertaste");
				op = entrada.nextInt();

				if (op == 3) {
					if (num == num_pensado) {
						System.out.println("¡Acerte en " + i + " intentos!");
					} else {
						System.out.println("¡Has hecho trampa! Tu número no es " + num);
					}
					break;
				} else if (op == 1) {
					minimo = num + 1;
				} else if (op == 2) {
					maximo = num - 1;
				}

				if (minimo > maximo) {
					System.out.println("¡Has hecho trampa! Tus respuestas son incoherentes.");
					break;
				}
			}
			break;
//		SALIR DEL PROGRAMA			
		case 0:
			System.out.println("--Saliendo del programada--");

			break;

//		CUALQUIER OTRO NÚMERO DARÁ ERROR
		default:
			System.out.println("Marcaste una opción errónea");
			break;
		}
		entrada.close();
	}
}
