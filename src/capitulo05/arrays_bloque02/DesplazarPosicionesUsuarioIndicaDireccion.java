package capitulo05.arrays_bloque02;

import java.util.Random;
import java.util.Scanner;

public class DesplazarPosicionesUsuarioIndicaDireccion {

//		6º.- Realiza un ejercicio igual al anterior, en el que el usuario también pueda determinar la dirección del movimiento. 
//		Debes realizar el ejercicio mediante un método que admita el array como argumento, un número entero indicando el número de posiciones que se debe desplazar,
//		otro número que determine la dirección y realice la acción pedida. Cabecera del método 'public static void desplazaCiclico (int a[], int posiciones, int direccion)'
		
		
		public static void main(String[] args) {

			int array[] = new int [5];
			int numeroDePosiciones = 0;
			int direccion = 0;
			
			inicializamosArray(array);
			mostrarArray(array);
			cambiamosValores(array,numeroDePosiciones,direccion);
			mostrarArrayCambiados(array);
			
		}

		
		public static void inicializamosArray(int array[]) {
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
			System.out.println("Array sin cambios :");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			System.out.println();
		}
		
	/**
	 * 
	 * @param array
	 */
		
		public static void cambiamosValores(int array[] , int numeroDePosiciones , int direccion) {
			Scanner sc = new Scanner(System.in);
			int aux , num;
			
			System.out.print("Introduce el numero de posiciones que quieres mover = ");
			numeroDePosiciones = sc.nextInt();
			
			System.out.print("Introduce 0 para derecha 1 para izquierda = ");
			numeroDePosiciones = sc.nextInt();

			for (int i = 0; i < numeroDePosiciones; i++) {
				if (direccion == 0) {
					aux = array[4];
					for (int j = 0; j < array.length; j++) {
						num = array[j] ;
						array[j] = aux ;
						aux = num ;
					}
				}
				else if (direccion == 1) {
					aux = array[0];
					for (int j = array.length; j > 0; j--) {
						num = array[j - 1] ;
						array[j-1] = aux ;	
						aux = num ;
						
					}	
						
				}		
			}
		 }
	/**
	 * 
	 * @param array
	 */
		
		public static void mostrarArrayCambiados(int array[]) {
			System.out.println("Array con cambios :");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			
		}

		/*
		 * 
		 */
		
	}
