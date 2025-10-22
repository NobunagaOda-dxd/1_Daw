package examenespruebas;

import java.util.Random;
import java.util.Scanner;

public class Tercera_Prueba {
	
public static void main(String[] args) {
		
		
//		primerEjerciciosumadeNnumerosPrimos();
//		segundoEjerciciodeterminaSiUnNumeroEsPerfecto();
//		tercerEjercicioEncuentraelNterminodeFibonacci();
//		QuintoEjercicioCantidadDeDigitosNumeroAleatorio();
//		SextoEjercicioTirarundado();
//		SextoEjercicioTirarundado1();
	}

	
	public static void primerEjerciciosumadeNnumerosPrimos() {
////		a. (1.95 puntos) Eliminar Duplicados. Escribe un programa que elimine los elementos duplicados de un
//		array de números enteros. El array tendrá una longitud de 100 y debe tener valores comprendidos entre
//		0 y 100.
				
		
		
		
		
		
		
		
			
 }
			
		
	/**
	 * 
	 */

	public static void segundoEjerciciodeterminaSiUnNumeroEsPerfecto () {
////		b. (1.95 puntos) Encontrar la Segunda Mayor Nota. Debes crear un array de 10 posiciones con valores
//		al azar entre 0 y 10 (imitando notas de examen). Debes mostrar en consola el segundo mayor valor del
//		array.

		
		int numeros [] = new int [10];
		Random rand = new Random();
		int num = 0;
		int mayor = 0;
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0,10);
			System.out.print(+numeros[i] + " , ");
			mayor = numeros[i];
			num = numeros[i];
		}
		
		for (int i = 0; i < numeros.length; i++) {
			if (mayor < numeros[i]) {
				mayor = numeros[i];
				
			}else if ( mayor > num) {
				num = numeros[i];
			}
		}
		
		System.out.print("El segundo mayor es = "+num);
		
      }
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioEncuentraelNterminodeFibonacci() {

//////	c. (1.95 puntos) Suma de Dígitos. Pide al usuario un número entre 0 y 1.000.000.000. Debes calcular e
//		imprimir en consola la suma de todos los dígitos del número introducido por el usuario

		Scanner sc = new Scanner(System.in);
		int suma = 0;
		
		System.out.print("Introduce un numero entre 0 y 1.000.000.000 = " );
		int num = sc.nextInt();
		System.out.println();
		
		int i ;
		for (i = 0; num > 0; i++) {
			suma += num % 10;
			num = num / 10;
		}
		
		System.out.print("La suma de sus digitos son =  " + suma);
		
	}
	
	/**
	 * 
	 */
	

	public static void QuintoEjercicioCantidadDeDigitosNumeroAleatorio() {
		
//		d. (1.95 puntos) Números de Fibonacci Pares. Debes pedir al usuario un número. A continuación,
//		visualizarás en pantalla los números pares de la serie de Fibonacci, comenzando por el principio de la
//		serie. Debes mostrar tantos números como haya indicado el usuario al comienzo del programa.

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
			
			if (c % 2==0) {
				System.out.println("tu numero de fibonacci par es = "+c);
			}
		}	
	

	}

	
	/**
	 * 
	 */
	
	public static void SextoEjercicioTirarundado(){
		
////		e. (1.95 puntos) Números Primos Gemelos. Los números primos gemelos son números primos cuya
//		resta vale “2”. Pide al usuario un límite inferior y uno superior y muestra en consola los números primos
//		gemelos que encuentres en ese intervalo.
		
	
		Scanner sc = new Scanner(System.in);
		int min = 0;
		int max = 0;
		boolean esprimo = true;
		int divisor = 2;
		int primo = 0;
		
		System.out.print("Introduce el rango minimo = ");
		min = sc.nextInt();
		System.out.println();
		
		System.out.print("Introduce el rango maximo = ");
		max = sc.nextInt();
		System.out.println();
		
		for (int i = min; i <= max; i++) {
			esprimo = true;
			divisor = 2;
			
			if (i % divisor == 0) {
				esprimo = false;
				break;
			}
			divisor++;
			 
			
			
		}
		
		
		
			  
	}
	
	/**
	 * 
	 */
	public static void SextoEjercicioTirarundado1(){
		
//		f. (1.95 puntos) Suma de Factoriales. Escribe un programa que calcule la suma de los factoriales de los
//		números en un rango dado, pedido al usuario.
	
		Scanner sc = new Scanner(System.in);
		int min = 0;
		int max = 0;
		int suma = 0;
		
		System.out.print("Introduce el rango minimo = ");
		min = sc.nextInt();
		System.out.println();
		
		System.out.print("Introduce el rango maximo = ");
		max = sc.nextInt();
		System.out.println();
		
		for (int i = min; i <= max; i++) {
			for (int j = 1; j < min; j++) {
				suma += i*j;
			}
			
		}
		
		System.out.println("Tu suma de factoriales = " +suma);
		
		/**
		 * 
		 */
		  
    }
		
	
}