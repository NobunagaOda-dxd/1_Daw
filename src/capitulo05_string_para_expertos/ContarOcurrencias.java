package capitulo05_string_para_expertos;

import java.util.Scanner;

public class ContarOcurrencias {
//	3.- Contar ocurrencias .Crea un método que cuente cuántas veces aparece una subcadena en una cadena dada.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		String str1 = CambioDeMayusculasAMinusculas(str);
		
		contarOcurrencias(str1);
		CambioDeMayusculasAMinusculas(str);
		
		int numerodeocurrencias = contarOcurrencias(str1);
		
		System.out.print("Tu numero de ocurrencias es =  " + numerodeocurrencias);
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	
	public static String CambioDeMayusculasAMinusculas(String str) {
		char [] cuenta =  str.toCharArray();
		
		for (int i = 0; i < cuenta.length; i++) {
			char c = cuenta[i];
			if (c >= 65 && c <= 90 ) {
				cuenta[i] = (char) (c + 32);
			}
		}
		
		return new String(cuenta);
	}	

	
	public static int contarOcurrencias(String str1) {
		int contador = 0;
		String subcadena = "ola";
		
		for (int i = 0; i < str1.length() -2 ; i++) {
			
			char c1 = str1.charAt(i);
            char c2 = str1.charAt(i + 1);
            char c3 = str1.charAt(i + 2);
            
			 if (c1 == 'o' && c2 == 'l' && c3 == 'a') {
				contador++;
			}
		}
		 return contador;

	}
}	
