package examenesPruebaString7;

public class TableroDeLasDamas {
	
//	b. (2.5 puntos) Crea una clase con un método “main” que pinte un tablero de ajedrez, debes poner
//	un 0 en las casillas libres y un valor 1 en las casillas donde se encuentra una ficha de las damas
//	en la posición inicial del juego. Utiliza una matriz. El ejercicio debe resolver únicamente a base
//	de bucles, no puedes especificar los valores de manera directa sobre la matriz. Debes mostrar
//	en la consola la matriz a través de la llamada a un método, NO PUEDES HACERLO
//	directamente en el método main().
	
	public static void main(String[] args) {

        int[][] tablero = new int[8][8];
        
        llenarTablero(tablero);
        imprimirtablero(tablero);
		
	}

    public static void llenarTablero(int[][] tablero) {
    	for (int fila = 0; fila < tablero.length; fila++) {
            for (int col = 0; col < tablero[fila].length; col++) {
                
                // Solo ponemos fichas en casillas negras: (fila + col) impar
                if ((fila + col) % 2 == 1) {
                    
                    // Filas 0,1,2 → piezas negras (jugador de arriba)
                    if (fila <= 2) {
                        tablero[fila][col] = 1;
                    }
                    // Filas 5,6,7 → piezas blancas (jugador de abajo)
                    else if (fila >= 5) {
                        tablero[fila][col] = 1;
                    }
                    // Filas 3 y 4 → siempre vacío en el centro
                    else {
                        tablero[fila][col] = 0;
                    }
                } 
                // Casillas blancas: siempre 0
                else {
                    tablero[fila][col] = 0;
                }
            }
        }
    }
    
    /**
     * 
     * @param tablero
     */
    
    public static void imprimirtablero(int[][] tablero) {
    	for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				System.out.print(tablero[i][j] + " ");
			}
			System.out.println();
		}
    }

	
}
