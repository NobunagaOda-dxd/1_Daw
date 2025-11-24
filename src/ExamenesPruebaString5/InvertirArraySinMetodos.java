package ExamenesPruebaString5;

import java.util.Random;

public class InvertirArraySinMetodos {
	
//	a. (2,5 puntos – Dificultad baja) Invertir un array, sin elementos auxiliares. Crea un array con 10 posiciones
//	de números al azar entre -100 y 100. Crea un método que reciba este array y consiga invertir el orden de
//	todos los elementos del mismo, sin recurrir a la creación de otro array.
	
	public static void main(String[] args) {

		int array[] = new int[10];
		int indice = 0;
		
		InicializarArray(array);
		MostrarArray(array);
		InvertirOrden(array , indice);
		MostrarArray(array);
	}
	
	public static void InicializarArray(int array[]) {
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(-100 , 100);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void MostrarArray(int array[]) {
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] +  " ");;
		}
		System.out.println();

	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void InvertirOrden(int array[] , int indice) {
		indice = 0;
		int fin = array.length -1;
		
		do {
			int temp = array[indice];
			array[indice] = array[fin];
			array[fin] = temp;
			indice++;
			fin--;
		} while (indice < fin);
		
	}

}
