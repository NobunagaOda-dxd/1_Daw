package ExamenDeBolos;

import java.util.Random;
import java.util.Scanner;

public class JuegoDeBolos {

	public static void main(String[] args) {
		int bolos1[] = new int[10];
		int bolos[] = new int[10];
		float probabilidades[] = new float[10];
		
		inicializarArray(bolos,probabilidades,bolos1);
		mostrarBolos(bolos);
		lanzamientoDeBola(bolos , probabilidades);
		mostrarBolos(bolos);
	}

	
	public static void inicializarArray(int bolos[] , float probabilidades[] , int bolos1[]) {
		Random rand = new Random();
		for (int i = 0; i < bolos.length; i++) {
			bolos[i] = 1;
		}
		for (int i = 0; i < bolos1.length; i++) {
			bolos1[i] = 1;
		}
		for (int i = 0; i < probabilidades.length; i++) {
			probabilidades[i] = rand.nextFloat(30 , 50);
		}
	}
	
	/**
	 * 
	 * @param bolos
	 */
	
	public static int[] mostrarBolos(int bolos[]) {
		for (int i = 0; i < bolos.length; i++) {
			System.out.print(bolos[i] + " ");
			if (i == 3) {
				System.out.println();
			}
			if (i == 6) {
				System.out.println();
			}
			if (i == 8) {
				System.out.println();
			}
			if (i == 9) {
				System.out.println();
			}
		}
		return bolos;
		
	}
	
	/**
	 * 
	 * @param bolos
	 */
	
	public static void lanzamientoDeBola(int bolos[] , float probabilidades[]) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		int jugada;
		int puntos = 0;
		int finales = 0;
		int puntosbolos = 10;
		boolean haterminado = false;
		float tiro;
		/**
		 * 
		 */
		
		do {
			for (int i = 0; i < bolos.length; i++) {
				if (bolos[i] == 1 ) {
					haterminado = true;
					break;
				}else {
					haterminado = false;
				}
			}
			puntos = 0;
			System.out.println();
			System.out.print("Introduce un 1 para jugar un cero si no quieres jugar mas = " );
			jugada = sc.nextInt();
			for (int i = 0; i < bolos.length; i++) {
				tiro = 0;
				if (i == 0) {
					tiro = rand.nextFloat(1 , 50);
					if (probabilidades[i] >= tiro) {
						bolos[i] = 0; 
						puntos++;
					}
				}else{
					tiro = rand.nextFloat(1 , 50);
					if (probabilidades[i] >= tiro) {
						bolos[i] = 0; 
						puntos++;
					}
				}
			}
			/**
			 * 
			 */
			System.out.println();
			mostrarBolos(bolos);
			System.out.println();
			for (int i = 0; i < puntos; i++) {
					finales = finales + puntosbolos;
				}
			System.out.println(" Tus puntos actuales son = " +finales);
			System.out.println();
			puntosbolos = puntosbolos / 2;
			
			for (int i = 0; i < probabilidades.length; i++) {
				probabilidades[i] = -10;
				if (probabilidades[i] < 30) {
					probabilidades[i] = 30;
				}
			}
		} while (jugada != 0 && haterminado == true);
	}
	
}
