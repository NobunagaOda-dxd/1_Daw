package capitulo05_arrays_bloque04_arrays_caracteres;

import java.util.Scanner;

public class MuestraPeroEnOrdenInverso {
	
//	1.- Desde "main" lee una cadena de caracteres (String) del usuario, con Scanner o JOptionPane. 
//	Envía la cadena de caracteres a un método que muestre dicha cadena en orden inverso.
	
	public static void main(String[] args) {

		String str ;
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce tu cadena de caracteres = ");
		str = sc.nextLine();
		
		muestraSinOrdenar(str);
		cambiodeorden(str);
	}
	
	/**
	 * 
	 */
	
	public static void  muestraSinOrdenar (String str) {
		System.out.println("Cadena primera:");
		System.out.print(str);
		
	}
	
	/**
	 * 
	 * @param str
	 */

	public static void  cambiodeorden (String str) {
		System.out.println();
		System.out.println("Cadena cambiada");
		for (int i = str.length()-1; i >= 0; i--) {
			System.out.print(str.charAt(i));
		}
	}

}
