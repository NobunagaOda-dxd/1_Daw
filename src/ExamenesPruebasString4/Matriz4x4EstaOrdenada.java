package ExamenesPruebasString4;

public class Matriz4x4EstaOrdenada {
	
//	(2,5 puntos) Crea una clase con un método “main” que cree una matriz cuadrada de 4x4 con los
//	siguientes datos [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]]. Debes crear y usar un
//	método que reciba como argumento de entrada una matriz cuadrada y devuelva true si todos los
//	elementos están ordenados en un orden de lectura de izquierda a derecha y de arriba hacia abajo.
//	Si los elementos no están ordenados se debe devolver un valor false. Prueba el método con la
//	matriz que has creado.
	
	public static void main(String[] args) {
		
		int m[][] = new int [][] {{1, 2, 3, 4}
								, {5, 6, 7, 8}
								, {9, 10, 11, 12}
								, {13, 14, 15, 16}};		
								
		MostrarMatriz(m);						
		boolean esmatrizordenada = ComprobrarSiMatrizEstaOrdenada(m);						
								
		if (esmatrizordenada) {
			System.out.println("Si es matriz ordenada");
		}else if (!esmatrizordenada) {
			System.out.print("No es matriz ordenada");
		}
		
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void  MostrarMatriz(int m[][]) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	/**
	 * 
	 * @param m
	 * @return
	 */
	
	public static boolean ComprobrarSiMatrizEstaOrdenada(int m[][]) {
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				for (int i2 = i ; i2 < m[i].length; i2++) {
					for (int j2 = j + 1; j2 < m[i].length; j2++) {
						if ( m[i][j] > m[i2][j2]) {
							return false;
						}
					}	
				}
			}
		}
		return true;
		
	}

}
