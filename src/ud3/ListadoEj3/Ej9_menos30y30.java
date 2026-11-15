package ud3.ListadoEj3;

public class Ej9_menos30y30 {

	public static void main(String[] args) {
//		Obtener un listado de todos los números del -30 al 30.  
//		Para los números que se encuentren entre 0 y 8 sólo aparecerán los pares. 
//		-4
//		-3
//		-2
//		-1
//		0
//		2
//		4
//		6
//		8
//		9
//		10
//		11
//		12
//		13
		for (int i = -30; i <= 30; i++) {
			if (i >= 0 && i <= 8) {
				if (i % 2 == 0) {
					System.out.println(i);
				}
			} else {
				System.out.println(i);
			}
		}
	}

}
