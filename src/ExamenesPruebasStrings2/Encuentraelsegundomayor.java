package ExamenesPruebasStrings2;

import java.util.Iterator;
import java.util.Random;

public class Encuentraelsegundomayor {
	
//	1. (2 puntos – Dificultad baja) Segundo elemento mayor de un array. Implementa un programa que
//	encuentre el segundo elemento más grande en un arreglo de enteros.
	
	public static void main(String[] args) {
		
		int array[] = new int[5];
		
		inicializar(array);
		mostrarArray(array);
		ordenacion(array);

		int segundomayor = ordenacion(array);
		System.out.println("El segundo mayor es = " + segundomayor);

	}
	
	public static void inicializar(int array[]){
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0,101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void mostrarArray(int array[]){
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
		System.out.println();
	}

	public static int ordenacion(int array[]){
		int aux;
		int segundomayor = 0;
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] < array[j]) {
					aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
			segundomayor = array[1];
		}
		
		return segundomayor;
	}


}
