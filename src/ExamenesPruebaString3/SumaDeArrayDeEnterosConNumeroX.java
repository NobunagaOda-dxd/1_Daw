package ExamenesPruebaString3;

import java.util.Random;
import java.util.Scanner;

public class SumaDeArrayDeEnterosConNumeroX {
//	5. (2 puntos – Dificultad alta) Subarray de suma máxima de tamaño k
//
//	Dado un array de enteros y un número k, implementa un método que encuentre el subarray contiguo de tamaño k cuya suma sea máxima. Devuelve dicho subarray.
	
	public static void main(String[] args) {	
		Scanner sc = new Scanner(System.in);
		int numeros[] = new int [10];
		int num;
		
		System.out.print("Introduce el tamaño = ");
		num = sc.nextInt();
		
		InicializarArray(numeros);
		int maximo = EncontrarSumaMaxima(numeros , num);
		System.out.println("Tu suma maxima es = " + maximo);

	}
	
	public static void InicializarArray(int numeros[]) {
		Random rand = new Random();
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0,101);
		}
		
		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i] + " ");
		}
	}
	public static int EncontrarSumaMaxima(int numeros[] , int num) {
		int sumaActual = 0;
		int mayor = 0;
		
		for (int i = 0; i < numeros.length - num; i++) {
			sumaActual = numeros[i] + numeros[i + 1] + numeros[i + 2] + numeros[i +3] ;
			for (int j = 0; j < numeros.length; j++) {
				if (sumaActual > mayor) {
					mayor = sumaActual;				}
			}
			sumaActual = 0;
		}
		return mayor;
		
	}

}
