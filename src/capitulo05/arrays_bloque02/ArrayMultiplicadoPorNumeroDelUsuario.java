package capitulo05.arrays_bloque02;

import java.util.Random;
import java.util.Scanner;

public class ArrayMultiplicadoPorNumeroDelUsuario {
	public static void main(String[] args) {
		
//		3º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. 
//		Debes conseguir multiplicar cada uno de los elementos del array por un número determinado, pedido al usuario. 
//		Debes realizar el ejercicio mediante un método que admita el array como argumento, además del número por el que multiplicar y realice la acción pedida. 
//		Cabecera del método 'public static void multiplicaValoresPorFactor (int a[], int factor)'

		int array[] = new int [150];
		int factordeusuario = 0;
		
		inicializarArray(array);
		muestraArray(array);
		cambiarvaloresAlArray(array , factordeusuario);
		muestraArrayCambiada(array);
	}
	
		/**
		 * 
		 * @param array
		 */
		
		public static void  inicializarArray (int array[]) {
			Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0 , 101);
		}
		System.out.println();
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
			System.out.println();
		}
	
		/**
		 * 
		 */
		
		public static void cambiarvaloresAlArray(int array[], int factordeusuario) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Introduce valor por el cual se va a multplicar array = ");
			factordeusuario = sc.nextInt();
			for (int i = 0; i < array.length; i++) {
				array[i] = array[i] * factordeusuario;
			}
			System.out.println();
		}
		
		/**
		 * 
		 */
		
		public static void muestraArrayCambiada(int array[]) {
			System.out.println("Array con cambios :");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			
		}
		
		
		
		
}



