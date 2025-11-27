package examenCompleto1;

import java.util.Random;

public class SumaDeDiagonalSecundaria {

	public static void main(String[] args) {
		Random rand= new Random();
		int m[][] = new int[5][5];
		int suma;
		inicializarMatriz(m, rand);
		mostrarMatriz(m);
		suma  = MatrizdiagonalSecundaria(m);
		
		System.out.print("La suma de la diagonal secundaria es = " + suma);
	}
	
	/**
	 * 
	 * @param m
	 * @param rand
	 */
	
	public static void inicializarMatriz(int m[][], Random rand){
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = rand.nextInt(0,101);
			}
		}
	}
	
	/**
	 * 
	 * @param m
	 * @param rand
	 */
	
	public static void mostrarMatriz(int m[][]){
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
	
	public static int MatrizdiagonalSecundaria(int m[][]) {
		int sumadiagonalinferior = 0;
		for (int i = 0; i < m.length; i++) {
			int actual = m.length - 1 - i;
			for (int j = 0; j < m[i].length; j++) {
				if (actual == j) {
				sumadiagonalinferior += m[i][j];	
				}
			}
		}
		return sumadiagonalinferior;
	}
	
}
