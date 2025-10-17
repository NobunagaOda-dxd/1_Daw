package capitulo05.arrays;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class EjerciciosPrimerosArrays {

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

		int [] numeros = new int [150];
		int suma = 0;
		int mayor;
		int menor;
		
		for (int i = 0; i < numeros.length; i++) {
		       numeros[i] = (int) (Math.random()* 100 + 1);
		}
		
		mayor = numeros[1];			
		menor = numeros[1];
		
		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i]+ ",");
			suma += i;
			
			if (mayor < numeros [i]) {
				mayor = i;
			} 
			if (menor > numeros [i]) {
				menor = numeros [i];
			}
		}
		
		
		System.out.println();
		System.out.println("La suma de todos es = " + suma);
		System.out.println("La media es = "+ (suma/150));
		System.out.println("El mayor es = " + mayor);
		System.out.println("El menor es = " + menor);
	}
	
	/**
	 * 
	 */

	public static void segundoEjercicioLimiteUsuario () {
//			2º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre un límite inferior y uno superior que debe especificar el usuario. Debes mostrar 
//		el array en pantalla para comprobar el funcionamiento

		Scanner sc = new Scanner(System.in);
		int numeros[] = new int[150];
		Random rand = new Random();
		
		System.out.print("Introduce el limite minimo = " );
		int min = sc.nextInt();
		
		System.out.print("Introduce limite maximo = " );
		int max = sc.nextInt();
		
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(min,max);
			System.out.print( numeros[i] +  ", ");
		}
		
		
	}
    
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioMostrarALaInversa() {
		
//  3º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. Después de su inicialización debéis imprimir el array en orden inverso.
		

		
		int numeros[] = new int [150];
		Random rand = new Random();
		
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0 , 101);
			System.out.print(numeros[i] + " , ");

			
		}
		
		System.out.println();	
			for (int i = 149; i >= 0; i--) {
				System.out.print(numeros[i] + " , ");	
			}

	}
	
	/**
	 * 
	 */
	
	public static void cuartoEjercicioBuscarNumero() {
		
//4º.- Realiza un ejercicio que inicialice un array de 150 elementos enteros al azar entre 0 y 100. A continuación pedirás al usuario un valor y buscarás dicho valor en el array.
//		Si lo encuentras, debes indicar al usuario la posición del array en que se encuentra. 
//		En caso de que no encuentres el valor buscado, debes indicárselo también al usuario.

	
		Scanner sc = new Scanner(System.in); 	
		int numeros [] = new int [150];
		Random rand = new Random();
		
		for ( int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0,101);
		}
		
		System.out.print("Introduce el numero que quieres buscar entre 0 y 100 = ");
		int num = sc.nextInt();
		boolean seencuentra = false; 
		
		for (int i = 0; i < numeros.length; i++) {
			if (num == numeros[i]) {
				System.out.println("Tu numero es = " + num + " En esta posicion = " + i);
				seencuentra = true;
			}
				
		}
		
	if (seencuentra = false) {
		System.out.println("El numero no se encuentra entre los numeros aleatorios");
		}
		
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
