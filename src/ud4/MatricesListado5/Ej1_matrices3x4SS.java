package ud4.MatricesListado5;

public class Ej1_matrices3x4SS {

	public static void main(String[] args) {
		// 3 filas - 4 columnas
		int[][] valores = new int[3][4];

		int min = 1;

		// se recorre filas
		for (int i = 0; i < valores.length; i++) {

			// se recorre columnas
			for (int j = 0; j < valores[0].length; j++) {
				valores[i][j] = min;
				min++;

			}
		}

		for (int i = 0; i < valores.length; i++) {

			for (int j = 0; j < valores[0].length; j++) {
				System.out.print(valores[i][j] + "\t");

			}
			System.out.println();
		}

	}

}
