package examenespruebaString8;

import java.util.Random;

public class GeneraArray25PasaAmatrizDe5x5 {

	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[25];
		
		inicializarArray(array, rand);
		mostrarArray(array);
		pasarDeArrayAMatiz(array);
	}
	
	/**
	 * 
	 * @param array
	 * @param rand
	 */
	
	public static void inicializarArray(int array[], Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0, 101);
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
		System.out.println();
		return array;
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void pasarDeArrayAMatiz(int array[]) {
		
		int m[][] = new int[5][5];
		int indice = 0;
//		if (Math.sqrt(array.length) ) {
//			
//		}
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = array[indice];
				indice++;
			}
		}
		/**
		 * 
		 */
		System.out.println("Matriz:");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}
	}
	
}
