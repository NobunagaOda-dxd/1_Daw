package ExamenesPruebaString5;

import java.util.Random;
import java.util.Scanner;

public class ConversionDeTextoDesdeCamelCaseASnakeCase {
	
//	d. (2,5 puntos – Dificultad media) Conversión de texto desde CamelCase a SnakeCase. Dada una cadena
//	de caracteres en formato camelCase, debes crear un método que reciba dicha cadena y devuelva otra en la
//	que las palabras se estructuran en formato snake_case (por ejemplo, "estoEsUnEjemplo" →
//	"esto_es_un_ejemplo").
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String texto = "estoEsUnEjemplo";
		char array[] = texto.toCharArray();
		String Snake;
		
		MostrarArray(texto);
		Snake = CamelToSnake(array);
		MostrarArray(Snake);

	}

	
	public static void MostrarArray(String texto) {
		System.out.print(texto);
		System.out.println();
	}
	
	/**
	 * 
	 * @param array
	 * @return 
	 */
	
	public static String CamelToSnake(char array[]) {
		String Snake = "";
		
		for (int i = 0; i < array.length; i++) { 
			char c = array[i];
			if (c >= 65 && c <= 90 ) {
				Snake += (char) '_';
				Snake += (char) (c + 32);
			}else {
				Snake += c; 
			}
	    }
			
		
		return Snake;
		
	}

	
}	
