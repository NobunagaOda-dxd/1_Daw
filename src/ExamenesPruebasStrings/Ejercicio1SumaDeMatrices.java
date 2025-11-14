package ExamenesPruebasStrings;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio1SumaDeMatrices {
	
//	1. (2 puntos – Dificultad baja) Suma de matrices. Dadas dos matrices de enteros del mismo tamaño,
//	tales como {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}} y {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}}, implementa un método que
//	realice la suma de ambas matrices y devuelva la matriz resultante. El ejercicio debe funcionar para
//	dos matrices de igual dimensión pero para cualquier dimensión posible.
	
	public static void main(String[] args) {
		int m[][] = new int[5][5];
		int m1[][] = new int[5][5];
		
		inicialiceMatrices(m,m1);
		muestraMatrices(m,m1);
		SumaMatrices(m,m1);
		
	}
	
	/**
	 * 
	 * @param m
	 * @param m1
	 */
	
	public static void inicialiceMatrices(int m[][] , int m1[][]) {
		Random rand = new Random();
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = rand.nextInt(0,100); 
			}
		}
		
		for (int i = 0; i < m1.length; i++) {
			for (int j = 0; j < m1[i].length; j++) {
				m1[i][j] = rand.nextInt(0,100); 
			}
		}
		
	}
	
	/**
	 * 
	 * @param m
	 * @param m1
	 */
	
	public static void muestraMatrices(int m[][] , int m1[][]) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m.length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i = 0; i < m1.length; i++) {
			for (int j = 0; j < m1.length; j++) {
				System.out.print(m1[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	/**
	 * 
	 * @param m
	 * @param m1
	 */
	
	public static void SumaMatrices(int m[][] , int m1[][]) {
		int filas = m.length;
		int columnas = m[0].length;
		
		int sumada[][] = new int[columnas][filas];
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				sumada[i][j] = m[i][j];
			}
		}
		
		for (int i = 0; i < m1.length; i++) {
			for (int j = 0; j < m1[i].length; j++) {
				sumada[i][j] += m1[i][j];
			}
		}
		
		System.out.println();
		
		for (int i = 0; i < sumada.length; i++) {
			for (int j = 0; j < sumada.length; j++) {
				System.out.print(sumada[i][j] +" ");
			}
			System.out.println();
		}
		
		
		
	}
	

}
