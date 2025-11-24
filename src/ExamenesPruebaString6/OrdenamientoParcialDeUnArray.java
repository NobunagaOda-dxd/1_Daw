package ExamenesPruebaString6;

import java.util.Random;
import java.util.Scanner;

public class OrdenamientoParcialDeUnArray {
	
//	d. (1.95 puntos) Ordenamiento Parcial de Array (dificultad baja). Dado un array de números enteros,
//	ordena solo una parte de los elementos. Por ejemplo, recibe el array y un rango (i, j). Solo debes ordenar
//	los elementos entre los índices i y j (ambos inclusive) y mantener el resto del array sin cambios. Realiza
//	el ejercicio mediante un método que reciba un array.
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		int array[] = new int[10];
		int min = 0;
		int max = 0;
		
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0 ,101);
		}
		
			System.out.print("Introduce el valor minimo entre 0 y 10 = ");
			min = sc.nextInt();
			System.out.print("Introduce el valor minimo entre 0 y 10 = ");
			max = sc.nextInt();
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		
		System.out.println();
		
		OrdenamientoDeArray(min , max , array);
		
	}
	
	public static void OrdenamientoDeArray(int min , int max , int array[]) {
		int aux = 0;
		
		for (int i = min; i < max; i++) {
			for (int j = i + 1; j < max; j++) {
				if (array[i] > array[j]) {
				 aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}	
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
	}
	
/**
 * 
 */
}
