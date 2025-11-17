package capitulo05_bloque09_master_sobre_arrays;

import java.util.Scanner;

public class TableroDeAjedrezAlfil {
	
//	5.- OPCIONAL - Escribe un programa que, dada una posición en un tablero de ajedrez,
//	nos diga a qué casillas podría saltar un alfil que se encuentra en esa posición. 
//	Como se indica en la figura, el alfil se mueve siempre en diagonal. 
//	El tablero cuenta con 64 casillas. Las columnas se indican con las letras de la “a” a la “h” y las filas se indican del 1 al 8.
	
	 public static void main(String[] args) {
		 
	        Scanner sc = new Scanner(System.in);

	        int[][] tablero = new int[8][8];

	        System.out.print("Introduce la columna del alfil (1-8): ");
	        int columna = sc.nextInt();

	        System.out.print("Introduce la fila del alfil (1-8): ");
	        int fila = sc.nextInt();

	        int col = columna - 1;
	        int fil = fila - 1;

	        System.out.println("Movimientos posibles del alfil desde (" + columna + "," + fila + "):");

	        int[][] direcciones = {
	            {1, 1},    
	            {1, -1},
	            {-1, 1},   
	            {-1, -1}   
	        };

	        for (int[] dir : direcciones) {
	            int c = col;
	            int f = fil;

	            while (true) {
	                c += dir[0];
	                f += dir[1];

	                if (c < 0 || c > 7 || f < 0 || f > 7) {
	                    break;
	                }

	                System.out.println("(" + (c + 1) + "," + (f + 1) + ")");
	            }
	        }
	    }
	}
