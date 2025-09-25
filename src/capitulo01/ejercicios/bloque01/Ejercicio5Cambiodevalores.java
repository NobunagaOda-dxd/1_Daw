package capitulo01.ejercicios.bloque01;

import java.util.Scanner;

public class Ejercicio5Cambiodevalores {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		/*
		 * 5.- Realiza un programa en Java que pida dos variables al usuario, 
		 * intercambie los valores de las dos variables y las muestre en pantalla 
		 * ANTES y DESPUÉS del intercambio de valores.		 
		 * 
		 * 
		 * */
		Scanner sc = new Scanner (System.in);
		
		String palabra1;
		String palabra2;
		String palabra3;
		
		System.out.println("Introduce primera palabra: ");
		
		palabra1 = sc.nextLine();
		
		System.out.println("Introduce segunda palabra: ");
		
		palabra2 = sc.nextLine();

		System.out.println("tus palabras son " +palabra1 + "      "+ palabra2);
		
		palabra3 = palabra1;
		palabra1 = palabra2;
		palabra2 = palabra3;
		
		System.out.println();
		
		System.out.println("tus palabras son " +palabra1 + "      "+ palabra2);

		
	}

}
