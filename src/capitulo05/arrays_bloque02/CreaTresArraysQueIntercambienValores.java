package capitulo05.arrays_bloque02;

import java.util.Random;

public class CreaTresArraysQueIntercambienValores {

	public static void main(String[] args) {
		

//2º.- Realiza un ejercicio que inicialice dos arrays de 150 elementos enteros al azar entre 0 y 100. 
//Debes crear un tercer array, compuesto de la siguiente forma: en los elementos de índice impar del tercer array debes copiar los elementos de índice impar del primer array; 
//en los elementos de índice par del tercer array debes copiar los elementos de índice par del segundo array. 
//Debes realizar el ejercicio mediante un método que admita los arrays como argumentos y realice la acción pedida. 
//Cabecera del método 'public static int[] creaTercerArray (int a1[], int a2[])'
		
		int array1[] = new int[150];
		int array2[] = new int [150];
		int array3[] = new int [150];
		inicializamosPrimerArray(array1);
		inicializamosSegundoArray(array2);
		cambioDevaloresDeTercerArray(array1 , array2 ,array3);
		muestraArray1(array1);
		muestraArray2(array2);
		muestraArray2(array3);

	}

	
	public static void inicializamosPrimerArray(int array1[]) {
		Random rand = new Random();
		for (int i = 0; i < array1.length; i++) {
			array1[i] = rand.nextInt(0 , 101);
		}
		
	}
	
	/**
	 * 
	 * @param array1
	 */
	
	public static void muestraArray1(int array1[]) {
		System.out.println("Primer Array:");
		for (int i = 0; i < array1.length; i++) {
			System.out.print(array1[i]+ " , ");
		}
		
		System.out.println();
	}
	
	/**
	 * 
	 * @param array2
	 */
	
	public static void inicializamosSegundoArray(int array2[]) {
		Random rand = new Random();
		for (int i = 0; i < array2.length; i++) {
			array2[i] = rand.nextInt(0 , 101);
		}
		
	}
	
	/**
	 * 
	 */
	
	public static void muestraArray2(int array2[]) {
		System.out.println("Segundo Array:");
		for (int i = 0; i < array2.length; i++) {
			System.out.print(array2[i]+ " , ");
		}
		System.out.println();
	}
	
	/**
	 * 
	 * @param array1
	 * @param array2
	 */
	
	public static void cambioDevaloresDeTercerArray(int array1[],int array2[],int array3[]) {
		for (int i = 0; i < array3.length; i++) {
			
			if (i % 2 != 0) {
				array3[i] = array1[i];
			}
			
			if (i % 2 == 0) {
				array3[i] = array2[i];
			}
			
		}
		
	}
	
	/**
	 * 
	 */
	
	public static void muestraArray3(int array3[]) {
		System.out.println("Tercer Array:");
		for (int i = 0; i < array3.length; i++) {
			System.out.print(array3[i]+ " , ");
		}
		
	}
	
	
	
}
