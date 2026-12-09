package ud4.String.Listado8;

public class Ej4_concString {

	public static void main(String[] args) {
//		4. Crea cuatro String con los valores "uno", "dos", "tres" y "cuatro".
//		A partir de estos String crear otro que contenga "uno, dos, tres y cuatro".

		String uno = "uno", dos = "dos", tres = "tres", cuatro = "cuatro", total;

		total = uno.concat(" "+dos+" ").concat(tres+" ").concat(cuatro);
		System.out.println(total);
	}

}
