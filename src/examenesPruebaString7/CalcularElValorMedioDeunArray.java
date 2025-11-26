package examenesPruebaString7;

import java.util.Random;

public class CalcularElValorMedioDeunArray {
	
//	d. (2.5 puntos) Crea una clase con un método “main” que cree un array de 100 posiciones y rellene
//	el array con valores al azar entre -100 y 100. Calcula el valor medio de todos los del array.
//	Calcula el porcentaje de todos números del array que están debajo del valor medio
	
	public static void main(String[] args) {
		Random rand = new Random();
		int array[] = new int[100];
		
		inicializarArray(array, rand);
		calcularvalormedio(array);
	}
	public static void inicializarArray(int array[], Random rand) {
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(201)-100;
		}
	}
	
	public static void calcularvalormedio(int array[]) {
		int suma = 0;
		float media = 0;
		int numerosD = 0;
		float mediaD = 0;
		
		for (int i = 0; i < array.length; i++) {
			suma += array[i];
		}
		
		media = suma / 100.0f;
		
		for (int i = 0; i < array.length; i++) {
			if (array[i] < media) {
				numerosD++;
			}
		}
		
		mediaD = (numerosD / 100.0f)*100;
		
		System.out.print("La media total es = "+ media);
		System.out.println();
		System.out.print(" La media por debajo es = " + mediaD);
		
	}

}
