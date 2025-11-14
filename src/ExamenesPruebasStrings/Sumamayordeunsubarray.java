package ExamenesPruebasStrings;

public class Sumamayordeunsubarray {
	
//	5. (2 puntos – Dificultad alta) subArrayDeSumaMaxima. Dado un array de números enteros como el
//	siguiente {-2, 1, -3, 4, -1, 2, 1, -5, 4}, implementa un método que encuentre el subarray de dimensión
//	4 cuya suma sea la mayor de todos los subarrays de dimensión 4. Debes pensar que en un subarray
//	todos los elementos que lo componen deben ser contiguos.
	
	public static void main(String[] args) {

		int array[] = new int [] {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		
		mostrarArray(array);
		ordenacion(array);
		
		int total = ordenacion(array);
		System.out.println(total);
	}
	
	
	public static void mostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	
	
	public static int ordenacion(int array[]) {
		int mayorsubcadena = 0;
		int subcadena = 0;
		for (int i = 0; i < array.length - 3; i++) {
			subcadena = array[i] + array[i + 1] + array[i + 2]+ array[i + 3];
			for (int j = 0; j < array.length; j++) {
					if (subcadena > mayorsubcadena) {
						mayorsubcadena = subcadena;
					}
				
				}
				
			}
		return mayorsubcadena;
	}
	

}
