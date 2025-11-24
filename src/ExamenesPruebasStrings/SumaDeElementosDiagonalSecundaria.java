package ExamenesPruebasStrings;

import java.util.Random;

public class SumaDeElementosDiagonalSecundaria {

//	3. (2 puntos – Dificultad media) Suma de elementos en diagonal secundaria. Dada una matriz
//	cuadrada de enteros, de cualquier tamaño, implementa un método que calcule la suma de los
//	elementos de la diagonal secundaria.
	
	public static void main(String[] args) {
		int m[][] = new int[5][5];
		inicializarMatriz(m);
		mostrarMatriz(m);
		SumadedigitosdeDiagonalSecundaria(m);
		
	}
	
	public static void inicializarMatriz(int m[][]) {
		Random rand = new Random();
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] =  rand.nextInt(0,101);
			}
		}
		
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void mostrarMatriz(int m[][]) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void SumadedigitosdeDiagonalSecundaria(int m[][]) {
		
		int sumadiagonalinferior = 0;
		for (int i = 0; i < m.length; i++) {
			int actual = m.length - 1 - i;
			for (int j = 0; j < m[i].length; j++) {
				if (actual == j) {
				sumadiagonalinferior += m[i][j];	
				}
			}
		}
		System.out.println("Tu suma de diagonal inferior es = "+sumadiagonalinferior);
	}
	
	
	
	
	
	
}
