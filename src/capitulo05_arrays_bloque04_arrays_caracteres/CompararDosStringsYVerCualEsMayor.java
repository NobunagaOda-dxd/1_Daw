package capitulo05_arrays_bloque04_arrays_caracteres;

import java.util.Scanner;

public class CompararDosStringsYVerCualEsMayor {

//	5.- Desde "main" lee dos cadenas de caracteres (String) del usuario, con Scanner o JOptionPane. 
//	Envía las cadenas de caracteres a un método que las admitirá con los nombres "string1" y "string2". 
//	El método debe comparar las dos cadenas de forma lexicográfica y devolver: -1 si "string1" es menor que "string2"; 1 si "string1" 
//	es mayor que "string2"; 0 si las dos cadenas son iguales. No uses vocales con tilde o 'ñ'.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1;
		String str2;
		int resultado = 0;
		
		System.out.print("Introduce tu primera cadena de caracteres = ");
		str1 = sc.nextLine();
		System.out.println();
		System.out.print("Introduce tu segunda cadena de caracteres = ");
		str2 = sc.nextLine();
		
		compararCadenas(str1 , str2);
		
		resultado = compararCadenas(str1 , str2);
		
		if (resultado == -1) {
			System.out.println("la cadena str2 es mayor que la cadena str1");
		}else if (resultado == 1) {
			System.out.println("la cadena str1 es mayor que la cadena str2");
		}else if (resultado == 0) {
			System.out.println("la cadena str1 es igual que la cadena str2");
		}
		
	}

	/**
	 * 
	 * @param str1
	 * @param str2
	 * @return
	 */
	
	public static int compararCadenas(String str1 , String str2) {
		System.out.println();
		int cuenta1 = 0;
		int cuenta2 = 0;
		
		for (int i = 0; i < str1.length(); i++) {
			cuenta1 = cuenta1 + 1;
		}
		
		/**
		 * 
		 */
		
		for (int i = 0; i < str2.length(); i++) {
			 cuenta2 = cuenta2 + 1;
		}
		
		/**
		 * 
		 */
		
		if (cuenta1 < cuenta2) {
			return -1;
		}else if (cuenta2 < cuenta1) {
			return 1;
		}else {
			return 0;
		}
		
	}
	
}
