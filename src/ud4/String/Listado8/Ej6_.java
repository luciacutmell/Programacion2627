package ud4.String.Listado8;

public class Ej6_ {

	public static void main(String[] args) {
//		6. Crea un programa que muestre cada una de las letras de una frase en una
//		línea, exceptuando los espacios. Probar con "Este es el Ejercicio 5". El
//		resultado debe mostrar:
//		E
//		s
//		t
//		e
//		e
//		s
//		e
//		l
//		e
//		j
//		e
//		r
//		c
//		i
//		c
//		i
//		o
//		5
		
		String frase = "Este es el Ejercicio 5";
		String[] resul;
		
		resul=frase.split("");
		for(int i =0 ; i<resul.length;i++) {
			System.out.println(resul[i]);
		
		}

	}

}
