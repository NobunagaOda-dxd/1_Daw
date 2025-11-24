package ExamenesPruebaString6;

import java.util.Scanner;

public class FactorialMasCercano {
	
//	c. (1.95 puntos) Factorial más Cercano (dificultad baja). Escribe un programa que reciba un número entero
//	positivo ‘n’ y devuelva el factorial más cercano a ‘n’. El programa debe calcular factoriales de manera
//	secuencial hasta encontrar el valor más próximo sin exceder el número dado. Por ejemplo, para n=100,
//	el factorial más cercano es 5! = 120.
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int num = 0;
		
		System.out.print("Introduce el numero que quieres conocer el factorial mas cercano = ");
		num = sc.nextInt();
		
		int i = 1;/**
		 * el que esta dividiendo
		 */
		int factorial = 1;
		int ultimo = 1;
		
		while (factorial <= num) {
			ultimo = factorial;
			i++;
			factorial *= i;
		}
		
		System.out.println("El factorial mas cercano sin exceder el " + num + " es el " + ultimo + "  = " + (i-1) + "!");
		
	}

}
