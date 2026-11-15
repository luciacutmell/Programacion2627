package ud3.ListadoEj3;

public class Eje13_paresImpares {

	public static void main(String[] args) {
		// Obtener un listado de los números pares entre -20 y 0
		// y a partir del 0 un listado de los números impares entre 1 y 21.
//		-6
//		-4
//		-2
//		0
//		1
//		3
//		5
//		7
		for (int i = -20; i <= 21; i++) {
			if (i >= -20 && i <= 0) {
				System.out.println(i);
				i++;

			}else {
				i=i+1;
				System.out.println(i);
			}

		}

	}

}
