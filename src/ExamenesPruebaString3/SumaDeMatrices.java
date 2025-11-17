package ExamenesPruebaString3;

import java.util.Random;
import java.util.Scanner;

public class SumaDeMatrices {
	
//	1. (2 puntos – Dificultad baja) Suma de matrices
//	Dadas dos matrices de enteros del mismo tamaño, implementa un método que realice la suma de ambas matrices y devuelva la matriz resultante. Debe funcionar para matrices de cualquier dimensión igual.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m[][] = new int[5][5];
		int m1[][] = new int[5][5];
		

		m = InicializarMatriz(m);
		m1 = InicializarMatriz(m);
		MostrarMatriz(m);
		MostrarMatriz(m1);
		SumarMatrices(m , m1);
		
		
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
	 * @return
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
	 * @return
	 */
	
	public static void SumarMatrices(int m[][],int m1[][]){
		int filas = m.length; 
		int columnas = m[0].length;
		int suma[][] = new int[filas][columnas];
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				suma[i][j] = m[i][j];
			}
		}
		/**
		 * 
		 */
		for (int i = 0; i < m1.length; i++) {
			for (int j = 0; j < m1[i].length; j++) {
				suma[i][j] += m1[i][j];
			}
		}
		/**
		 * 
		 */
		System.out.println();
		System.out.println("Sumada: ");
		for (int i = 0; i < suma.length; i++) {
			for (int j = 0; j < suma[i].length; j++) {
				System.out.print(suma[i][j] + " ");
			}
			System.out.println();
		}
				
	}

}
