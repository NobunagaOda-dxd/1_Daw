package capitulo05_arrays_bloque04_arrays_caracteres;

import java.util.Scanner;

public class DetectaSiEsUnPalíndromo {
	
//	3.- Desde "main" lee una cadena de caracteres (String) del usuario, con Scanner o JOptionPane. 
//	Envía la cadena de caracteres a un método que devuelva un valor booleano, 
//	indicando si la cadena de caracteres se trata de un palíndromo (se lee igual al derecho que al revés, como "radar". 
//	No escribas tildes.
	
	public static void main(String[] args) {

		String str ;
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce tu cadena de caracteres = ");
		str = sc.nextLine();
		
		cambiodeorden(str);
	}
	
	/**
	 * 
	 * @param str
	 */

	public static void  cambiodeorden (String str) {
		boolean espalindromo = true;
		for (int i = 0; i < str.length(); i++) {
			char primercaracter = str.charAt(i);
			char ultimocaracter = str.charAt(str.length() -1 -i);
			if (primercaracter != ultimocaracter) {
				espalindromo = false;
				break;
			}
		}
		/**
		 * 
		 */
		if (espalindromo) {
			System.out.print("Tu cadena de caracteres es palindroma = " + str);
		} 
		else if(espalindromo == false) {
			System.out.print("Tu cadena no es palindroma = "+ str );
		}
		
	}
	
}
