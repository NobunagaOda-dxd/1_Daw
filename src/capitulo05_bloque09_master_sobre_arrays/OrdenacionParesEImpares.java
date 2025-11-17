package capitulo05_bloque09_master_sobre_arrays;

import java.util.Random;

public class OrdenacionParesEImpares {
	
//	1.- Escribe un programa que genere 20 números enteros aleatorios entre 0 y 100 y que los almacene en un array. 
//	El programa debe ser capaz de pasar todos los números pares a las primeras posiciones del array (del 0 en adelante) y todos los números impares
//	a las celdas restantes. Utiliza arrays auxiliares si es necesario.

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int array[] = new int[20];
		
		InicializarArray(array);
		MostrarArray(array);
		OrdenarArray(array);
		MostrarArray(array);
	}
	
	public static void InicializarArray(int array[]) {
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0, 101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void MostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print( array[i] +" ");
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void OrdenarArray(int array[]) {
		System.out.println();
		int aux;
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[j] % 2 == 0) {
					aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
	}
	
	/**
	 * 
	 */
}
