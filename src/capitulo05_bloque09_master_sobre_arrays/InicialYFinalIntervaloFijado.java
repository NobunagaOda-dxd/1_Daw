package capitulo05_bloque09_master_sobre_arrays;

import java.util.Random;
import java.util.Scanner;

public class InicialYFinalIntervaloFijado {

//2.- Realiza un programa que pida 10 números por teclado y que los almacene en un array. A continuación se mostrará 
//el contenido de ese array junto al índice (0 – 9). Seguidamente el programa pedirá dos posiciones a las que llamaremos “inicial” y “final”. 
//Se debe comprobar que inicial es menor que final y que ambos números están entre 0 y 9. 
//El programa deberá desplazar todos los elementos del array a la derecha una posición, pero dejando intacto el intervalo interior. 
//Al final se debe mostrar el array resultante.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int array[] = new int[10]; 
		int max = 0;
		int min = 0;
		
		IntroducirValores(array);
		MostrarArray(array);
		PedirPosicionYComprobar(array , min , max);
		DesplazarCiclicoMenosIntervalo(array , min , max);
		MostrarArray(array);
		
	}
	
	public static void IntroducirValores(int array[]) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		
//		for (int i = 0; i < array.length; i++) {
//			System.out.print("Introduce los valores que quieres almacenar = ");
//			array[i] = sc.nextInt();
//		}
		
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0,101);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void MostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print( array[i] + " ");
			System.out.print("Indice = " + i);
			System.out.println();
		}
	}
	/**
	 * 
	 * @param array
	 * @return 
	 */
	public static int[] PedirPosicionYComprobar(int array[] , int min , int max) {
		Scanner sc = new Scanner(System.in);
		System.out.println();
			do {
			System.out.print("Introduce poscion menor = ");
			min = sc.nextInt();
			System.out.println();
			System.out.print("Introduce poscion mayor = ");
			max = sc.nextInt();
			System.out.println();
			} while (min < 0 || max > 9 || min >= max);
	        return new int[]{min, max};
		}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void DesplazarCiclicoMenosIntervalo(int array[] , int min , int max) {
		int n = array.length;
        int fin = array[n - 1];

        for (int i = n - 1; i > 0; i--) {
            if ((i >= min && i <= max) || (i - 1 >= min && i - 1 <= max)) {
                continue;
            }
            array[i] = array[i - 1];
        }

        if (0 < min || 0 > max) {
            array[0] = fin;
        }
		
	}
}
