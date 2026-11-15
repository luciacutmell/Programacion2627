package ud3.ListadoEj3;

public class Ej8_cinco {

	public static void main(String[] args) {
//		Obtener un listado con los números del 1 al 10. 
//		En la posición del cinco en lugar de salir el número ha de salir 
//		la palabra ‘CINCO’. 
//		1
//		2
//		3
//		4
//		CINCO
//		6
//		7
//		8
//		9
//		10

		int num;

		for (int i = 0; i <= 10; i++) {
			if (i == 5) {
				System.out.println("CINCO");
			} else {
				System.out.println(i);
			}
		}
	}
}