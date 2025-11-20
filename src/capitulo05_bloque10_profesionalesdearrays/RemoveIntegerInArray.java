package capitulo05_bloque10_profesionalesdearrays;

import java.util.Random;
import java.util.Scanner;

public class RemoveIntegerInArray {
	
//	5.- Realiza un método llamado "removeInteger", que reciba:
//		- Un array de números enteros.
//		- Un valor entero.
//		Si el valor entero recibido como segundo parámetro existe dentro del array recibido como primer parámetro, debes conseguir que ese valor desaparezca del array. Puedes seguir la siguiente guía:
//		a.- Utiliza el método del ejercicio 4 para saber cuántas veces aparece el valor entero (segundo parámetro) dentro del array (primer parámetro).
//		b.- Crea un nuevo array, que tenga la dimensión del array recibido como primer parámetro menos la cantidad de veces que el valor entero del segundo parámetro aparezca en dicho array.
//		c.- Copia todos los elementos del array recibido como primer parámetro, dentro del nuevo array creado por ti en el método. Lógicamente no debes copiar en el array los valores del primer array que coincidan con el valor introducido como segundo parámetro.
//		d.- Devuelve el nuevo array.
//		El método debe devolver "int[]". El método main debe recoger el nuevo array creado e imprimirlo en consola.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int tamaño;
		System.out.print("Introduce de que tamaño quieres que sea el array = ");
		tamaño = sc.nextInt();
		
		int array[] = new int [tamaño];
		int numAencontrar;
		
		InicializarArray(array);
		mostrarArray(array);
		
		System.out.print("Introduce el numero que quieres contar en el array = ");
		numAencontrar = sc.nextInt();
		
		int ocurrencias = ContarOcurrencias(array , numAencontrar);
		int fin[] = new int [tamaño - ocurrencias];
		fin = GenerarNuevoArray(array, tamaño, ocurrencias, numAencontrar);
		mostrarArray(fin);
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
	
	/**
	 * 
	 * @param array
	 * @param tamaño
	 * @param ocurrencias
	 * @param numAencontrar
	 * @return
	 */
	
	public static int[] GenerarNuevoArray(int array[] , int tamaño ,int ocurrencias,int numAencontrar) {
		int arraymenosOcurrencias[] = new int [tamaño - ocurrencias];
		int indice = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] != numAencontrar) {
				arraymenosOcurrencias[indice] = array[i];
				indice++;
			}
		}			
		return arraymenosOcurrencias;
	}
	
}
