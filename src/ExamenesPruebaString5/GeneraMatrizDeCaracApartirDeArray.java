package ExamenesPruebaString5;

import java.util.Random;
import java.util.Scanner;

public class GeneraMatrizDeCaracApartirDeArray {
	
//	b. (2,5 puntos – Dificultad media) Generar matriz de caracteres a partir de un array de Palabras. Debes
//	partir de un array de Strings que contenga aproximadamente 5 palabras. A partir de este array, construye
//	una matriz que tenga tantas filas como palabras existan en el array. La matriz debe tener tantas columnas
//	como los caracteres que tenga la palabra más larga del array. Debes copiar cada palabra del array en una
//	fila de la matriz, rellenando con caracteres vacíos (' ') los espacios sobrantes.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		int PalabrasExistentes = 0;
		int palabraMasLarga = 0;
		
		System.out.print("Introduce las palabras que vayas a usar = ");
		 str = sc.nextLine();
		 str += " ";
			 
		PalabrasExistentes = ContadorDePalabras(str);
		palabraMasLarga = PalabrasMasLargaEnString(str);
		IntroducirValoresEnMatriz(str, PalabrasExistentes, palabraMasLarga);
		
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	
	public static int ContadorDePalabras(String str) {
		int contador = 0;
		char c;
		String nueva = "";
		for (int i = 0; i < str.length(); i++) {
			c = str.charAt(i);
			if (c != ' ') {
				nueva = nueva + c;
			}else if (c == ' ') {
				nueva = "";
				contador++;
			}
		}
		return contador;
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static int PalabrasMasLargaEnString(String str) {
		int palabraMasLarga = 0;
		char c;
		String nueva = "";
		String mayor = "";
		
		for (int i = 0; i < str.length(); i++) {
			c = str.charAt(i);
			if (c != ' ') {
				nueva = nueva + c;
			}else if (c == ' ') {
				if (nueva.length() > mayor.length()) {
					mayor = nueva;
				}
				nueva = "";
			}
		}
		palabraMasLarga = mayor.length();		
		return palabraMasLarga;
	}
	
	/**
	 * 
	 * @param str
	 * @param palabrasExistentes
	 * @param palabraMasLarga
	 */
	
	public static void IntroducirValoresEnMatriz(String str, int palabrasExistentes, int palabraMasLarga) {
		char m[][] = new char[palabrasExistentes][palabraMasLarga];
		char c;
		int col = 0;
		int fila = 0;
		
		for (int i = 0; i < str.length(); i++) {
			c = str.charAt(i);
			if (c != ' ') {
				m[col][fila] = c ;
				fila++;
			}else if (c == ' ') {
				col++;
				fila = 0;
			}
		}
		
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j]);
			}
			System.out.println();
		}
		
	}		

}
