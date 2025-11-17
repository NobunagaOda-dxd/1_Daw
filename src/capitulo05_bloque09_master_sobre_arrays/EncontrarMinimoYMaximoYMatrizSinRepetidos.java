package capitulo05_bloque09_master_sobre_arrays;

import java.util.Iterator;
import java.util.Random;

public class EncontrarMinimoYMaximoYMatrizSinRepetidos {
	
//	4.- Realiza un programa que rellene un array de 6 filas por 10 columnas con números enteros positivos comprendidos entre 0 y 1000 (ambos incluidos). 
//	A continuación, el programa deberá dar la posición tanto del máximo como del mínimo.
//	Los números dentro de la matriz no pueden repetirse.

	public static void main(String[] args) {
		int m[][] = new int [6][10];
		
		InicializarLaMatriz(m);
		EncontrarRepetidosEnLaMatriz(m);
		MostrarMatriz(m);
		BuscarMayorYMenor(m);
	}
	

	public static void InicializarLaMatriz(int m[][]) {
		Random rand = new Random();
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = rand.nextInt(0 , 1001);
			}
		}
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void EncontrarRepetidosEnLaMatriz(int m[][]) {
		Random rand = new Random();
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				boolean Hayvalorrepetido;

				
				do {
					Hayvalorrepetido = false;
					for (int x = 0; x <= i; x++) {
						for (int y = 0; y < m[x].length; y++) {
							if (x == i && y == j) {
								break;
							}
							
							if (m[i][j] == m[x][y]) {
								Hayvalorrepetido = true;
								m[i][j] = rand.nextInt(0 , 1001);
							}
						}
					}
				} while (Hayvalorrepetido);
				
				
			}
		}
	}
	/**
	 * 
	 * @param m
	 */
	
	public static void MostrarMatriz(int m[][]) {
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
	
	public static void BuscarMayorYMenor(int m[][]) {
		int mayor = m[0][0];
		int posmayori = 0;
		int posmayorj = 0;
		int menor = m[0][0];
		int posmenori = 0;
		int posmenorj = 0;

		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (j == 0) {
					menor = m[i][j];
					mayor = m[i][j];
				}
				else if (m[i][j] > mayor) {
					mayor = m[i][j];
					posmayori = i;
					posmayorj = j;
				}
				else if (m[i][j] < menor) {
					menor = m[i][j];
					posmenori = i;
					posmenorj = j;
				}
			}
		}
		System.out.println();
		System.out.print("Tu numero mayor es = " + mayor + " Y sus posiciones son = " + " i = " + posmayori + " j =  " + posmayorj );
		System.out.println();
		System.out.println();
		System.out.print("Tu numero menor es = " + menor + " Y sus posiciones son = " + " i = " + posmenori + " j =  " + posmenorj );
	}

	

}
