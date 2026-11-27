package ud4.ArraysListado4;

public class Ej9_ArrayReves {

	public static void main(String[] args) {
//		9. Invierte el orden de todos los elementos del array sin crear otro array auxiliar.
//		Original: [1, 2, 3, 4, 5]
//		Resultado: [5, 4, 3, 2, 1]

		int num[] = new int[] { 1, 2, 3, 4, 5 };
		int reves = 0;
		// mostrar normal
		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		System.out.println();
		// mostrar al reves
		for (int i = 0; i < num.length / 2; i++) {
			reves = num[i];
			num[i] = num[num.length - 1 - i];
			num[num.length - 1 - i] = reves;
		}

		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}

	}

}
