package capitulo05_bloque11_entretenernos;

import java.util.Random;

public class RellenarMatrizConUn0AleatorioMargenDeAsteriscos {

//4º.- Realizar un programa que cree una matriz de tipo char, con 20 filas y 10 columnas. Los elementos que constituyen el borde de la matriz se deben 
//rellenar, mediant bucles, con un asterisco. En el interior de la matriz, no en los bordes, debes crear un caracter '0' en una posición aleatoria. 
//El resto de la matriz debe tener espacios en blanco. Muestra la matriz por consola. Ejemplo:
//********************
//*                               *
//*                               *
//*                               *
//*                               *
//*                               *
//*      0                       *
//*                               *
//*                               *
//********************
	
	public static void main(String[] args) {
		Random rand = new Random();
		char m[][] = new char [10][20];
		
		ElBorde(m);
		MostrarMatriz(m);
		GenerarElCeroEnposicionAleatoria(m , rand);
		MostrarMatriz(m);

	}

	public static void ElBorde(char m[][]) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (i == 0 || i == 9) {
					m[i][j] = '*';
				}
				else if (j == 0 || j == 19) {
					m[i][j] = '*';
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
	
	/**
	 * 
	 * @param m
	 */
	
	public static void GenerarElCeroEnposicionAleatoria(char m[][], Random rand) {
		int i = rand.nextInt(1 , 8);
		int j = rand.nextInt(1 , 18);
		m[i][j] = '0';
	}

	
	
}
