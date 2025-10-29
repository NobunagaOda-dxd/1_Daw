package capitulo05_arrays_bloque03_ordenacion;

import java.util.Iterator;
import java.util.Random;

public class Ordenacion_Burbuja {

	public static void main(String[] args) {

//		1º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 1.000.
//		Una vez que lo hayas conseguido debes realizar implementar el algoritmo de ordenación llamado "Burbuja", 
//		con el objetivo de ordenar el array completamente. 
//		Puedes consultar el siguiente enlace http://lwh.free.fr/pages/algo/tri/tri_bulle_es.html

		int array[] = new int [150];
		
		inizializaArray(array);
		muestraArray(array);
		ordenacion(array);
		muestraArrayCambio(array);
		
	}

	public static void  inizializaArray (int array[]) {
		Random rand = new Random();
	for (int i = 0; i < array.length; i++) {
		array[i] = rand.nextInt(0 , 1001);
	}
}
	
/**
 * 
 * @param array
 */
	
	public static void muestraArray(int array[]) {
		System.out.println("Array sin ordenar :");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i]+ " , ");
		}
		System.out.println();	
	}	
	
	/**
	 * 
	 */
	
	public static void ordenacion(int array[]) {
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] > array[j]) {
					int aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
				
			}
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void muestraArrayCambio(int array[]) {
		System.out.println("Array ordenada :");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i]+ " , ");
		}
		System.out.println();	
	}	
	
	/**
	 * 
	 */
	
}
