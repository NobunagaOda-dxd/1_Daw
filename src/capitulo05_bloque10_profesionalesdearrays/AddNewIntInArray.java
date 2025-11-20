package capitulo05_bloque10_profesionalesdearrays;

import java.util.Random;
import java.util.Scanner;

public class AddNewIntInArray {
	
//	3.- Realiza un método llamado "addInteger", que reciba:
//		- Un array de números enteros.
//		- Un valor entero.
//		Dentro del método debes:
//		- Crear un nuevo array, cuya longitud sea la del array recibido como primer parámetro + 1.
//		- Copiar el array del primer parámetro en el array creado dentro del método, elemento tras elemento.
//		- Agregar el nuevo elemento al final del nuevo array.
//		- El método debe devolver un array de tipo entero. Main debe recoger el array devuelto e imprimirlo en consola.
	
	public static void main(String[] args) {
		Random rand = new Random();
		Scanner sc = new Scanner(System.in);
		int tamaño;
		System.out.print("Introduce de que tamaño quieres que sea el array = ");
		tamaño = sc.nextInt();
		
		int array[] = new int [tamaño];
		int fin[] = new int [tamaño +1];
		InicializarArray(array,rand);
		MostrarPrimerArray(array);
		fin = GenerarNuevoArray(array,rand,tamaño);
		MostrarPrimerArray(fin);

		
	}

	public static void InicializarArray(int array[] , Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0,101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void MostrarPrimerArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	/**
	 * 
	 * @param array
	 * @param rand
	 * @return 
	 */
	
	public static int[] GenerarNuevoArray(int array[] , Random rand, int tamaño) {
		int arraymasuno[] = new int [tamaño+1];
		for (int i = 0; i < array.length; i++) {
			arraymasuno[i] = array[i];				
			}			
		
			arraymasuno[arraymasuno.length - 1] = rand.nextInt(0 , 101);
			
		return arraymasuno;
	}

}
