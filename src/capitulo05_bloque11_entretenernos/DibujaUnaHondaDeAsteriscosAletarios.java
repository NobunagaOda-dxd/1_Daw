package capitulo05_bloque11_entretenernos;

import java.util.Random;

public class DibujaUnaHondaDeAsteriscosAletarios {

//2.- Realiza un programa que dibuje en la pantalla una onda aleatoria de asteriscos. Para resolver este problema utilizarás matrices de tipo char.
//	En un tipo char guardas un carácter. Por ejemplo, la línea "char variable = 'p';" crea una variable de tipo char y le asigna la letra 'p' minúscula. 
//	Crea una matriz de 10 filas y 30 posiciones por fila, de tipo char, a continuación genera en cada fila un número aleatorio de asteriscos, 
//	cuando acabes en cada fila de introducir asteriscos, rellena el resto de la fila con espacios en blanco. Finalmente muestra la matriz en consola. 
//	Ejemplo:
//*********
//****************
//*******
//**********************
//****
//**************************
//**
//****
//*******
//**
	public static void main(String[] args) {
		Random rand = new Random();
		char m [][] = new char[10][30];
		int num = 0;
		
		InizializarMatrizYGenerarNum(m , rand, num);
		MostrarMatriz(m);
	}

	public static char[][] InizializarMatrizYGenerarNum(char m[][] , Random rand , int num){
		
		for (int i = 0; i < m.length; i++) {
			num = rand.nextInt( 0, 29);
			for (int j = 0; j <= num; j++) {
				m[i][j] = '*'; 
			}
		}
		return m;
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void MostrarMatriz(char m[][]){
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j]);
			}
			System.out.println();
		}
	}
	
	
}
