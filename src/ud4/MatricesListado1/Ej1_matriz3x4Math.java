package ud4.MatricesListado1;

public class Ej1_matriz3x4Math {

	public static void main(String[] args) {

		// 3 filas - 4 columnas
		int[][] valores = new int[3][4];

		// se recorre filas
		for (int i = 0; i < valores.length; i++) {

			// se recorre columnas
			for (int j = 0; j < valores[0].length; j++) {
				valores[i][j] = (int) (1 + Math.random() * (12 - 1 + 1));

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
