package ExamenesPruebasStrings2;

import java.util.Random;

public class NumeroConMasRepeticiones {
	
//	(2 puntos – Dificultad media) Número con más repeticiones. Dado un array de 50 elementos
//	creados al azar cuyos valores oscilan entre 1 y 30. Localiza el valor numérico que más se repite
//	dentro del array e indica en consola el valor y el número de repeticiones.
	
public static void main(String[] args) {
		
		int array[] = new int[50];
		
		inicializar(array);
		mostrarArray(array);
		mostrarArray(array);
		
		int mayorRepeticiones = EncontrarElNumeroConMasRepeticiones(array);
		System.out.println("Tu numero con mayor repeticiones = " + mayorRepeticiones);

	}
	
	public static void inicializar(int array[]){
		Random rand = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(1,30);
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static void mostrarArray(int array[]){
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
		System.out.println();
	}
	
    /**
     * 
     * @param array
     * @return
     */
	
	public static void ordenacion(int array[]){
		int aux;		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] > array[j]) {
					aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
	}
	
	/**
	 * 
	 * @param array
	 */
	
	public static int EncontrarElNumeroConMasRepeticiones(int array[]){
		int repeticiones = 0;
		int repeticionesMax  = 0;
		int numeroMasRepetido = 0;
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				repeticiones++;
				if (array[i] != array[j]) {
					if (repeticiones > repeticionesMax) {
						repeticionesMax = repeticiones;
						numeroMasRepetido = array[i];
					}
					repeticiones = 0;
				}
			}
		}
		return numeroMasRepetido;
	}

}
