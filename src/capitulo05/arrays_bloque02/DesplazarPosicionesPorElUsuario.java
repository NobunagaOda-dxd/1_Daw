package capitulo05.arrays_bloque02;

import java.util.Random;
import java.util.Scanner;

public class DesplazarPosicionesPorElUsuario {

//		5º.- Realiza un ejercicio igual al anterior, pero en el que el usuario pueda indicar la cantidad de posiciones que deseamos desplazar.  
//		Debes realizar el ejercicio mediante un método que admita el array como argumento, un número entero indicando el número de posiciones que se debe desplazar y realice la acción pedida. 
//		Cabecera del método 'public static void desplazaCiclicoDerecha (int a[], int posiciones)'
		
		
		public static void main(String[] args) {

			int array[] = new int [5];
			int numeroDePosiciones = 0;
			
			inicializamosArray(array);
			mostrarArray(array);
			cambiamosValores(array,numeroDePosiciones);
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
		
		public static void cambiamosValores(int array[] , int numeroDePosiciones) {
			Scanner sc = new Scanner(System.in);
			int aux , num;
			
			System.out.print("Introduce el numero de posiciones que quieres mover = ");
			numeroDePosiciones = sc.nextInt();
			
			for (int i = 0; i < numeroDePosiciones; i++) {
				aux = array[4];
				
				for (int j = 0; j < array.length; j++) {
					num = array[j];
					array[j] = aux;
					
					aux = num;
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
