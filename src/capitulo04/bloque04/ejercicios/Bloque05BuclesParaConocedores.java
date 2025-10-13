package capitulo04.bloque04.ejercicios;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;


public class Bloque05BuclesParaConocedores {

public static void main(String[] args) {
		
		
//		primerEjerciciosumadenumeroentero();
//		segundoEjercicioSecuenciaFibonacci();
//		tercerEjercicioNumerosPerfectos();
//		cuartoEjercicioJuegoMayorMenor();
		QuintoEjercicioTriangulodePascal();

	}

	
	public static void primerEjerciciosumadenumeroentero() {
////		1.- Desarrolla un programa que sume los dígitos de un número entero.
		
				Scanner sc = new Scanner(System.in);
		
				int numero;
				int suma = 0;
		
				
				System.out.print("Introduce un numero = ");
				numero = sc.nextInt();
	
				while(numero > 0) {
					suma +=  numero % 10;
					numero = numero/10;
				}
		
		System.out.print("La suma de sus digitos es = "+suma);
				
	}
	
	/**
	 * 
	 */

	public static void segundoEjercicioSecuenciaFibonacci () {
//			2.- Escribe un programa que imprima los primeros n términos de la secuencia de Fibonacci.

	
			int a = 0;
			int b = 1;
			int c = 1;
		
			
			
			
			for (int i = 0; i < 10; i++) {
				System.out.print(" "+ a +" " +b +" "+c + "\n");
				a = b;
				b = c;
				c = a + b;
				
				
			}	
		
		
		}
    
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioNumerosPerfectos() {
		
//			3.- Desarrolla un programa que encuentre y muestre los números perfectos en un rango dado. Descubre los números perfectos aquí: https://es.wikipedia.org/wiki/N%C3%BAmero_perfecto

			Scanner sc = new Scanner(System.in);
			
			int	min,max;

			System.out.print("introduce tu rango minimo = ");
			min = sc.nextInt();
			
	
			System.out.print("Introduce tu rango maximo = ");
			max = sc.nextInt();
	
			
	        for (int num = min; num <= max; num++) {
				int suma = 0;	
	            for (int i = 1; i < num; i++) {
	                if (num % i == 0) {
	                    suma = suma + i;
	                }
	            }
	            
	            if (suma == num) {
	                System.out.println("Número perfecto: " + num);
	            }
	        }

			
			
			
			
			
			
			

		    }
		
	
	/**
	 * 
	 */
	
	public static void cuartoEjercicioJuegoMayorMenor() {
		
//	4.- Haz un juego donde el programa elige un número aleatorio y el usuario debe adivinarlo con pistas de "mayor" o "menor".

		Scanner sc = new Scanner(System.in);
		int num2 = 0;
		
		Random rand = new Random();
		
		int num = rand.nextInt(1,101);
		
		
		
		while (num != num2) {
			System.out.print("Introduce el numero que crees que es = ");
			num2 = sc.nextInt();
			
			if (num2 < num) {
				System.out.println("El numero es mayor");
			}else {
				if (num2 > num) {
					System.out.println("El numero es menor");
				}
			}
			
		}
		if (num2 == num) {
			System.out.print("Has acertado = "+num2);
		}
	
		  
	}
	
	/**
	 * 
	 */

	public static void QuintoEjercicioTriangulodePascal() {
		
//	5.- Escribe un programa que imprima las primeras n filas del triángulo de Pascal. Descubre el triángulo de Pascal aquí: https://es.wikipedia.org/wiki/Tri%C3%A1ngulo_de_Pascal


		  Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Introduce el número de filas del triángulo de Pascal: ");
	        int n = sc.nextInt();
	        
	        
	        for (int i = 0; i < n; i++) {
	            int num = 1; 
	            for (int j = 0; j <= i; j++) {
	                System.out.print(num + " ");
	                num = num * (i - j) / (j + 1);
	            }
	            System.out.println();
	        }
		
		
		
		  
	}
}
