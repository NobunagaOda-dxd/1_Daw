package ExamenesPruebasString4;

import java.util.Iterator;
import java.util.Random;

public class ValoresDeArrayEnSegundoArrayDesordenados {
	
//	b. (2,5 puntos) Crea una clase con un método “main” que cree un array de 5 posiciones con números
//	generados al azar entre 0 y 100. Muestra el array. Crea un nuevo array de 5 posiciones en el que
//	copies los números del primer array en posiciones aleatorias del segundo array. No puedes repetir
//	números del primer array en el segundo array.
	
	public static void main(String[] args) {

		int array[] = new int[5];
		int array2[] = new int[5];
		
		Inicializar(array);
		AsignarPosicionesArray2(array , array2);
		MostrarArray(array2);

	}

	public static void Inicializar(int array[]) {
	Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0 , 101);
		}
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	/**
	 * 
	 * @param array
	 * @param array2
	 */
	
	public static void AsignarPosicionesArray2(int array[] , int array2[]) {
		Random rand = new Random();
		int num;
		for (int i = 0; i < array.length; i++) {
			do {
			num = rand.nextInt(array2.length);				
			} 
			while (array2[num] != 0);
			array2[num] = array[i];
	   }
    }
	
	public static void MostrarArray(int array2[]) {
			for (int i = 0; i < array2.length; i++) {
				System.out.print(array2[i] + " ");
			}
			
		}

}
