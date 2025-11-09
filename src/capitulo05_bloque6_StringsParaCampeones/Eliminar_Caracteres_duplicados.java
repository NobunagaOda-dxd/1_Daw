package capitulo05_bloque6_StringsParaCampeones;

import java.util.Scanner;

public class Eliminar_Caracteres_duplicados {

//	1.- Eliminar caracteres repetidos: Escribe un programa que elimine los caracteres duplicados de una cadena.
//	En realidad, debes crear una nueva cadena en la que no existan los caracteres duplicados. 
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		String str1 = CambioDeMayusculasAMinusculas(str);
		
		EliminarCaracteresDuplicados(str1);
		CambioDeMayusculasAMinusculas(str);
		
		String resultado = EliminarCaracteresDuplicados(str1);
		
		System.out.print("Tu cadena sin caracteres duplicados = " + resultado);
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
	
	public static String EliminarCaracteresDuplicados(String str1) {
		String resultado = "";
		
		for (int i = 0; i < str1.length(); i++) {
			char actual = str1.charAt(i);
			 if (resultado.indexOf(actual) == -1) {
				 resultado = resultado + actual;
			} 
		}
		
		 return resultado;

	}
	
	/**
	 * 
	 */
	
}
