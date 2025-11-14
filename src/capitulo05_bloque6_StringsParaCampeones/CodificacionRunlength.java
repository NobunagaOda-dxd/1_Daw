package capitulo05_bloque6_StringsParaCampeones;

import java.util.Scanner;

public class CodificacionRunlength {
	
//	7.- ¡SUPER DESAFÍO!.  Codificación Run-Length.
//	La codificación Run-Length es una forma simple de comprimir una cadena en la que las repeticiones consecutivas de un carácter se reemplazan con el carácter seguido del número de repeticiones. Por ejemplo, la cadena "AAAABBBCCDAA" se comprimiría como "4A3B2C1D2A".
//	Escribe un programa en Java que implemente dos métodos: uno para comprimir una cadena usando la codificación Run-Length y otro para descomprimir una cadena codificada.
//	public static String comprimirRunLength(String s) {
//	// Tu código aquí
//	} 
//	public static String descomprimirRunLength(String s) {
//	// Tu código aquí
//	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una cadena para comprimir = ");
		str = sc.nextLine();
		
		MostrarString(str);
		String comprimida = Comprimir(str);
		System.out.println();
		System.out.print("Tu String Comprimida es = " + comprimida);
		
	}
	
	public static void MostrarString(String str) {
		System.out.print(str);
	}
	
	/**
	 * 
	 * @param str
	 */
	
	public static String Comprimir(String str) {
		int repeticiones;
		String nueva = "";
		
		for (int i = 0; i < str.length(); i++) {
			repeticiones = 1;
			for (int j = i + 1; j < str.length(); j++) {
				if (str.charAt(i) == str.charAt(j)) {
					repeticiones++;
					i++;
				}else {
					break;
				}
			}
			
			nueva = nueva + str.charAt(i) + repeticiones;
		}
		return nueva;
	}
	
}


