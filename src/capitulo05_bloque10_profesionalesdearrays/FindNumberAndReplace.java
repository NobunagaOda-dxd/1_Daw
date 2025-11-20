package capitulo05_bloque10_profesionalesdearrays;

import java.util.Scanner;

public class FindNumberAndReplace {

//2.- Un método llamado "findAndReplace", que reciba:
//- Un array de números enteros.
//- Un valor entero que debe buscarse en el array.
//- Un valor entero que debe servir para reemplazar.
//El método buscará todas las ocasiones en las que el segundo parámetro aparezca dentro del array y reemplazará ese valor con el valor del tercer parámetro.
//El método main debe crear un array, imprimirlo en consola, llamar al método "findAndReplace" y volver a imprimir el array en consola.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int array[] = new int[5];
		int num = 0;
		int num2 = 0;
		
		System.out.print("Introduce el numero que quieres buscar en el array = ");
		num = sc.nextInt();
		System.out.println();
		System.out.print("Introduce el numero con el que lo vas a remplazas = ");
		num2 = sc.nextInt();
		
		ShowArray(array);
	    array = FindAndReplace(array, num, num2);
	    for (int j = 0; j < array.length; j++) {
	    	System.out.print(array[j] + " ");	
		}
	   
	}

	public static void ShowArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			array[i] = i;
		}
		
		for (int i = 0; i < array.length; i++) {
			System.out.print( array[i] + " ");
		}
		System.out.println();
	}
	
	
	/**
	 * 
	 * @param array
	 * @param num
	 * @param num2
	 * @return
	 */
	
	public static int[] FindAndReplace(int array[], int num , int num2) {
		int array1[] = new int[array.length];
		for (int i = 0; i < array.length; i++) {
			if (array[i] != num) {
				array1[i] = array[i];
			}else if (array[i] == num) {
				array1[i] = num2;
			}
		}
		return array1;
	}

}
