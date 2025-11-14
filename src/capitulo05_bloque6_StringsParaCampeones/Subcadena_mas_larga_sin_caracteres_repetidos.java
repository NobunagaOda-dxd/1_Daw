package capitulo05_bloque6_StringsParaCampeones;

import java.util.Scanner;

public class Subcadena_mas_larga_sin_caracteres_repetidos {
	
//	6.- ¡DESAFÍO!. Subcadena más larga sin caracteres repetidos.
//	Dada una cadena de caracteres, escribe un programa que encuentre la subcadena más larga sin caracteres repetidos. Por ejemplo, si la entrada es "abcabcbb", la subcadena más larga sin caracteres repetidos es "abc", con una longitud de 3 caracteres. Otro ejemplo sería si la entrada es "bbbbb", la subcadena más larga sin caracteres repetidos sería "b", con una longitud de 1 caracter.
//	El programa debe tener una función que tome una cadena como entrada y devuelva la longitud de la subcadena más larga sin caracteres repetidos.
//	Puedes utilizar la siguiente cabecera de método como punto de partida: 
//	public static int longitudSubcadenaSinRepetidos(String s)
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce la cadena que quieres comprobar = ");
		str = sc.nextLine();
		System.out.println();
		
		int mayor = comprobarCadenaMasLarga(str);
		System.out.println("Tu cadena mayor es = " + mayor);
	}
	
	public static int comprobarCadenaMasLarga(String str) {
		int cuenta = 0;
		int mayornum = 0;
		
		for (int i = 0; i < str.length(); i++) {
			String actual = "";
			for (int j = i; j < str.length(); j++) {
				char c = str.charAt(j);
				if (actual.indexOf(c) != -1) {
					break;
				}
				actual += c;
				cuenta = actual.length();
				if (cuenta > mayornum) {
					mayornum = cuenta;
				}
			}
			
		}
		return mayornum;
	}

}
