package examenespruebas;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class PrimeraPrueba {

public static void main(String[] args) {
		
		
		primerEjerciciosumadeNnumerosPrimos();
//		segundoEjerciciodeterminaSiUnNumeroEsPerfecto();
//		tercerEjercicioEncuentraelNterminodeFibonacci();
//		cuartoEjercicioEncuentraLaCantidadDeNumerosPrimosDeUnArray();
//		QuintoEjercicioCantidadDeDigitosNumeroAleatorio();
//		SextoEjercicioTirarundado();

	}

	
	public static void primerEjerciciosumadeNnumerosPrimos() {
//////		a. (1.95 puntos) Suma los N primeros números primos, desde el 1. Comienza pidiendo un número al
//usuario. Una vez que tengas el número del usuario debes encontrar, desde el “1”, tantos números primos
//como haya indicado el usuario. Por ejemplo, si el usuario indica “5”, debes mostrar en la consola los
//valores “1 2 3 5 7”, siendo estos los cinco primeros números primos.
		
				Scanner sc = new Scanner(System.in);
				int cantidad_primos = 0;
				boolean esPrimo = true;
				int posicion;
				int numero = 1;
				
				
				System.out.print("Introduce cuantos numeros primos quieres mostrar = ");
				posicion = sc.nextInt();
		
		
				while(cantidad_primos < posicion) {
					
					numero++;
					
					for(int i = 2; i < numero; i++) {
						if (numero % i == 0) {
		                    esPrimo = false;
		                    break; 
		                }
					}
					
				}
			
	
				if (esPrimo) {
					cantidad_primos++;
	                numero++;
	            }
			
			
			
			
		}
			
		
	/**
	 * 
	 */

	public static void segundoEjerciciodeterminaSiUnNumeroEsPerfecto () {
////		b. (1.95 puntos) Determinar si un número es perfecto. Un número es perfecto cuando es igual a la suma
//		de sus divisores. Debes pedir un número al usuario e indicar, en consola, si el número del usuario es
//		perfecto o no lo es.

	}
    
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioEncuentraelNterminodeFibonacci() {

////			(1.95 puntos) Encuentra el n-esimo término de la relación de Fibonacci. La serie de Fibonacci se
//		caracteriza por empezar en ‘1’, para continuar con términos que son siempre iguales a la suma de los
//		dos términos anteriores. La serie comienza así: “1 1 2 3 5 8 13 21 ...”. Debes pedir un número al usuario
//		y debes mostrar el término de Fibonacci que corresponda con el orden del número dado por el usuario.
//		Por ejemplo, si el usuario indica el término “8” debes mostrar en consola el valor “21”, ya que es el octavo
//		valor de la serie de Fibonacci.
		
			Scanner sc = new Scanner(System.in);
			
			int num;
			int a = 0;
			int b = 1;
			int c = 0;
		
			System.out.print("Introduce el numero de fibonacci que quieres que te muestre = ");
			num = sc.nextInt();
			
			for (int i = 1; i <= num; i++) {
				
				a = b;
				b = c;
				c = a + b;
			}	
		
			System.out.print("tu numero de fibonacci es = "+c);

		}
	
	/**
	 * 
	 */
	
	public static void cuartoEjercicioEncuentraLaCantidadDeNumerosPrimosDeUnArray() {
		
//		d. (1.95 puntos) Encuentra la cantidad de números primos de un array de valores generados al azar.
//		Debes generar un array de 100 elementos, con valores al azar entre 0 y 100. A continuación, debes
//		indicar en pantalla cuántos números primos existen en los valores del array. También debes mostrar
//		dichos números primos. Si un número primo, por ejemplo el “13” se encuentra dos veces en el array,
//		debes mostrarlo dos veces y contarlo dos veces.
		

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

	public static void QuintoEjercicioCantidadDeDigitosNumeroAleatorio() {
		
////	e. (1.95 puntos) Encuentra la cantidad dígitos que posee un número aleatorio. Crea un número al azar
//		entre 0 y 10.000. Debes mostrar en consola el número generado al azar y, a continuación, la cantidad de
//		dígitos que posee. Por ejemplo, el número “9” tiene “1” dígito, el número “24” tiene “2” dígitos y el número
//		“9876” tiene “4” dígitos.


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
	
	/**
	 * 
	 */
	
	public static void SextoEjercicioTirarundado(){
		
////		(1.95 puntos) Tiradas de un dado. Implementa un programa que simule 10 tiradas de un dado, almacene
//		los valores obtenidos en un array de 10 posiciones y cuente cuántas veces se obtuvo un número específico
//		pedido al usuario. Si el usuario indica un número menor que “1” o mayor que “6” debes volver a pedirle al
//		usuario que introduzca un valor válido.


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
