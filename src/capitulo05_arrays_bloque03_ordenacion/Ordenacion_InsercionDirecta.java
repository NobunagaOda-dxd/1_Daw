package capitulo05_arrays_bloque03_ordenacion;

import java.util.Random;

public class Ordenacion_InsercionDirecta {
	
	public static void main(String[] args) {


//2º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 1.000.
//Una vez que lo hayas conseguido debes realizar implementar el algoritmo de ordenación llamado "Inserción directa", 
//con el objetivo de ordenar el array completamente.
//Puedes consultar el siguiente enlace http://lwh.free.fr/pages/algo/tri/tri_insertion_es.html
	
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
		
		for (int i = 1; i < array.length; i++) {
	        int aux = array[i];
	        int j = i - 1;

	        while (j >= 0 && array[j] > aux) {
	            array[j + 1] = array[j];
	            j--;
	        }
	        array[j + 1] = aux;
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
