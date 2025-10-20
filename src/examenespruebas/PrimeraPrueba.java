package examenespruebas;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class PrimeraPrueba {

public static void main(String[] args) {
		
		
//		primerEjerciciosumadeNnumerosPrimos();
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
		int num ;
		boolean esprimo = true;
		
		
		System.out.println("Introduce el limite maximo");
		num = sc.nextInt();
		
		for (int i = 1; i <= num; i++) {
			esprimo = true;
			
			if (num % i == 0) {
				esprimo = false;
				break;
			}
			num++;
		}
				
			
		}
			
		
	/**
	 * 
	 */

	public static void segundoEjerciciodeterminaSiUnNumeroEsPerfecto () {
////		b. (1.95 puntos) Determinar si un número es perfecto. Un número es perfecto cuando es igual a la suma
//		de sus divisores. Debes pedir un número al usuario e indicar, en consola, si el número del usuario es
//		perfecto o no lo es.
		
		
		Scanner sc = new Scanner(System.in);
		int	num;
		int suma = 0;
		
		System.out.print("introduce el numero que quieres conocer que es perfecto = ");
		num = sc.nextInt();
		
				
            for (int i = 1; i < num; i++) {
                if (num % i == 0) {
                    suma = suma + i;
                }
            }
            
            if (suma == num) {
                System.out.println("Tu número es perfecto: " + num);
            }
            else {
				System.out.println("Tu numero no es perfecto");
			}
            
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
		

		int numeros[] = new int [100];
		Random rand = new Random();
		boolean esprimo = true;
		int contador = 0;
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0 , 100);
		}
		
		
		for (int i = 0; i < numeros.length; i++) {
			esprimo = true;
			int divisor = 2;
			
			if (numeros[i] % divisor == 0) {
				esprimo = false;
				break;
			}
			divisor++;
			
			if (esprimo) {
				System.out.println("Numeros primos = " + numeros[i]);
				contador++;
			}    
			
		}
		
		System.out.println("Hay " + contador + " Numeros primos en el array");
	}
	
	/**
	 * 
	 */

	public static void QuintoEjercicioCantidadDeDigitosNumeroAleatorio() {
		
////	e. (1.95 puntos) Encuentra la cantidad dígitos que posee un número aleatorio. Crea un número al azar
//		entre 0 y 10.000. Debes mostrar en consola el número generado al azar y, a continuación, la cantidad de
//		dígitos que posee. Por ejemplo, el número “9” tiene “1” dígito, el número “24” tiene “2” dígitos y el número
//		“9876” tiene “4” dígitos.


		Random rand = new Random();  
		int contador = 0;
		int num = rand.nextInt(0 ,10000);
		int suma = 0;
		
		System.out.print("Tu numero es = " +num);
		System.out.println();
		
		int i ;
		for (i = 0; num > 0; i++) {
			suma += num % 10;
			num = num / 10;
		}
		
		System.out.print("Y tiene estos digitos " + i);
		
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
		int dado [] = new int [10];	  
		int opcion ;
		int contador1 = 0;
		int contador2 = 0;
		int contador3 = 0;
		int contador4 = 0;
		int contador5 = 0;
		int contador6 = 0;
		Random rand = new Random();
			
	
		for (int i = 0; i < dado.length; i++) {
			dado[i] = rand.nextInt(1,6);
			
		}
		
		
		
		for (int i = 0; i < dado.length; i++) {
			if (dado[i] == 1) {
				contador1 = contador1 +1;
			}
			
			if (dado[i] == 2) {
				contador2 = contador2 +1;
			}
			
			if (dado[i] == 3) {
				contador3 = contador3 +1;
			}
			
			if (dado[i] == 4) {
				contador4 = contador4 +1;
			}
			
			if (dado[i] == 5) {
				contador5 = contador5 +1;
			}
			
			if (dado[i] == 6) {
				contador6 = contador6 +1;
			}
		}
		
		
		
		System.out.println("Menú\n"
				+ "1.- Numeros de 1\n"
				+ "2.- Numeros de 2\n"
				+ "3.- Numeros de 3\n"
				+ "4.- Numeros de 5\n"
				+ "5.- Numeros de 6\n");
		
		
		System.out.print("Selecciona opcion = " );
		opcion = sc.nextInt();			
				
		
			
		switch (opcion) {
		case 1:
			System.out.print("Cuantas veces que se ha repetido el 1 es = "+contador1);
			break;
		case 2:
			System.out.print("Cuantas veces que se ha repetido el 2 es = "+contador2);
			break;
		case 3:
			System.out.print("Cuantas veces que se ha repetido el 3 es = "+contador3);
			break;
		case 4:
			System.out.print("Cuantas veces que se ha repetido el 4 es = "+contador4);
			break;
		case 5:
			System.out.print("Cuantas veces que se ha repetido el 5 es = "+contador5);
			break;
		case 6:
			System.out.print("Cuantas veces que se ha repetido el 6 es = "+contador6);
			break;
		default:
			System.out.println("Esa opción no esta recogida en el menu");
			return;
		}
		
		
			  
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
