package ExamenesPruebaString6;

public class EncontrarLosPicos {
	
//	e. (1.95 puntos) Encontrar los ‘picos’ en un Array (dificultad alta). Dentro de un array, un valor es un
//	‘pico’ si es mayor que su vecino anterior y su vecino posterior. Existe la excepción del primer y último
//	elemento, que serán ‘picos’ si son mayores que su vecino. Debes escribir un método que reciba un
//	array de números enteros y devuelva un nuevo array con los picos que haya podido encontrar dentro del
//	array recibido. Por ejemplo, si el método recibe el array {7, 3, 20, 4, 6, 0, 5}, debe devolver el array {7,
//	20, 6, 5}.
	
	public static void main(String[] args) {

		int array[] = new int[] {7, 3, 20, 4, 6, 0, 5};
		int contador = 0;
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
		
		contador = EncontrarPicos(array);
		InsertarPicosEnArray(array, contador);
		
		
	}

	public static int EncontrarPicos(int array[]) {
		int contadorPicos = 0;
		
		for (int i = 0; i < array.length; i++) {
				if (i == 0 && array[i] > array[i + 1]) {
						contadorPicos = contadorPicos + 1;
				 }
				 else if (i == array.length - 1 && array[i] > array[i - 1]) {
					contadorPicos = contadorPicos + 1;
				}
				else if (array[i] > array[i + 1] && array[i] > array[i -1]) {
						contadorPicos = contadorPicos + 1;
					}
				
		}
		
		System.out.println(contadorPicos);
		return contadorPicos;
	}
	
	/**
	 * 
	 * @param array
	 * @return
	 */
	
	public static void InsertarPicosEnArray(int array[], int contador) {
		int picos[] = new int[contador];
		int j = 0;
		for (int i = 0; i < array.length; i++) {
				if (i == 0 && array[i] > array[i + 1]) {
					picos[j++] = array[i];
				 }
				 else if (i == array.length - 1 && array[i] > array[i - 1]) {
						picos[j++] = array[i];
				}
				else if (array[i] > array[i + 1] && array[i] > array[i -1]) {
					picos[j++] = array[i];
					}
		}	
		
		
		for (int i = 0; i < picos.length; i++) {
			System.out.print(picos[i] + " ");
		}
	}
}
