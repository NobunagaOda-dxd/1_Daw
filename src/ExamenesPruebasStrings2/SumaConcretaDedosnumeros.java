package ExamenesPruebasStrings2;

import java.util.Random;
import java.util.Scanner;

public class SumaConcretaDedosnumeros {
	
//	2. (2puntos – Dificultad media) Suma concreta de dos números en array. Dado un array de números
//	enteros, encuentra los dos elementos cuya suma sea igual a un valor determinado por el usuario.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int array[] = new int[5];
		int num;
		
		
		System.out.print("Introduce el numero de la suma de dos elementos que quieras encontrar = ");
		num = sc.nextInt();
		System.out.println();
	
		inicializaArray(array);
		mostrarArray(array);
		comprobarSuma(array,num);
		boolean es = comprobarSuma(array,num);
		
		if (es) {
            System.out.println("Sí existen dos números que sumen = " + num);
        } else {
            System.out.println("No existen dos números que sumen = " + num);
        }
				
	}
	
	public static void inicializaArray(int array[] ) {
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0 , 101);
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
	
	public static boolean comprobarSuma(int array[] , int num) {
		boolean essuma = true;
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] + array[j] == num) {
	                System.out.println("Los números que suman " + num + " son: " + array[i] + " y " + array[j]);
					return true;
				}
			}
			
		}
		return false;
	}

}
