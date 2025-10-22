package capitulo05.arrays_bloque02;

import java.util.Iterator;
import java.util.Random;


public class CambiarValores {

	public static void main(String[] args) {
	
//		1º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre -100 y 100. Debes conseguir que todos los números pares del array cambien de signo, 
//		los positivos deben pasar a negativos y viceversa. Debes realizar el ejercicio mediante un método que admita el array como argumento y realice la acción pedida.
//		Cabecera del método 'public static void cambiaSignoEnValores(int array[])'1º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre -100 y 100. 
//		Debes conseguir que todos los números pares del array cambien de signo, los positivos deben pasar a negativos y viceversa. 
//		Debes realizar el ejercicio mediante un método que admita el array como argumento y realice la acción pedida. 
//		Cabecera del método 'public static void cambiaSignoEnValores(int array[])'
		
		int array[] = new int [150];
		
		inicialiceArray(array);
		muestraArray(array);
		cambiaSignoEnValores(array);
		muestraArrayCambiada(array);
		
		/**
		 * 
		 */
	}
		public static void inicialiceArray(int array[]) {
			Random rand = new Random();
			for (int i = 0; i < array.length; i++) {
				array[i] = rand.nextInt(-101 , 100);
			}
			
		}
		
		/**
		 * 
		 * @param array
		 */
		
		public static void muestraArray(int array[]) {
			System.out.println("Array sin cambios :");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			
		}
	
	/**
	 * 	
	 * @param array
	 */
		
		public static void cambiaSignoEnValores(int array[]) {
			System.out.println();
			for (int i = 0; i < array.length; i++) {
				if (array[i] % 2 == 0) {
					array[i] = - array[i];
				}
			}
			
			
		}
		
		/**
		 * 
		 * @param array
		 */
		
		public static void muestraArrayCambiada(int array[]) {
			System.out.println("Array con cambios: ");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			
		}
	
		
	
}