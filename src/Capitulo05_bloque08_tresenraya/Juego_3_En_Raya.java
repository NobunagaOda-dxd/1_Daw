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
	        Scanner sc = new Scanner(System.in);

	        int tablero[][] = new int[3][3];
	        int turno = 1;
	        boolean fin = false;

	        inicializarTablero(tablero);

	        while (!fin) {

	            imprimirTablero(tablero);
	            System.out.println("Turno del jugador " + turno);

	            int fila = 0;
	            int columna = 0;
	            boolean valido = false;

	            while (!valido) {
	                System.out.print("Introduce fila (1-3): ");
	                fila = sc.nextInt();
	                System.out.print("Introduce columna (1-3): ");
	                columna = sc.nextInt();

	                if (esMovimientoValido(tablero, fila, columna)) {
	                    valido = true;
	                } else {
	                    System.out.println("Movimiento inválido. La casilla está ocupada o fuera de rango.");
	                }
	            }

	            realizarMovimiento(tablero, fila, columna, turno);

	            if (haGanadoJugador(tablero, turno)) {
	                imprimirTablero(tablero);
	                System.out.println("¡Ha ganado el jugador " + turno + "!");
	                fin = true;
	            }
	            else if (hayEmpate(tablero)) {
	                imprimirTablero(tablero);
	                System.out.println("Empate. No quedan casillas libres.");
	                fin = true;
	            }
	            else {
	                turno = cambiarTurno(turno);
	            }
	        }

	    }


	    public static void inicializarTablero(int tablero[][]) {
	        for (int i = 0; i < tablero.length; i++) {
	            for (int j = 0; j < tablero[i].length; j++) {
	                tablero[i][j] = 0; 
	            }
	        }
	    }

	    public static void imprimirTablero(int tablero[][]) {
	        System.out.println();
	        System.out.println("    1   2   3");
	        for (int i = 0; i < 3; i++) {
	            System.out.print((i + 1) + " ");
	            for (int j = 0; j < 3; j++) {

	                int valor = tablero[i][j];
	                System.out.print(" " + valor + " ");

	                if (j < 2) System.out.print("|");
	            }
	            System.out.println();
	            if (i < 2) System.out.println("   ---+---+---");
	        }
	        System.out.println();
	    }

	    public static boolean esMovimientoValido(int tablero[][], int fila, int columna) {
	        if (fila < 1 || fila > 3 || columna < 1 || columna > 3) return false;
	        return tablero[fila - 1][columna - 1] == 0;
	    }

	    public static void realizarMovimiento(int tablero[][], int fila, int columna, int jugador) {
	        tablero[fila - 1][columna - 1] = jugador;
	    }

	    public static boolean haGanadoJugador(int tablero[][], int jugador) {

	        for (int i = 0; i < 3; i++) {
	            if (tablero[i][0] == jugador && tablero[i][1] == jugador && tablero[i][2] == jugador)
	                return true;
	        }

	        for (int j = 0; j < 3; j++) {
	            if (tablero[0][j] == jugador && tablero[1][j] == jugador && tablero[2][j] == jugador)
	                return true;
	        }

	        if (tablero[0][0] == jugador && tablero[1][1] == jugador && tablero[2][2] == jugador)
	            return true;

	        if (tablero[0][2] == jugador && tablero[1][1] == jugador && tablero[2][0] == jugador)
	            return true;

	        return false;
	    }

	    public static boolean hayEmpate(int tablero[][]) {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                if (tablero[i][j] == 0) return false;
	            }
	        }
	        return true;
	    }

	    public static int cambiarTurno(int turno) {
	        return (turno % 2) + 1;  
	    }
	}
