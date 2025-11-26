package examenCompleto1;

public class OrdenarAlfabeticamenteString {
	
//	(2 puntos - Dificultad Media) Ordenar alfabéticamente un array (Ordenación)
//	Ejercicio recuperado del examen del 18/11/2023.
//	Dado un array de cadenas de caracteres en minúsculas, como por ejemplo: String[] miArray = {"pera", "manzana", "uva", "naranja", "kiwi"};
//	Implementa un método de ordenación (Burbuja, Selección o Inserción) que lo ordene alfabéticamente.
//	El método debe devolver el array ordenado: {"kiwi", "manzana", "naranja", "pera", "uva"}.
//	Pista: Recuerda usar compareTo() para comparar Strings.
	
	public static void main(String[] args) {
		String[] array = new String[] {"pera", "manzana", "uva", "naranja", "kiwi"};
		
		mostrarArray(array);
		ordenar(array);
		mostrarArray(array);
	}
	
	public static void mostrarArray(String array[]){
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	public static void ordenar(String array[]){
		String aux = "";
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i].compareTo(array[j]) > 0) {
					aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
	}
}
