package capitulo05_arrays_bloque04_arrays_caracteres;

import java.util.Iterator;
import java.util.Scanner;

public class CuentaCuantasVocalesAhi {

//	2.- Desde "main" lee una cadena de caracteres (String) del usuario, con Scanner o JOptionPane.
//	Envía la cadena de caracteres a un método que cuente y muestre en consola cuántas vocales y consonantes hay en el texto.
//	En la cadena de caracteres no debe haber vocales con tilde o 'ñ'.
	
	public static void main(String[] args) {

		String str ;
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce tu cadena de caracteres = ");
		str = sc.nextLine();
		
		contarVocales(str);
		
	}
	
	/**
	 * 
	 * @param str
	 */

	public static void  contarVocales (String str) {
		int contadorVocal = 0;
		int contadorConsonante = 0;
		
		for (int i = 0; i < str.length(); i++) {
			int codigo = (int) str.charAt(i);
			if (codigo >= 65 && codigo <= 90 || codigo >= 97 && codigo <= 122 ) {
				if (codigo == 65 || codigo == 69 || codigo == 73 || codigo == 79 || codigo == 85 ||
						codigo == 97 || codigo == 101 || codigo == 105 || codigo == 111 || codigo == 117) {
					contadorVocal++;
				}
				else {
					contadorConsonante++;
				}
			}
		}
		
		System.out.println("Tus vocales = " + contadorVocal);
		System.out.println("Tus consonantes = " + contadorConsonante);
		
	}
	

}