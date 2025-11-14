package ExamenesPruebasStrings;

import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio2CombinacionDeArrays {
	
//	2. (2 puntos – Dificultad baja) Combinación de arrays. Dados dos arrays de caracteres, implementa
//	un método que combine los elementos de ambos arrays alternando uno de cada array, y devuelva el
//	nuevo array resultante, en el que todas las letras mayúsculas se conviertan en minúscula.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		String str1;
		String nueva;
		
		System.out.print("Introduce tu primera cadena de caracteres separados por un espacio = ");
		str = sc.nextLine();
		
		System.out.print("Introduce tu segunda cadena de caracteres separados por un espacio = ");
		str1 = sc.nextLine();
		
		str = str + " ";
		str1 = str1 + " ";
		
		str= CambioDeMayusculasAMinusculas(str);
		str1 = CambioDeMayusculasAMinusculas(str1);
		
		nueva = asignarStrings(str,str1);
		
		System.out.print(nueva);
		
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
	
	
	
	public static String asignarStrings(String str , String str1) {
		
		String palabrafinal = " ";

		for (int i = 0; i < str.length(); i++) {
			palabrafinal = palabrafinal + str.charAt(i) + str1.charAt(i);
			
		}
		
		
		return palabrafinal;
	
	}
	
		
	
}

	
	
	
	


