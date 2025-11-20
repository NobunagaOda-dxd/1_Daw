package ExamenesPruebasString4;

import java.util.Iterator;

public class CambiarCharDeElementosAMinusculas {
	
//	d. (2,5 puntos) Debes crear una clase Java, con un método “main” que cree un array de elementos
//	de tipo ‘char’. El array puede ser el siguiente: [‘H’, ‘o’, ‘l’, ‘a’, ‘ ’, ‘M’, ‘u’, ‘n’, ‘d’, ‘o’].
//	A continuación debes crear y usar un método como este
//	“public static String minúsculas (char frase[])”.
//	El método recibirá un array de elementos de tipo char y construirá y devolverá un String en el
//	que estarán todas las letras convertidas en minúsculas. Puedes apoyarte en la imagen de la
//	tabla Ascii que se adjunta en este documento.
	
	public static void main(String[] args) {

		char frase[] = new char[]{'H','o','l','a',' ','M','u','n','d','o',};
		String nueva;
		
		MostrarFrase(frase);
		 nueva = CambiarMayusculas(frase);
		System.out.println(nueva);
		
	}

	public static void MostrarFrase(char frase[]) {
		for (int i = 0; i < frase.length; i++) {
			System.out.print(frase[i]);
		}
		System.out.println();
	}
	
	/**
	 * 
	 * @param frase
	 */
	
	public static String CambiarMayusculas(char frase[]) {
		String nueva = "";
		char cambio[] = new char[frase.length]; 
		for (int i = 0; i < frase.length; i++) { 
			char c = frase[i];
			if (c >= 65 && c <= 90 ) {
				cambio[i] = (char) (c + 32);
			}else {
				cambio[i] = (char) + c;
			}
	    }
			
		for (int i = 0; i < frase.length; i++) {
			nueva = nueva + cambio[i];
		}
		return nueva;
		
	}
	
	
}
