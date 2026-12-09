package ud4.MatricesListado6;

public class Ej3_ {

	public static void main(String[] args) {
//		3. Genera la traspuesta de una matriz (las filas pasan a ser columnas).
//		Original (2x3): Resultado (3x2):
//		1 2 3				 1 4
//		4 5 6 				 2 5
//		 				 	 3 6

		int array[][] = new int[2][3];

		for (int i = 0; i < array.length; i++) {
			for (int x = 0; x < array.length; x++) {
				array[i][x] = x+1;
			}
			
		}

		for (int i = 0; i < array.length; i++) {
			for (int x = 0; x < array.length; x++) {
				System.out.println(array[i][x]);
			}
			System.out.println();
		}

	}

}
