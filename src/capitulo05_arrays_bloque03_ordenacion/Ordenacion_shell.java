package capitulo05_arrays_bloque03_ordenacion;

import java.util.Random;

public class Ordenacion_shell {
		
	public static void main(String[] args) {


//3º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 1.000. 
//Una vez que lo hayas conseguido debes realizar implementar el algoritmo de ordenación llamado "Shell", 
//con el objetivo de ordenar el array completamente. Puedes consultar el siguiente enlace http://lwh.free.fr/pages/algo/tri/tri_shell_es.html

		
			int array[] = new int [150];
			
			inizializaArray(array);
			muestraArray(array);
			ordenacion(array);
			muestraArrayCambio(array);
			
		}

		public static void  inizializaArray (int array[]) {
			Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0 , 1001);
		}
	}
		
	/**
	 * 
	 * @param array
	 */
		
		public static void muestraArray(int array[]) {
			System.out.println("Array sin ordenar :");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			System.out.println();	
		}	
		
		/**
		 * 
		 */
		
		public static void ordenacion(int array[]) {
			int n = array.length;
		    int salto = n / 2;
		    
			while (salto > 0) {
		        for (int i = salto; i < n; i++) {
		            int aux = array[i];
		            int j = i;

		            while (j >= salto && array[j - salto] > aux) {
		                array[j] = array[j - salto];
		                j -= salto;
		            }
		            array[j] = aux;
		        }
		        salto /= 2;
		    }
		}
		
		/**
		 * 
		 * @param array
		 */
		
		public static void muestraArrayCambio(int array[]) {
			System.out.println("Array ordenada :");
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i]+ " , ");
			}
			System.out.println();	
		}	
		
		/**
		 * 
		 */
		
	}