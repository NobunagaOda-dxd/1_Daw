package examenesPruebaString7;

import java.util.Scanner;

public class Introduce10NumerosPorTecladoYOrdenalo {
	
//	a. (2.5 puntos) Crea una clase con un método “main” que lea 10 números por teclado, los almacene
//	en un array, muestre dicho array, los ordene de forma descendente por cualquier método que
//	conozcas y vuelva a mostrar el array. Todo debe llevarse a cabo mediante métodos.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int array[] = new int [10];
		
		inicializarArray(array, sc);
		mostrarArray(array);
		ordenarArray(array);
		mostrarArray(array);
	}
	
	public static void inicializarArray(int array[], Scanner sc) {
		for (int i = 0; i < array.length; i++) {
			System.out.print("Introduce tu " + i + " numero = ");
			array[i] = sc.nextInt();
		}
	}
	public static void mostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	public static void ordenarArray(int array[]) {
		int aux = 0;
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] < array[j]) {
					aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
	}

}
