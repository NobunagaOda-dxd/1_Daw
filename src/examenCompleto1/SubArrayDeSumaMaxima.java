package examenCompleto1;

public class SubArrayDeSumaMaxima {
	
//	(2 puntos - Dificultad Alta) Subarray de suma máxima (Algoritmia/Arrays)
//	Ejercicio recuperado del examen del 18/11/2023.
//	Dado un array de números enteros (que puede contener negativos) como el siguiente: {-2, 1, -3, 4, -1, 2, 1, -5, 4}.
//	Implementa un método que encuentre el subarray de dimensión 4 (4 elementos seguidos) cuya suma sea la mayor de todos los posibles grupos de 4 elementos consecutivos.
//	Debes devolver o mostrar los elementos de dicho subarray y el valor de la suma.
//	Recuerda que los elementos deben ser contiguos (estar uno al lado del otro).
	
	public static void main(String[] args) {

		int array[] = new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int mayor;
		
		mostrarArray(array);
		mayor = buscarMayorDimensionDeElementos(array);
		
		System.out.print("Tu consecutivo mayor es = " + mayor);
		
	}

	public static void mostrarArray(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	public static int buscarMayorDimensionDeElementos(int array[]) {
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
