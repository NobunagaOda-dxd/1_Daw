package capitulo05_bloque6_StringsParaCampeones;

import java.util.Iterator;
import java.util.Scanner;

public class Rotacion_de_cadenas {
//	4.- Rotación de cadenas: Escribe un programa que determine si una cadena es una rotación de otra. Por ejemplo, "abcde" es una rotación de "cdeab".
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String str;
		String str1;
		
		System.out.print("Introduce la primera cadena = ");
		str = sc.nextLine();
		System.out.println();
		System.out.print("Introduce la cadena que quieres comprobar si es rotacion = ");
		str1 = sc.nextLine();
		
		System.out.println();
		
		RotaciondeCademas(str1);
		comparaciondecadenas(str , str1);
		
		str = CambioDeMayusculasAMinusculas(str);
		str1 = CambioDeMayusculasAMinusculas(str1);
		
		
		
		boolean esrota = comparaciondecadenas(str, str1);
		
		if (esrota) {
			System.out.println("Tus cadenas son rotacion");
		}
		
		else {
			System.out.println("Tus cadenas no son rotacion");
		}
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
	
	/**
	 * 
	 * @param str
	 * @param str1
	 * @return
	 */
	
	
	
	
	
	 public static boolean comparaciondecadenas(String str, String str1) {
	        if (str.length() != str1.length()) return false;

	        String doble = str + str;
	        return doble.contains(str1);
	    }

	
	
	
//	public static boolean comparaciondecadenas (String str , String str1) {
//		boolean es = false;
//		
//	if (str.length() == str1.length()) {		
//		for (int i = 0; i < str.length();i++) {
//			str1 = RotaciondeCademas(str1);
//			es = true;
//			for (int j = 0 ; j < str1.length(); j++) {
//				if (str1.charAt(j) != str.charAt(j)) {
//					es = false;
//					break;
//				}
//
//				if (es == true) {
//					return es;
//				}
//				
//			}
//			
//		}
//	 }
//		
//		return es;
//		
//	}
	
	public static String RotaciondeCademas (String str1) {
		
		char guarda = str1.charAt(str1.length()-1);
		String nueva = "";
		char letra;
		nueva += guarda;
		for (int i = 0; i < str1.length(); i++) {
			letra = str1.charAt(i);
			nueva += letra;
		}
		return nueva;
	}
	
}
