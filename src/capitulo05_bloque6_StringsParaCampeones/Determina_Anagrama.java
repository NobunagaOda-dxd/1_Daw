package capitulo05_bloque6_StringsParaCampeones;

import java.util.Scanner;

public class Determina_Anagrama {
	
//	2.- :Anagramas Escribe un programa que determine si dos cadenas dadas son anagramas (contienen los mismos caracteres pero en un orden diferente).

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String str;
		String str2;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		System.out.print("Introduce una palabra = ");
		str2 = sc.nextLine();
		
		String str1 = CambioDeMayusculasAMinusculas(str);
		 str2 = CambioDeMayusculasAMinusculas(str2);

		ResuelveAnagrama(str1 , str2);
		CambioDeMayusculasAMinusculas(str);
		
		boolean esAnagrama = ResuelveAnagrama(str1 , str2);
		
		if (esAnagrama) {
			System.out.println("Es un Anagrama");
		}
		else if (esAnagrama == false) {
			System.out.println("No es un Anagrama");
		}
		
	}
	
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
	
	/**
	 * 
	 * @param str1
	 * @return
	 */
	
	
	public static boolean ResuelveAnagrama(String str1 , String str2) {
		boolean esAnagrama = true;
		
		for (int i = 0; i < str2.length(); i++) {
			char actual = str2.charAt(i);
			if (str1.indexOf(actual) == -1) {
				esAnagrama = false;
				break;
				
				
			}
		}
		
		for (int i = 0; i < str1.length(); i++) {
			char actual = str1.charAt(i);
			if (str2.indexOf(actual) == -1) {
				esAnagrama = false;
				break;
				
				
			}
		}
		
		 return esAnagrama;

	}
	
	/**
	 * 
	 */
	
}