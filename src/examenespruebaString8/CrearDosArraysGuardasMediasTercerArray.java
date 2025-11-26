package examenespruebaString8;

import java.util.Random;

public class CrearDosArraysGuardasMediasTercerArray {

	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[5];
		int array1[] = new int[5];
		
		inicializarArray(array, array1, rand);
		mostrarArray(array);
		array1 = mostrarArray(array1);
		mediaDeDosArrays(array, array1);
	}

	public static void inicializarArray(int array[], int array1[], Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0, 101);
		}
		
		for (int i = 0; i < array1.length; i++) {
			array1[i] = rand.nextInt(0, 101);
		}
	}
	
	/**
	 * 
	 * @param array
	 * @return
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
	 * @param array1
	 */
	
	public static void mediaDeDosArrays(int array[], int array1[]) {
		int suma = 0;
		int media[] = new int[5];
		int indice = 0;
		for (int i = 0; i < array1.length; i++) {
			suma = 0;
			for (int j = 0; j < array1.length; j++) {
				if (i == j) {
					suma = array[i] + array1[j];
					 media[indice] = suma / 2;
				}
			}
			indice++;
		}
		System.out.println("Las medias de ambas arrays son :");
		media = mostrarArray(media);
	}

}
