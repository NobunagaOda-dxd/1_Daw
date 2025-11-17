package ExamenesPruebaString3;

import java.util.Random;

public class SumaDeDiagonalSecundaria {
	
//	3. (2 puntos – Dificultad media) Suma diagonal secundaria
//	Dada una matriz cuadrada de enteros, implementa un método que calcule la suma de los elementos de la diagonal secundaria.
	
	public static void main(String[] args) {

		int m[][] = new int[5][5];

		InicializarMatriz(m);
		MostrarMatriz(m);
		
		int total = CalcularDiagonalInferior(m);

		System.out.println("La suma de tu diagonal inferior es = " + total);
	}
	
	public static int[][] InicializarMatriz(int m[][]){
		Random rand = new Random();
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m.length; j++) {
				m[i][j] = rand.nextInt(0 , 101);
			}
		}
		
		return m;
		
	}
	/**
	 * 
	 * @param m
	 */
	public static void MostrarMatriz(int m[][]){
		Random rand = new Random();
		System.out.println();
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m.length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}		
	}
	/**
	 * 
	 * @param m
	 */
	public static int CalcularDiagonalInferior(int m[][]){
		int actual = 5;
		int suma = 0;
		
		System.out.println();
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m.length; j++) {
				if (actual == j && m[i][j] != 0) {
					suma += m[i][j];
				}
			}
			actual--;
		}
		return suma;
	}


}
