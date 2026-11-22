package Ex1Ev;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// ================= PARTE 1: LOS TRES ARRAYS =================

		int[] ejercicio = new int[5]; // minutos
		double[] agua = new double[5]; // litros
		double[] suenio = new double[5]; // horas

		// Los días en el orden del enunciado
		String[] dias = { "lunes", "martes", "miércoles", "jueves", "viernes" };

		// Rellenamos los arrays con valores aleatorios (fórmulas del enunciado)
		for (int i = 0; i < 5; i++) {
			ejercicio[i] = (int) (Math.random() * (180 + 1));
			agua[i] = Math.random() * (5 + 1);
			suenio[i] = Math.random() * (24 + 1);
		}

		// Mostramos los arrays (%.2f = 2 decimales)
		System.out.print("ejercicio -> ");
		for (int i = 0; i < 5; i++) {
			System.out.print(ejercicio[i] + "\t");
		}
		System.out.print("\nagua      -> ");
		for (int i = 0; i < 5; i++) {
			System.out.printf("%.2f\t", agua[i]);
		}
		System.out.print("\nsueño     -> ");
		for (int i = 0; i < 5; i++) {
			System.out.printf("%.2f\t", suenio[i]);
		}
		System.out.println();

		// ---------- Día con menos ejercicio ----------
		int posMenor = 0; // suponemos que el menor es el primer día
		for (int i = 1; i < 5; i++) {
			if (ejercicio[i] < ejercicio[posMenor]) {
				posMenor = i; // encontramos uno menor, guardamos su posición
			}
		}

		// ---------- Promedio de agua ----------
		double sumaAgua = 0;
		for (int i = 0; i < 5; i++) {
			sumaAgua = sumaAgua + agua[i];
		}
		double promedioAgua = sumaAgua / 5;

		// ---------- Días con buen descanso (>= 6 h) ----------
		int diasDescanso = 0;
		for (int i = 0; i < 5; i++) {
			if (suenio[i] >= 6) {
				diasDescanso++;
			}
		}

		// ---------- Días realmente saludables (los 3 criterios a la vez) ----------
		int diasSaludables = 0;
		for (int i = 0; i < 5; i++) {
			if (ejercicio[i] >= 20 && agua[i] >= 1.5 && suenio[i] >= 7) {
				diasSaludables++;
			}
		}

		System.out.println("\n* * * HÁBITOS SALUDABLES * * *");
		System.out.println("El día que ha realizado menos ejercicio es el " + dias[posMenor]);
		System.out.printf("El promedio de agua bebida es de %.2f litros\n", promedioAgua);
		System.out.println(diasDescanso + " días ha dormido al menos 6 horas");
		System.out.println("De los 5 días, " + diasSaludables + " han sido saludables");

		// ================= PARTE 2: LA MATRIZ 3x5 =================

		// Fila 0 = ejercicio, fila 1 = agua, fila 2 = sueño
		double[][] matriz = new double[3][5];

		// Copiamos cada array en su fila
		for (int col = 0; col < 5; col++) {
			matriz[0][col] = ejercicio[col];
			matriz[1][col] = agua[col];
			matriz[2][col] = suenio[col];
		}

		// Mostramos la matriz
		System.out.println("\n\t\tLunes\tMartes\tMiércoles\tJueves\tViernes");
		String[] habitos = { "ejercicio", "agua", "sueño" };
		for (int fila = 0; fila < 3; fila++) {
			System.out.print(habitos[fila] + "\t");
			for (int col = 0; col < 5; col++) {
				System.out.printf("%.2f\t\t", matriz[fila][col]);
			}
			System.out.println();
		}

		// ---------- Puntos por día ----------
		int[] puntos = new int[5]; // puntos totales de cada día
		for (int col = 0; col < 5; col++) {
			int total = 0;

			// Ejercicio (fila 0): >= 60 -> 3 puntos, si no 1
			if (matriz[0][col] >= 60) {
				total = total + 3;
			} else {
				total = total + 1;
			}

			// Agua (fila 1): >= 2 -> 3 puntos, si no 1
			if (matriz[1][col] >= 2) {
				total = total + 3;
			} else {
				total = total + 1;
			}

			// Sueño (fila 2): >= 8 -> 3 puntos, si no 1
			if (matriz[2][col] >= 8) {
				total = total + 3;
			} else {
				total = total + 1;
			}

			puntos[col] = total;
		}

		// Mostramos los puntos y buscamos el día más saludable
		int posMejor = 0;
		System.out.println("\nPuntos por día:");
		for (int col = 0; col < 5; col++) {
			System.out.println(dias[col] + ": " + puntos[col] + " puntos");
			if (puntos[col] > puntos[posMejor]) {
				posMejor = col;
			}
		}
		System.out.println("El día más saludable es el " + dias[posMejor]);

		// ---------- Desplazamiento de una fila ----------
		System.out.print("\n¿Qué fila quieres modificar? (0=Ejercicio, 1=Agua, 2=Sueño): ");
		int f = sc.nextInt();
		System.out.print("Dirección (1=Izquierda, 2=Derecha): ");
		int dir = sc.nextInt();

		if (dir == 1) {
			// IZQUIERDA: guardamos el primero, movemos todos hacia atrás
			double primero = matriz[f][0];
			for (int col = 0; col < 4; col++) {
				matriz[f][col] = matriz[f][col + 1];
			}
			matriz[f][4] = primero; // el primero pasa al final
		} else if (dir == 2) {
			// DERECHA: guardamos el último, movemos todos hacia delante
			double ultimo = matriz[f][4];
			for (int col = 4; col > 0; col--) {
				matriz[f][col] = matriz[f][col - 1];
			}
			matriz[f][0] = ultimo; // el último pasa al principio
		}

		// Mostramos la fila actualizada
		System.out.print("Fila actualizada: ");
		for (int col = 0; col < 5; col++) {
			System.out.printf("%.2f\t", matriz[f][col]);
		}
		System.out.println();

		sc.close();
	}

}
