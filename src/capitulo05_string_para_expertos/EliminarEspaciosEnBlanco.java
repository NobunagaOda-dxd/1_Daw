package capitulo05_string_para_expertos;

import java.util.Scanner;

public class EliminarEspaciosEnBlanco {

//	1.- Eliminar espacios en blanco en una cadena. Crea un método que tome una cadena y elimine todos los espacios en blanco.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		
		eliminarEspaciosEnBlanco(str);
		
		String arreglada = eliminarEspaciosEnBlanco(str);
		
		System.out.print("String arreglada " + arreglada);
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	
	public static String eliminarEspaciosEnBlanco(String str) {
		String resultado = "";
		
		for (int i = 0; i < str.length(); i++) {
			
			 if (str.charAt(i) != ' ') {
				 resultado = resultado + str.charAt(i);
			} 
		}
		
		 return resultado;

	}
	
	
	
	
	
}
