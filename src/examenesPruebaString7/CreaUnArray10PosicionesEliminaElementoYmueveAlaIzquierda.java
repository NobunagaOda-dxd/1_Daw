package examenesPruebaString7;

import java.util.Random;
import java.util.Scanner;

public class CreaUnArray10PosicionesEliminaElementoYmueveAlaIzquierda {
	
//	c. (2.5 puntos) Crea una clase con un método “main” que cree un array de 10 posiciones y rellene
//	con valores al azar entre 0 y 100. Pide al usuario que indique una posición del array. Elimina el
//	elemento del array cuya posición sea la indicada por el usuario. Desplaza todos los elementos,
//	que se encuentren a la derecha de la posición indicada, un lugar a la izquierda. Completa el
//	hueco del último elemento con un valor al azar.
	
	public static void main(String[] args) {
		Random rand = new Random();
		Scanner sc = new Scanner(System.in); 
		int array[] = new int [10];
		int num = 0;
		
		inicializaArray(array, rand);
		mostrarArray(array);
//		num = eliminarIndiceArray(array, sc);
		moverNumerosALaIzquierda(array, num, rand);
		mostrarArray(array);
	}
	
	public static void inicializaArray(int array[], Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(1 , 101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void mostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	/**
	 * 
	 * @param array
	 * @param rand
	 */
	
	public static int eliminarIndiceArray(int array[], Scanner sc) {
		int indice = 0;
		System.out.print("Introduce un indice de 0 al 9 para eliminar = ");
		indice = sc.nextInt();
		
		for (int i = 0; i < array.length; i++) {
			array[indice] = 0;
		}
		return indice;
	}
	
	/**
	 * 
	 * @param array
	 * @param sc
	 */
	
	public static void moverNumerosALaIzquierda(int array[], int num, Random rand) {
		
			for (int i = num; i < array.length -1; i++) {
				array[i] = array[i + 1];
			}
			
//			for (int i = 0; i < array.length; i++) {
//				if (array[i] == 0) {
//					array[i] = rand.nextInt(0 , 101);
//				}
				array[array.length - 1] = rand.nextInt(101);
	}
		
	
}
