package examenCompleto1;

import java.util.Random;

public class InvertirArraySinUsarOtroArray {
	
//	(2 puntos - Dificultad Baja) Invertir un array "in-place" (Arrays)
//	1 Ejercicio recuperado del examen del 21/11/2024.
//	Crea un array con 10 posiciones de números generados al azar entre -100 y 100.
//	Debes implementar un método que reciba este array y consiga invertir el orden de todos sus elementos.
//	Restricción importante: Debes hacerlo sin recurrir a la creación de otro array auxiliar; debes modificar el array original intercambiando los elementos de posición
	
	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[10];
	
		inicializarArray(array, rand);
		mostrarArray(array);
		cambiarOrden(array);
	}
	
	/**
	 * 
	 * @param array
	 * @param rand
	 */
	
	public static void inicializarArray(int array[] , Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(201)-100;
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
	 */
	
	public static void cambiarOrden(int array[]) {
		
		for (int i = array.length -1; i >= 0; i--) {
			System.out.print(array[i] + " ");
		}
	}
	
	
}
