package ExamenesPruebaString3;

import java.util.Scanner;

public class IntercalarCaracteres {
	
//	2. (2 puntos – Dificultad baja) Intercalar arrays de caracteres
//	Dados dos arrays de caracteres, implementa un método que combine sus elementos alternando uno de cada array y devuelva el array resultante.
//	Convierte todas las letras mayúsculas a minúsculas.
	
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
	
	/**
	 * 
	 * @param str
	 * @param str1
	 * @return
	 */
	
	public static String asignarStrings(String str , String str1) {
		
		String palabrafinal = " ";

		for (int i = 0; i < str.length(); i++) {
			palabrafinal = palabrafinal + str.charAt(i) + str1.charAt(i);
			
		}
		
		
		return palabrafinal;
	
	}


}
