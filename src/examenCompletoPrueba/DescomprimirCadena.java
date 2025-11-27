package examenCompletoPrueba;

import java.util.Scanner;

public class DescomprimirCadena {
	
//	(2 puntos - Dificultad Alta) Descompresión de Cadenas (Strings)
//	Basado en ejercicios de compresión vistos anteriormente, ahora debes realizar la operación inversa, que requiere un análisis más complejo de la cadena.
//	Crea un método llamado descomprimirCadena que reciba un String comprimido formado por secuencias de una letra seguida de un número que indica cuántas veces se repite. El método debe devolver la cadena original expandida.
//	Ojo: El número de repeticiones puede tener más de un dígito (ej. 12, 100).
//	Ejemplo: Si recibe "a3b12c2", debe devolver "aaabbbbbbbbbbbbcc".
//	Nota: Debes recorrer la cadena, identificar los caracteres y parsear los números que les siguen para construir el resultado.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una cadena para descomprimir = ");
		str = sc.nextLine();
		
		mostrarString(str);
		String descomprimida = desComprimir(str);
		System.out.println();
		System.out.print("Tu String Comprimida es = " + descomprimida);
		
	}
	
	public static void mostrarString(String str) {
		System.out.print(str);
	}
	
	/**
	 * 
	 * @param str
	 */
	
	public static String desComprimir(String str) {
		String nueva = "";
		
		for (int i = 0; i < str.length(); i+=2) {
			char c = str.charAt(i);
			int repeticiones = str.charAt(i + 1) - '0';
			for (int j = 0; j < repeticiones ; j++) {
				nueva += c;
			}
		}
		return nueva;
	}

}
