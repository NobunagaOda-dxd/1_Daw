package capitulo05_arrays_bloque04_arrays_caracteres;

import java.util.Iterator;
import java.util.Scanner;

public class DevuelveUnaCadenaEnMayuscula {
	
//	6.- Desde "main" lee una cadena de caracteres (String) del usuario, con Scanner o JOptionPane.
//	Envía la cadena de caracteres a un método que devuelva otra cadena de caracteres,
//	igual a la recibida pero en la que todas las letras mayúsculas se conviertan en minúsculas.
//	No debes usar vocales con tilde o 'ñ'. Puede ser de utilidad el siguiente enlace https://elcodigoascii.com.ar/
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		String cambio ;
		
		System.out.print("Introduce tu primera cadena de caracteres = ");
		str = sc.nextLine();
		
		CambioDeMayusculasAMinusculas(str);
		
		cambio = CambioDeMayusculasAMinusculas(str);
		
		System.out.println("Tu cadena cambiada es = " + cambio);
	}

	/**
	 * 
	 * @param str1
	 * @param str2
	 * @return
	 */
	
	public static String CambioDeMayusculasAMinusculas(String str) {
		char [] cuenta =  str.toCharArray();
		
		for (int i = 0; i < cuenta.length; i++) {
			char c = cuenta[i];
			if (c >= 65 && c <= 90 ) {
				cuenta[i] = (char) (c + 32);
			}
		}
		
		return new String(cuenta);
		
		/**
		 * 
		 */
		
		
	}
}	
