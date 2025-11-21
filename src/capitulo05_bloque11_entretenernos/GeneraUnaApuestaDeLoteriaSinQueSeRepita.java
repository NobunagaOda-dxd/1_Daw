package capitulo05_bloque11_entretenernos;

import java.util.Random;

public class GeneraUnaApuestaDeLoteriaSinQueSeRepita {
	
//	1.- Realiza un programa que genere una apuesta aleatoria de la lotería primitiva. Consiste en generar seis números y otro complementario entre 1 y 49
//	que no se repitan. Ejemplo: Combinación: 2 14 20 37 39 41 complementario: 13. Utiliza un array, 
//	en el ejemplo expuesto sería un array de 7 posiciones correspondiendo la séptima posición al "complementario" de la loteria.
	
	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[7];
		int num = 0;
		
		for (int i = 0; i < array.length; i++) {
			 num = rand.nextInt(1 , 49);
			array[i] = num;
		}
		
		ComprobarQueNohayaRepetidos(array,num,rand);
		MostrarArray(array);
	}

	public static int[] ComprobarQueNohayaRepetidos(int array[] , int num , Random rand) {
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] == array[j]) {
					num = rand.nextInt(1 , 49);
					array[i] = num;
				}
			}
		}
		return array;
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void MostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
	}
	
	
}
