package ud4.ArraysListado4;

public class Eje12_ {

	public static void main(String[] args) {
//		12.Intercambia los elementos consecutivos de dos en dos.
//		Original: [1, 2, 3, 4, 5, 6]
//		Resultado: [2, 1, 4, 3, 6, 5]
		int cambio=0;
		int num[] = new int[] {1, 2, 3, 4, 5, 6};
		
		for(int i = 0; i<num.length; i++) {
			if(i%2!=0) {
				i++;
//				num[i]=cambio;
//				num[cambio]=num[i];
				
			}
			System.out.println(num[i]);
		}
		

	}

}
