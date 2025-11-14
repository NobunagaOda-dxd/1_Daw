package Capitulo05_bloque08_tresenraya;

import java.util.Random;
import java.util.Scanner;

public class Juego_3_En_Raya {
	
//	Debes desarrollar el juego 3 en raya en el que los dos jugadores sean humanos, a través de las siguientes:
//
//		Orientaciones Generales:
//		1.- Diseño del Tablero: Debes decidir si quieres representar el tablero como una matriz 3x3. Lo habitual es que inicialices la matriz con valores 0 (cero) en todos sus valores. El valor 0 (cero) representa que la casilla queda libre. Como vas a tener dos jugadores puedes seguir las siguientes instrucciones: el valor 1 en cualquier lugar de la matriz significa que la casilla está ocupada por el jugador 1. De forma análoga puedes hacerlo con el jugador 2.
//		2.- Turnos de Jugadores: Sería buena idea que tuvieras una variables llamada "turno". Esta variable debería cambiar de valor desde el "1" hasta el "2" y vuelta a empezar. De esta manera puedes mostrar mensajes en pantalla del tipo "Es el turno del jugador X" o también puedes hacer que en cualquier casilla de la matriz introduzcas el valor del turno, representando a los jugadores 1 ó 2.
//		3.- Establecer cómo alternar entre los turnos de los jugadores (jugador 1 y jugador 2). Puedes hacer un método para este asunto o simplemente puedes tener una variable entera, que comienza en 1 y queda cada vez que su aumenta el turno se le agrega una unidad y, al resultado, se le calcula el módulo de la división entre 2, además de sumar uno. En resumen:    turno = ((turno + 1) % 2) + 1    - Este código consigue alternar el turno entre los valores 1 y 2.
//		4.- Validación de Movimientos: Debes asegurarte de validar si un movimiento es válido (por ejemplo, si una casilla ya está ocupada).
//		5.- Verificación del Ganador: Implementa la lógica (programación) para verificar si hay un ganador después de cada movimiento.
//		6.- Bucle general: Todo el juego debería ser un bucle de tipo "do while" que repita las mismas acciones 2 al 5.
//		Finalización del Juego: Decidan cómo terminar el juego cuando haya un ganador o si el tablero está lleno (empate).
//		A modo orientativo, te facilito los siguientes nombres de métodos. Recuerda que son sólo orientativas y depende de tu forma de enfocar este ejercicio.
//		void inicializarTablero(int tablero[][])
//		void imprimirTablero(int tablero[][]  )
//		void realizarMovimiento(int tablero[][], int fila, int columna, int jugador)    // En lugar de "jugador" puedes usar el "turno"
//		boolean esMovimientoValido(int tablero[][], int fila, int columna)
//		boolean haGanadoJugador(int tablero[][], int jugador)
//		boolean hayEmpate(int tablero[][])
//		int cambiarTurno(int turno)
//		main(String[] args)
	
	public static void main(String[] args) {

		int tablero[][] = new int[3][3];
		int turno = 1;
		
		inicializarTablero(tablero);
		imprimirTablero(tablero);
		validarTurno(turno);
		turnoDeJugadores(turno , tablero);
		
		
		
		
	}
	
	public static void inicializarTablero(int tablero[][]) {
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				tablero[i][j] = 0;
			}
		}
		
		
	}
	
	/**
	 * 
	 * @param m
	 */
	
	public static void imprimirTablero(int tablero[][]) {
	    System.out.println("===== TABLERO DE 3 EN RAYA =====");
	    System.out.println();

	    for (int i = 0; i < tablero.length; i++) {
	        if (i > 0) {
	            System.out.println("---+---+---");
	        }

	        for (int j = 0; j < tablero[i].length; j++) {
	            if (j > 0) System.out.print(" | ");

	            System.out.print(" " + tablero[i][j] + " ");
	        }
	        System.out.println();
	    }

	    System.out.println();
	    System.out.println("===============================");
	}

	
	public static int validarTurno(int turno) {
		turno++;
		if (turno == 3) {
			turno = 1;
		}
		
		return turno;
	}
	
	public static void turnoDeJugadores(int turno, int tablero[][]) {
		Scanner sc = new Scanner(System.in);
		int x = 0;
		int y = 0;
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				if (turno == 1) {
					System.out.print("turno del jugador "+ turno);
					System.out.println();
					System.out.print("Introduce cordenadas en el eje x = ");
					j = sc.nextInt();
					System.out.print("Introduce cordenadas en el eje y = ");
					i = sc.nextInt();
				}
				
				
				
			}
		}
		
		
		
		
	}


	
}
