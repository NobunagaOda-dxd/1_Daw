package ExamenesPruebasStrings2;

import java.util.Scanner;

public class CompresionDeCadenas {

	public static void main(String[] args) {
		
//		(2 puntos – Dificultad media) Número con más repeticiones. Dado un array de 50 elementos
//		creados al azar cuyos valores oscilan entre 1 y 30. Localiza el valor numérico que más se repite
//		dentro del array e indica en consola el valor y el número de repeticiones.
		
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
