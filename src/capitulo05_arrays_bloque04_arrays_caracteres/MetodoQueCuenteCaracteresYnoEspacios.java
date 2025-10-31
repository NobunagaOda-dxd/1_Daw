package capitulo05_arrays_bloque04_arrays_caracteres;

import java.util.Scanner;

public class MetodoQueCuenteCaracteresYnoEspacios {
	
//	4.- Desde "main" lee una cadena de caracteres (String) del usuario, con Scanner o JOptionPane. 
//	Envía la cadena de caracteres a un método que devuelva el número de palabras que contiene la cadena de caracteres. 
//	Piensa en que una palabra puede estar separada de otra por una cantidad indeterminada de espacios en blanco.
	
	public static void main(String[] args) {

		String str ;
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce tu cadena de caracteres = ");
		str = sc.nextLine();
		
		contarcaracteres(str);
		
	}
	
	/**
	 * 
	 * @param str
	 */

	public static void  contarcaracteres (String str) {
		int contadorCarac = 0;
		
		for (int i = 0; i < str.length(); i++) {
			int codigo = (int) str.charAt(i);
			if (codigo >= 65 && codigo <= 90 || codigo >= 97 && codigo <= 122 ) {
				contadorCarac++;
			}
		}
		
		System.out.println("Tu palabra = " + str );
		System.out.println();
		System.out.print("Tiene este numero de caracteres = "+ contadorCarac);
	}
	

}