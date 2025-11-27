package examenCompletoPrueba;

import java.util.Iterator;
import java.util.Random;

public class PuntoDeSilla {
	
//	(2 puntos - Dificultad Alta) Punto de Silla (Matrices/Algoritmia)
//	Se dice que una matriz tiene un "Punto de Silla" en una posición (i, j) si el valor en esa posición es el mínimo de su fila y, al mismo tiempo, el máximo de su columna.
//	Escribe un programa que genere una matriz de 5x5 con números aleatorios.
//	Implementa un método que recorra la matriz y busque si existe algún punto de silla.
//	Si existe, imprime las coordenadas y el valor. Si no existe, indica que no se ha encontrado.
//	Pista: Para cada número, deberás verificar si es el menor de su fila y luego comprobar si es el mayor de su columna.
	
	public static void main(String[] args) {
		Random rand = new Random();
		int m[][] = new int[5][5];
		
		inicializarMatriz(m, rand);
		mostrarMatriz(m);
		verificarPuntoDeSilla(m);
		
	}

	public static void inicializarMatriz(int m[][], Random rand) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = rand.nextInt(0 , 101);
			}
		}
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void mostrarMatriz(int m[][]) {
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
	 */
	
//	public static void verificarPuntoDeSilla(int m[][]) {
//		boolean espuntoDeSilla = false;
//		
//		for (int i = 0; i < m.length; i++) {
//			for (int j = 0; j < m.length; j++) {
//				int num = m[i][j];
//				boolean minfila = true;
//				boolean maxcol = true;
//				for (int k = 0; k < m.length; k++) {
//					if (m[i][k] < num) {
//						minfila = false;
//						break;
//					}
//				}	
//					if (minfila) {
//						for (int k = 0; k < m.length; k++) {
//							if (m[k][j] > num) {
//								maxcol = false;
//								break;
//							}
//						}
//					}
//				if (maxcol) {
//					System.out.print("Hemos encontrado tu punto de silla = "+ i +"," + j);
//					System.out.println();
//					espuntoDeSilla = true;
//				}
//			}
//		}
//		
//		if (!espuntoDeSilla) {
//	        System.out.println("No se ha encontrado ningún punto de silla.");
//	    }
//		
//	}
//
//}
	public static void verificarPuntoDeSilla(int m[][]) {
        boolean encontrado = false;

        // Recorremos cada celda (i, j)
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                int valor = m[i][j];
                boolean esMinimoFila = true;
                boolean esMaximoColumna = true;

                // 1. Comprobar si es el MÍNIMO de su fila i
                for (int k = 0; k < m.length; k++) {
                    if (m[i][k] < valor) {  // si hay alguien más pequeño en la fila
                        esMinimoFila = false;
                        break;
                    }
                }

                // 2. Si es mínimo de la fila, comprobar si es MÁXIMO de su columna j
                if (esMinimoFila) {
                    for (int k = 0; k < m.length; k++) {
                        if (m[k][j] > valor) {  // si hay alguien más grande en la columna
                            esMaximoColumna = false;
                            break;
                        }
                    }

                    // 3. Si cumple ambas → ¡es punto de silla!
                    if (esMaximoColumna) {
                        System.out.println("¡Punto de silla encontrado!");
                        System.out.println("Posición: (" + i + ", " + j + ")");
                        System.out.println("Valor: " + valor);
                        System.out.println();
                        encontrado = true;
                    }
                }
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún punto de silla.");
        }
    }
}
