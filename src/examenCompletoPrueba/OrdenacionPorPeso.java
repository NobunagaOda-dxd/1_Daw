package examenCompletoPrueba;

import java.util.Random;

public class OrdenacionPorPeso {
	
//	(2 puntos - Dificultad Media) Ordenación por "Peso" de Dígitos (Ordenación)
//	Escribe un programa que genere un array de 10 números enteros aleatorios entre 1 y 100. Debes implementar un método de ordenación (Burbuja, Selección o Inserción, el que prefieras) que ordene el array, pero con un criterio especial:
//	Un número se considera "mayor" que otro si la suma de sus dígitos es mayor.
//	Si la suma de sus dígitos es igual, se mantiene el orden numérico natural.
//	Ejemplo: Entre el número 15 (suma 6) y el 8 (suma 8), el 8 debe ir después del 15 en una ordenación ascendente. Entre 21 (suma 3) y 12 (suma 3), se ordenan por valor (12 va antes que 21).
	
	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[10];
		
		inicializarArray(array, rand);
		mostrarArray(array);
		ordenacionDeArray(array);	
		mostrarArray(array);
	}
	
	public static void inicializarArray(int array[], Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(1 , 100);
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
	
	public static void ordenacionDeArray(int array[]) {
		int suma = 0;
		int suma1 = 0;
		int num = 0;
		int num1 = 0;
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				num = array[i];
				num1 = array[j];
				suma = 0;
				suma1 = 0;
				while (num > 0) {
					suma += num % 10;
					num = num / 10;
				}
				
				while (num1 > 0) {
					suma1 += num1 % 10;
					num1 = num1 / 10;
				}
				
				if (suma > suma1) {
					int aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
	}


}
