package ExamenesPruebasStrings2;

import java.util.Scanner;

public class ConteoDeSubCadenas {
	

//	5. (2 puntos – Dificultad alta) Conteo de subcadenas. Escribe un programa que cuente el número de
//	veces que aparece una subcadena en una cadena dada.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Escribe una cadena de caracteres: ");
		String str1 = sc.nextLine();
		
		System.out.print("Escribe la subcadena que quieres buscar: ");
		String ocurrencia = sc.nextLine();
		

		int cuantasVecesAparece = buscaLasOcurrenciasEnLaCadena(str1, ocurrencia);
		System.out.print("Aparece = " + cuantasVecesAparece);
	}

	/**
	 * 
	 * @param str1
	 * @param str2
	 * @param subCad
	 * @return
	 */
	
	public static int buscaLasOcurrenciasEnLaCadena(String str1 , String str2 ) {
		boolean ocurrencia = true;
		int numerodeveces = 0;
		
		for (int i = 0; i < str1.length(); i++) {
			if (str1.charAt(i) == str2.charAt(0)) {
				for (int j = 1; j < str2.length(); j++) {
					if (str1.charAt(i + j) == str2.charAt(j)) {
						ocurrencia = true ;
					}
					else {
						ocurrencia = false;
						break;
					}
				}
				if (ocurrencia) {
					numerodeveces++;
				}
				
			}
	}
		return numerodeveces;

	}

}
