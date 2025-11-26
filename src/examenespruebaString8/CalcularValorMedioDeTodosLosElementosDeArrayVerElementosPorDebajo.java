package examenespruebaString8;

import java.util.Random;

public class CalcularValorMedioDeTodosLosElementosDeArrayVerElementosPorDebajo {


		public static void main(String[] args) {
			Random rand = new Random();
			int array[] = new int[100];
			
			inicializarArray(array, rand);
			calcularMediaYPorcentaje(array);
		}
		
		/**
		 * 
		 * @param array
		 * @param rand
		 */
		
		public static void inicializarArray(int array[], Random rand) {
			for (int i = 0; i < array.length; i++) {
				array[i] = rand.nextInt(201)-100;
			}
		}
		
		/**
		 * 
		 * @param array
		 * @param rand
		 */
		
		public static void calcularMediaYPorcentaje(int array[]) {
			int suma = 0;
			float media = 0;
			int contador = 0;
			float porcentaje = 0;
			
			for (int i = 0; i < array.length; i++) {
				suma += array[i]; 
			}
			
			media = suma/100.0f;
			
			for (int i = 0; i < array.length; i++) {
				if (media > array[i]) {
					contador++;
				}
			}
			
			porcentaje = (contador/100.0f)*100;
			porcentaje = Math.round(porcentaje);
			
			System.out.println("Tu media es :");
			System.out.print(media);
			System.out.println();
			System.out.println("Tu porcentaje debajo de la media es :");
			System.out.print(porcentaje + "%");
			
			
		}
		
	
}		