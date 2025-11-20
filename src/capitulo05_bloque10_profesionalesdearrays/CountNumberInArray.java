package capitulo05_bloque10_profesionalesdearrays;

import java.util.Random;
import java.util.Scanner;

public class CountNumberInArray {
	
//	4.- Realiza un método llamado "countOccurrences", que reciba:
//		- Un array de números enteros.
//		- Un valor entero.
//		El método debe devolver un valor entero, que corresponda con el número de veces que el valor entero recibido como segundo parámetro 
//		exista dentro del array recibido como primer parámetro.
		
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int array[] = new int [50];
		int numAencontrar;
		int OcurrenciasEncontradas;
		
		InicializarArray(array);
		mostrarArray(array);
		
		System.out.print("Introduce el numero que quieres contar en el array = ");
		numAencontrar = sc.nextInt();
		
		OcurrenciasEncontradas = ContarOcurrencias(array , numAencontrar);
		System.out.println(OcurrenciasEncontradas);
		
	}
	
	public static void InicializarArray(int array[]) {
		Random rand = new Random();
		
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0,101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void mostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	/**
	 * 
	 * @param array
	 * @param numAencontrar
	 * @return
	 */
	
	public static int ContarOcurrencias(int array[], int numAencontrar){
		int ocurrencias = 0;
		
		for (int i = 0; i < array.length; i++) {
			if (array[i] == numAencontrar) {
				ocurrencias++;
			}
		}
		return ocurrencias;
	}
	
}
