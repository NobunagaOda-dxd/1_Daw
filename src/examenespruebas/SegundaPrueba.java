package examenespruebas;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class SegundaPrueba {
public static void main(String[] args) {
		
		
//		primerEjerciciosumadeNnumerosPrimos();
//		segundoEjerciciodeterminaSiUnNumeroEsPerfecto();
//		tercerEjercicioEncuentraelNterminodeFibonacci();
//		QuintoEjercicioCantidadDeDigitosNumeroAleatorio();
//		SextoEjercicioTirarundado();

	}

	
	public static void primerEjerciciosumadeNnumerosPrimos() {
//		(4 puntos) Realiza un programa en lenguaje Java que lleve a cabo los siguientes pasos:
		
//			a. (0,5 puntos) Se debe mostrar un menú en pantalla, que muestre varias opciones al usuario. El
//			menú debe terminar cuando el usuario introduzca el valor cero (0).
		
//			b. (1 punto) Si el usuario elige la opción “1”, el programa debe calcular el área de un polígono
//			pentágono. La fórmula es (5 * longitud del lado * apotema) / 2.
		
//			c. (1 punto) Si el usuario elige la opción “2”, el programa el área de un trapecio, cuya fórmula es.
				
//			d. (1 punto) Si el usuario elige la opción “3”, el programa debe generar números al azar entre 0 y 100,
//			hasta que la media de los generados esté entre 49 y 51.
		
//			e. (0,5 puntos) Si el usuario elige alguna opción diferente a 0, 1, 2 ó 3, se debe mostrar un error al
//			usuario.
				
		Scanner sc = new Scanner(System.in);
		double num = 0;
		double num1 = 0;
		double num2;

		for (int i = 1; i != 0; i++) {
		System.out.println("Menú\n"
				+ "1.- Area de un pentagono\n"
				+ "2.- Area de un trapecio\n"
				+ "3.- Media\n");
		
		System.out.print("Selecciona opcion = " );
		 i = sc.nextInt();			
				
		
			
		switch (i) {
		case 1:
			System.out.print("Introduzca la longitud del lado = ");
			num = sc.nextDouble();
			
			System.out.print("Introduzca la apotema = ");
			num1 = sc.nextDouble();
			
			System.out.println();
			
			System.out.print("La area de tu pentagono es = " + (5*num*num1)/2);
			System.out.println();
			break;
		case 2:
			System.out.print("Introduzca la longitud de la Base = ");
			num = sc.nextDouble();
			
			System.out.print("Introduzca la longitud de a base = ");
			num1 = sc.nextDouble();
			
			System.out.print("Introduzca la altura = ");
			num2 = sc.nextDouble();
			
			System.out.println();
			System.out.print("La area de tu trapecio es = " + (num+num1/2)*num2);
			System.out.println();
			break;
		case 3:
			Random rand = new Random();  
			int numeros[] = new int [100];
			int num4 = 0;
			
			for (int j = 0; j < numeros.length; j++) {
				 numeros[j] = rand.nextInt(0,100);
			}
			
			for (int j = 0; j < numeros.length; j++) {
				num4 += numeros[j];
				num4 = num4 / j; 
				System.out.println("La media es = " + num4);
			}
			break;
			case 4:
				if (i == 0) {
					System.out.println("exit");
					break;
					
				}

			default:
				System.out.println("Error opcion no valida");
			break;
			
		}
		
	}
		
			
 }
			
		
	/**
	 * 
	 */

	public static void segundoEjerciciodeterminaSiUnNumeroEsPerfecto () {
//		2. (2 puntos) Realiza un programa en Java que lleve a cabo los siguientes pasos:
//			a. (1 punto) Debes imprimir en pantalla todos los múltiplos de un número introducido por el usuario.
//			Los múltiplos deben ir desde 0 hasta un límite determinado por el usuario.
		
//			b. (1 punto) Para cada múltiplo que imprimas en pantalla, debes imprimir su tabla de multiplicar.
//		
		
		Scanner sc = new Scanner(System.in);
		int max;
		int num;
		int num1 = 0;
		System.out.print("Introduce el numero que quieras saber sus multiplos = ");
		num = sc.nextInt();
		
		System.out.print("Introduce el limite = ");
		max = sc.nextInt();
		
		System.out.println("Multiplos del " + num);

		for (int i = 0; i < max; i++) {
			
			num = num * 2;
			
			System.out.println(+num);
			
		}
		
      }
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioEncuentraelNterminodeFibonacci() {

////	(1,5 puntos) Realiza un programa en Java que lleve a cabo los siguientes pasos:
///
//		a. (1 punto) Para un número pedido al usuario, debes imprimir en pantalla todos sus divisores.
		
//		b. (0,5 puntos) Después de imprimir todos los divisores, el programa debe pedir un nuevo número
//		del que imprimir sus divisores. Si el usuario introduce el valor 0, el programa debe terminar
		
			
		Scanner sc = new Scanner(System.in);
		int num;
		
		;
		
		for (int i = 1; i != 0; i++) {
			System.out.print("Introduce el numero que quieres conocer en pantalla sus divisores = ");
			i = sc.nextInt();
			if (i == 0) {
				System.out.println("exit");
				break;
			}
			
		for (int j = 1; j <= i ; j++) {
			if (i % j == 0) {
				System.out.print("El " + j +" es divisor de " + i );
				System.out.println();
			}
		 }
		
	  }

 }
	
	/**
	 * 
	 */
	

	public static void QuintoEjercicioCantidadDeDigitosNumeroAleatorio() {
		
//////	4. (1,5 puntos) Realiza un programa en Java que muestre en pantalla 10 números PARES generados al azar,
//		comprendidos entre 20 y 30 o entre 40 y 50.

		int numeros[] = new int [20];
		Random rand = new Random();  
		
	
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(20 , 50);
		}
		
		
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] % 2 == 0) {
				System.out.println("Tu numero es par = " + numeros[i]);
			}
		}
		
		
	}
	
	/**
	 * 
	 */
	
	public static void SextoEjercicioTirarundado(){
		
//		5. (1 punto) Crea una clase con un método “main” que cree 10 variables enteras. Deben ser números enteros al
//		azar comprendidos entre 0 y 100. Muestra Todos los números en pantalla. Calcula la suma de los múltiplos de 5
//		y la media de los números impares.

		int acumulitivo = 0;
		int numeros[] = new int [10];
		Random rand = new Random();
		int acumula = 0;
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextInt(0 , 101);
		}
		
		for (int i = 0; i < numeros.length; i++) {
			acumulitivo += (numeros[i] * 5);
			
			if (numeros[i] % 2 != 0) {
				 acumula += numeros[i];
				 acumula = acumula/i;
				 
			}
			
		}
		
		System.out.print("La media de los numeros multiplos de 5 = " + acumulitivo);
		System.out.println(); 
		System.out.print("La media de los numeros impares = " + acumula);
		
		
			  
	}
		
	
}