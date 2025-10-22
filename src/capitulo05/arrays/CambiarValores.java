package capitulo05.arrays;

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
		Random rand = new Random();
		
		System.out.println("Array original:");
		for (int i = 0; i < array.length; i++) {
		array[i] = rand.nextInt(-101 , 100);	
		System.out.print( array[i] + " , " );
		}
		
		
		System.out.println();
	
	
	
		System.out.println("Cambio de valores:");
		for (int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {
				array[i] = - array[i];
			}
			System.out.print( array[i] + " , " );
		}
		
	
		
	}
}