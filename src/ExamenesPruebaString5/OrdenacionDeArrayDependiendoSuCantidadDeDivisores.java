package ExamenesPruebaString5;

import java.util.Random;

public class OrdenacionDeArrayDependiendoSuCantidadDeDivisores {
	
//	c. (2,5 puntos – Dificultad media) Ordenación de un array dependiendo de su cantidad de divisores.
//	Escribe un programa que genere un array de 10 elementos. Debes ordenar el array de cada número. En la
//	parte izquierda debes comenzar por el número con menor cantidad de divisores. La ordenación del array
//	debe llevarse a cabo en un método.
	
	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[10];
		
		InicializarArray(array);
		MostrarArray(array);
		OrdenarArray(array);
		MostrarArray(array);

	}

	public static void InicializarArray(int array[]) {
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0, 101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void MostrarArray(int array[]) {
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] +  " ");
		}
		System.out.println();

	}
	/**
	 * 
	 * @param array
	 */
	public static void OrdenarArray(int array[]) {
		int num = 1;
		int num1 = 1;
		int divisores = 0;
		int divisores1 = 0;
		int aux = 0;
		
		for (int i = 0; i < array.length; i++) {
		for (int j = i + 1; j < array.length; j++) {
			num = 1;
			num1 = 1;
			divisores = 0;
			divisores1 = 0;
			while (num <= array[i]) {
				if (array[i] % num == 0) {
					divisores++;
				}
				num++;
			}
			while (num1 <= array[j]) {
				if (array[j] % num1 == 0) {
					divisores1++;
				}
				num1++;
			}
			if (divisores > divisores1) {
				 aux = array[i];
				array[i] = array[j];
				array[j] = aux;
			}
		}	
	}
		

	}
}
