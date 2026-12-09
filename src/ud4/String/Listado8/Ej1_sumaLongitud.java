package ud4.String.Listado8;

public class Ej1_sumaLongitud {

	public static void main(String[] args) {
//		1. Obtener la suma de la longitud de estas tres palabras: "coche",
//		"locomotora","camión".

		String primera = "coche", segunda = "locomotora", tercera = "camión";
		int longitud = 0;
		
		longitud = primera.length()+segunda.length()+tercera.length();

		System.out.println(longitud);
		
	}

}
