package examenespruebas;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class cuarta_prueba {

	public static void main(String[] args) {

		
//		primerEjerciciosumamediaMayorMenor();
//		segundoEjercicioLimiteUsuario();
//		tercerEjercicioMostrarALaInversa();
		cuartoEjercicioBuscarNumero();
//		QuintoEjercicioSumaPareImpar();
//		SextoEjercicioIndiceseapar();

	}

	
	public static void primerEjerciciosumamediaMayorMenor() {
////		1º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100.
/// Debes mostrar el array en pantalla y obtener la suma, la media, el menor y el mayor de todos los números que aparecen en el array.

		int numeros[] = new int [10];
		Random rand = new Random();
		int contadorpar = 0;
		int contadorimpar = 0;
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0 ,50);
		}
		
		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i]+" , ");
			if (numeros[i] % 2 == 0) {
				contadorpar = contadorpar +1 ; 
			}else if (numeros[i] % 2 != 0) {
				contadorimpar = contadorimpar +1;
			}
			
		}
		
		System.out.print("Contador de numeros pares = " +contadorpar);
		System.out.println();
		System.out.print("Contador de numeros Impares = " +contadorimpar);
		
	}
	
	/**
	 * 
	 */

	public static void segundoEjercicioLimiteUsuario () {
//			2º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre un límite inferior y uno superior que debe especificar el usuario. Debes mostrar 
//		el array en pantalla para comprobar el funcionamiento

		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.print("Introduce el numero que quieres multiplicar = ");
		num = sc.nextInt();
		
		for (int i = 1; i <= 10; i++) {
		System.out.println( num + "x" + i + "=" + (num*i));	
		}
	}
	/**
	 * 
	 */
	
	public static void tercerEjercicioMostrarALaInversa() {
		
//  3º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. Después de su inicialización debéis imprimir el array en orden inverso.
		
		Scanner sc = new Scanner(System.in);
		int num;		
		int suma = 0;
		System.out.print("Introduce un numero de 0 y 1.000.000 = ");
		num = sc.nextInt();
		
		for (int i = 0; num > 0; i++) {
			suma += num % 10;
			num = num / 10;
			
		}
		System.out.println("La suma de tus digitos " + suma);
		
	}
	
	/**
	 * 
	 */
	
	public static void cuartoEjercicioBuscarNumero() {
		
//4º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. A continuación pedirás al usuario un valor y buscarás dicho valor en el array.
//		Si lo encuentras, debes indicar al usuario la posición del array en que se encuentra. 
//		En caso de que no encuentres el valor buscado, debes indicárselo también al usuario.

	
		int numeros[] = new int [20];
		Random rand = new Random();
		boolean esprimo = true;
		int contador = 0;
		int divisor = 2;
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0 , 101);
		}
		
		
		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i]+" , ");
		}
		
		for (int i = 0; i < numeros.length; i++) {
			esprimo = true;
			 divisor = 2;
			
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
		
		System.out.println("Hay " + contador + " en tu array");
		
	}
	
	/**
	 * 
	 */

	public static void QuintoEjercicioSumaPareImpar() {
		
//	5º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. Debes obtener la suma de los números pares y los impares en variables separadas.


		int par = 0,impar = 0;
		int numeros[] = new int [150];
		Random rand = new Random();
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0,101);
			System.out.print(numeros[i] + " , ");
			
			if (numeros[i] % 2 == 0) {
				par += numeros[i];
			}
			
			else {
				 impar += numeros[i];
			} 
			
		}
		
		System.out.println();
		System.out.print("Tu suma de numeros pares son = " +par);
		System.out.println();
		System.out.print("Tu suma de numeros impares son = "+ impar);
		
		  
	}
	
	/**
	 * 
	 */
	
	public static void SextoEjercicioIndiceseapar() {
		
//		6º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. Debes mostrar al usuario la suma de los elementos cuyo índice sea par.

		
			int numeros [] = new int [150];
			Random rand = new Random();
			int par = 0;
			
			for (int i = 0; i < numeros.length; i++) {
				numeros[i] = rand.nextInt(0,101);
				
				
				if (i % 2 == 0) {
					par += numeros[i];
					
				}
				
			}
			
			System.out.println("Las sumas con indice par son =  " + par);
				  
		}
	
	
	
	
}