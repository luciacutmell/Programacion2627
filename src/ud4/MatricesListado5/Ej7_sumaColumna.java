package ud4.MatricesListado5;

public class Ej7_sumaColumna {

	public static void main(String[] args) {
		// Muestra la suma de cada columna

		int[][] numeros = new int[4][4];
		int suma = 0, colum1, colum2;

		for (int i = 0; i < numeros.length; i++) {

			for (int x = 0; x < numeros[0].length; x++) {
				numeros[i][x] = (int) (1 + Math.random() * (10 - 1 + 1));
				System.out.print(numeros[i][x] + "  ");
			}
			System.out.println();
		}

		for (int j = 0; j < numeros[0].length; j++) {

			for (int z = 0; z < numeros.length; z++) {
				suma = suma + numeros[z][j];
			}
			System.out.println("La suma de la columa " + j + " es " + suma);
			suma = 0;
		}
	}

}
