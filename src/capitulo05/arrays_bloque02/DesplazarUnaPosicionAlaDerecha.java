package capitulo05.arrays_bloque02;

import java.util.Iterator;
import java.util.Random;

public class DesplazarUnaPosicionAlaDerecha {


//4º.- Realiza un ejercicio en que inicialice un array de 5 elementos enteros al azar entre 0 y 100. Debes conseguir que se desplacen los números un lugar a su derecha, de manera que el 
//desplazamiento sea circular, si un número sale por la derecha volverá a entrar por la izquierda. Ejemplo: 1 2 3 4 5 pasa a ser 5 1 2 3 4 que pasa a ser 4 5 1 2 3. 
//Debes realizar el ejercicio mediante un método que admita el array como argumento y realice la acción pedida. 
//Cabecera del método 'public static void desplazaCiclicoDerecha (int a[])'.
	
	public static void main(String[] args) {

		int array[] = new int [5];
		
		inicializamosArray(array);
		mostrarArray(array);
		cambiamosValores(array);
		mostrarArrayCambiados(array);
		
	}

	
	public static void inicializamosArray(int array[]) {
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0 , 101);
		}
		
	}
	
/**
 * 	
 * @param array
 */
	
	public static void mostrarArray(int array[]) {
		System.out.println("Array sin cambios :");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i]+ " , ");
		}
		System.out.println();
	}
	
/**
 * 
 * @param array
 */
	
	public static void cambiamosValores(int array[]) {
		
		int aux , num;
		aux = array[4];
		for (int i = 0; i < array.length; i++) {
			num = array[i];
			array[i] = aux;
			
			aux = num;
		}
		
	}
/**
 * 
 * @param array
 */
	
	public static void mostrarArrayCambiados(int array[]) {
		System.out.println("Array con cambios :");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i]+ " , ");
		}
		
	}

	/*
	 * 
	 */
	
}
