package capitulo05_bloque6_StringsParaCampeones;

import java.util.Iterator;
import java.util.Scanner;

import capitulo05_arrays_bloque04_arrays_caracteres.CuentaCuantasVocalesAhi;

public class Ordenacion_alfabetica_de_palabras {

//	5.- Ordenación alfabética de palabras: Dada una oración, ordena las palabras en orden alfabético. 
//	Para este ejercicio deberás usar un array de tipo String (String palabras[]). En clase recibirás una explicación sobre este asunto.

	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce tus palabras separadas con un espacio = ");
		str = sc.nextLine();
		System.out.println();
		
		int pos = cuantapalabras(str); 
		String palabras[]  = iniciaArrayporposiciones(str, pos);

		
		cuantapalabras(str);
		iniciaArrayporposiciones(str , pos);
    	ordenacionburbujaycomaparacion(palabras);
    	
    	  System.out.println("\nPalabras ordenadas alfabéticamente:");
          for (int i = 0; i < palabras.length; i++) {
              System.out.print(palabras[i] + " ");
          }
		
	}
	
	/**
	 * 
	 * @param str
	 */
	
	public static int cuantapalabras (String str) { 
		int contador = 0;
		String palabraActual = " ";
		
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (c != ' ') {
				palabraActual += c;
			}else if (c == ' ') {
				contador++;
				palabraActual = " ";
			}
		}
		contador++;		
		
		return contador;
	}
	
	/**
	 * 
	 * @param str
	 * @return 
	 */
	
	public static String[] iniciaArrayporposiciones (String str , int pos) { 
		
		String palabras[]  = new String[pos];
		int indice = 0;
		char c;
		String actual = "" ;
		for (int i = 0; i < str.length(); i++) {
			c = str.charAt(i);
			if (c != ' ') {
				actual = actual + c;
			}else if (c == ' ') {
				palabras[indice] = actual;
				indice++;
				actual = "";
			}		
		}
		
		if (actual != "" && indice < pos) {
			palabras[indice] = actual;
		}
		
        return palabras;

	}
	
	/**
	 * 
	 * @param palabras
	 */
	
	public static void ordenacionburbujaycomaparacion (String palabras[]) {
		for (int i = 0; i < palabras.length; i++) {
			for (int j = i + 1; j < palabras.length; j++) {
				 if (palabras[i].compareToIgnoreCase(palabras[j]) > 0) {
		              String aux = palabras[i];
		              palabras[i] = palabras[j];
		              palabras[j] = aux;
		          }
			}
		}
		
	}					
			
 }			
			
			
			
	

