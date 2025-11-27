package examenCompletoPrueba;

import java.util.Scanner;

public class ElMarcoDeLaMatriz {
	
//	(2 puntos - Dificultad Media) El Marco de la Matriz (Matrices)
//	Crea un método que reciba un número entero N y genere una matriz cuadrada de dimensión NxN.
//	Debes rellenar la matriz de forma que los elementos del borde exterior (primera y última fila, primera y última columna) tengan el valor 1.
//	Los elementos del interior deben tener el valor 0.
//	Muestra la matriz resultante por consola de forma tabulada y legible.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce de cuanta longitud quieres que sea tu matriz = ");
		int num = sc.nextInt();
		
		char m[][] = new char [num][num];
		
		ElBorde(m);
		MostrarMatriz(m);

	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void ElBorde(char m[][]) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (i == 0 || i == m.length -1) {
					m[i][j] = '1';
				}
				else if (j == 0 || j == m[i].length -1) {
					m[i][j] = '1';
				}else  {
					m[i][j] = '0';
				}
			}
		}
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void MostrarMatriz(char m[][]) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j]);
			}
			System.out.println();
		}
		System.out.println();
	}
	
	
}
