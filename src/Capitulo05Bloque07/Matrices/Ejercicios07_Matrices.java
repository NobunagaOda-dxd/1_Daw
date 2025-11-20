
package Capitulo05Bloque07.Matrices;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class Ejercicios07_Matrices {
	
//	Realiza un programa que cree un array bidimensional, una matriz, de 5 filas x 5 columnas. Una vez hecho el array, realiza estos pasos:
//        - Crea un método que rellena la matriz con valores creados al azar.
//        - Crea un método que imprima la matriz en pantalla.
//        - Crea un método que compruebe si la matriz es positiva. (Todos sus elementos mayores o iguales a cero)
//        - Crea un método que compruebe si la matriz es diagonal (Todos los elementos que no est´an en la diagonal principal son nulos).
//        - Crea un método que compruebe si la matriz es triangular superior. (Todos los elementos que están por debajo de la diagonal principal son nulos).
//        - Crea un método que compruebe si la matriz es dispersa. (Todos las filas y todas las columnas contienen al menos un elemento nulo)
//        - Crea un método que construya un array unidimensional con todos los elementos de la matriz.
//        - Crea un método que compruebe si la matriz es simétrica. (Los elementos de la matriz (i, j) y (j, i), si existen, son iguales).
//        - Crea un método que realice la matriz traspuesta de la que recibe.
//        - Crea un método que realice la matiz opuesta de la que recibe.
//        - Crea un método que pida al usuario un número de fila sobre la matriz. Debes crear una matriz igual a la original pero eliminando el número de fila que el usuario ha especificado.
	
	public static void main(String[] args) {
		int m[][] = new int[5][5];
								
								;
		InizialiceMatriz(m);
		MuestraMatriz(m);
		boolean espositiva = EsmatrizPositiva(m);
		
		if (espositiva) {
			System.out.println("Tu matriz es positiva");
		}else {
			System.out.println("Tu matriz es negativa");
		}

		boolean esnula = MatrizdiagonalLosdemasnulos(m);
		
		if (esnula) {
			System.out.println("Tu matriz diagonal tiene valores y el resto son nulos");
		}else {
			System.out.println("Tu matriz diagonal tiene valores y el resto no son nulos ");

		}
		
		boolean estriangular = Matriztriangularsuperior(m);
		
		if (estriangular) {
			System.out.println("Es triangular");
		}else if (estriangular == false){
			System.out.println("No es triangular");

		}
		
		boolean Esdispersa = MatrizEsDispersa(m);
		
		if (Esdispersa) {
			System.out.println("Es dispersa");
		}else if (Esdispersa == false){
			System.out.println("No es dispersa");

		}
		pasarElementosaArray(m);
		
		boolean EsSimetrica = MatrizEsSimetrica(m);
		
		if (EsSimetrica) {
			System.out.println("Es simetrica");
		}else if (EsSimetrica == false){
			System.out.println("No es simetrica");

		}
		
		 MatrizTraspuesta(m);
		 MatrizOpuesta(m);
		 MatrizEliminaFila(m);
		 
	}
	
	public static void InizialiceMatriz(int m[][]) {
		Random rand = new Random();
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] =  rand.nextInt(-10,100);
			}
		}
		
		
	}
	
/**
 * 	
 * @param m
 */
	public static void MuestraMatriz(int m[][]) {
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
	
	public static boolean EsmatrizPositiva(int m[][]) {
		boolean espositiva = true;
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m.length; j++) {
				if (m[i][j] < 0) {
					return false;
				}
			}
		}
		return true;
		
	}

	/**
	 * 
	 */
	
	public static boolean MatrizdiagonalLosdemasnulos(int m[][]) {
		int actual = 0;
		boolean matrizdiagonal = true;
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (actual == j && m[i][j] == 0) {
					return false;
				}else if (actual != j && m[i][j] != 0) {
					return false;
				}
			}
			actual++;
		}
		return true;
	}
	
	/**
	 * 
	 * @param m
	 * @return
	 */
	
	public static boolean Matriztriangularsuperior(int m[][]) {
		int actual = 0;
		boolean matrizdiagonal = true;
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				
				 if (actual <= j && m[i][j] == 0) {
					return false;
				}	
				else if (actual > j  && m[i][j] != 0) {
					return false;
				}
			}
			actual++;
		}
		return true;
	}
	
	/**
	 * 
	 * @param m
	 * @return
	 */
	
	public static boolean MatrizEsDispersa(int m[][]) {
		boolean matrizdispersa = true;
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				 if (m[i][j] == 0) {
					break;
				}if (j == m[i].length -1) {
				return false;
				}
			}
		}
		return true;
	}
	
/**
 * 
 * @param m
 */
	
	public static void pasarElementosaArray(int m[][]) {
		int filas = 0;
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				filas++;
			}
		}
		
		int array[] = new int[filas];
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				array[i] = m[i][j];
				System.out.print(array[i] + "  ");
			}
		}
		
		
		System.out.println();
	}
	
	/**
	 * 
	 */
	
	public static boolean MatrizEsSimetrica(int m[][]) {
		boolean matrizEsSimetrica = true;
		double contadorI = 0;
		double contadorJ = 0;
		for ( int i = 0; i < m.length; i++) {
			contadorI++;
			for (int j = 0; j < m[i].length; j++) {
				 contadorJ++;
			}
		}
		if (contadorJ / contadorI == contadorI) {
			return true;
		}else {
			return false;
		}
	}
	
	public static void MatrizTraspuesta(int m[][]) {
		int columnas = m[0].length;
		int filas = m.length;
		int traspuesta[][] = new int [columnas][filas];
		
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				traspuesta[j][i] = m[i][j];
			}
		}
		
		for (int i = 0; i < traspuesta.length; i++) {
			for (int j = 0; j < traspuesta[i].length; j++) {
				System.out.print(traspuesta[i][j] + " ");
			}
			System.out.println();
		}
		
	System.out.println();
	}
		
	/**
	 * 		
	 * @param m
	 */
	
	public static void MatrizOpuesta(int m[][]) {
		int columnas = m[0].length;
		int filas = m.length;
		int opuesta[][] = new int [filas][columnas];
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				opuesta[i][j] = m[i][columnas -1 -j];
			}
		}
		/**
		 * 
		 */
		for (int i = 0; i < opuesta.length; i++) {
			for (int j = 0; j < opuesta[i].length; j++) {
				System.out.print(opuesta[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void MatrizEliminaFila(int m[][]) {
		Scanner sc = new Scanner(System.in);
		int columnas = m[0].length;
		int filas = m.length;
		int suprime[][] = new int [filas][columnas];
		int num ;
		
		System.out.print("Introduce el numero de filas que quieres eliminar = ");
		num = sc.nextInt();
		System.out.println();
		
		for (int i = 0; i < m.length; i++) {
			if (i == num) {
				i++;
			}
			for (int j = 0; j < m[i].length; j++) {
				suprime[i][j] = m[i][j];
			}
		}
		
		for (int i = 0; i < suprime.length; i++) {
			for (int j = 0; j < suprime[i].length; j++) {
				System.out.print(suprime[i][j] + " ");
			}
			System.out.println();
		}
		
	
	}
	
	
	
		
}
	
	
	
	
	

