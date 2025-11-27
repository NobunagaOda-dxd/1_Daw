package examenCompletoPrueba;

import java.util.Random;

public class FusionDeArrayOrdenada {
	
//	(2 puntos - Dificultad Media) Fusión de Arrays Ordenados (Arrays)
//	Dados dos arrays de enteros que ya están ordenados de menor a mayor (puedes crearlos directamente en el código o pedirlos), implementa un método que los mezcle en un tercer array que también debe quedar ordenado.
//	Restricción: No vale unir los arrays y luego aplicar un algoritmo de ordenación. Debes ir recorriendo ambos arrays simultáneamente e insertando el menor elemento de cada uno en el nuevo array en su posición correcta (algoritmo tipo Merge).
//	Ejemplo: Array A: [1, 5, 10], Array B: [2, 4, 8]. Resultado: [1, 2, 4, 5, 8, 10].
	
	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[] {1, 5, 10};
		int array1[] = new int[] {2, 4, 8};
		
		mostrarArray(array);
		array1 = mostrarArray(array1);
		ordenacionDeArray(array, array1);	
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static int[] mostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
		return array;
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void ordenacionDeArray(int array[], int array1[]) {
		int array3[] = new int[array.length + array1.length];
		int indice = 0;
		int i = 0;
		int j = 0;
		for (; i < array.length && j < array1.length ;) {	
				if (array[i] < array1[j]) {
					array3[indice] = array[i];
					i++;
					indice++;
				}else if (array1[j] < array[i]) {
					array3[indice] = array1[j];
					j++;
					indice++;
				}else if (array1[j] == array[i]) {
					array3[indice] = array[i];
					i++;
					indice++;
					array3[indice] = array1[j];
					indice++;
					j++;
				}
		}
		
		for ( ; i < array.length; i++) {
	        array3[indice] = array[i];
	        indice++;
	    }

	    for ( ; j < array1.length; j++) {
	        array3[indice] = array1[j];
	        indice++;
	    }
		System.out.println("Array fusionada : ");
		array3 = mostrarArray(array3);
	}


}