package capitulo05_bloque11_entretenernos;

import java.util.Random;

public class IgualQueElAnteriorPeroRellenar01 {
	
//	5.- Modifica el programa anterior para que el recuadro se rellene por completo con "0" y "1" de forma aleatoria. Ejemplo:
//		*************************
//		*111101010100101010*
//		*100001010010001001*
//		*010101111110000011*
//		*111111010110101010*
//		*100001010110001001*
//		*010101111110000011*
//		*110101011100101010*
//		*100001110000001001*
//		*************************
		
	public static void main(String[] args) {
		Random rand = new Random();
		char m[][] = new char [10][20];
		
		ElBorde(m , rand);
		MostrarMatriz(m);

	}

	public static void ElBorde(char m[][] , Random rand) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				int num = rand.nextInt(0 ,2);
				if (i == 0 || i == 9) {
					m[i][j] = '*';
				}
				else if (j == 0 || j == 19) {
					m[i][j] = '*';
				}else if (num == 1) {
					m[i][j] = '1';
				}else if (num == 0) {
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
	
	/**
	 * 
	 * @param m
	 */
	
	
}
