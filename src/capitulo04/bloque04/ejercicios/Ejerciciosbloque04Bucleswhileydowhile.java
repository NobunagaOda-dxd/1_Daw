package capitulo04.bloque04.ejercicios;

import java.util.Scanner;

public class Ejerciciosbloque04Bucleswhileydowhile {

public static void main(String[] args) {
		
		
//		primerEjercicioesprimo();
//		segundoEjercicioesprimoOCompuestoconlimite();
//		tercerEjercicioTablasDeMultiplicar();
//		cuartoEjercicioPasaAbinario();
//		QuintoEjercicioFactorial();

	}

	
	public static void primerEjercicioesprimo() {
////		1º.- Crea un programa que compruebe si un número es primo o no. Debes pedir al usuario un número y 
//		después informar de si se trata de un número primo o compuesto. 
//		Tienes prohibido el uso del bucle "for".
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		int divisor = 2;
		boolean esprimo = true;
		
		System.out.print("Introduce tu numero = ");
		num = sc.nextInt();
		
		if (num <= 1) {
			System.out.println("Tu numero no es primo ni compuesto = "+num);
			return;
		}
		
		while (divisor * divisor <= num) {
			if (num % divisor == 0) {
				esprimo = false;
				break;
			}
			divisor++;
		}
		
		if (esprimo) {
			System.out.println("Tu numero es primo = " +num);
		}else {
			System.out.println("Tu numero es compuesto = " +num);
		}
				
	}
	
	/**
	 * 
	 */

	public static void segundoEjercicioesprimoOCompuestoconlimite () {
//			2º.- Crea un programa que compruebe si son primos o compuestos todos los números entre un límite inferior 
//		y uno superior que debes pedir al usuario. Tienes prohibido el uso del bucle "for".
	
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		int divisor = 2;
		boolean esprimo = true;
		int limitemin;
		int limitemax;
		
		
		System.out.print("Introduce tu limite minimo = ");
		limitemin = sc.nextInt();
		
		System.out.println();
		
		System.out.print("Introduce tu limite maximo = ");
		limitemax = sc.nextInt();
		
		num = limitemin;
		
		do {
			if (num <= 1) {
				System.out.print("Tu numero no es ni primo ni compuesto = "+num);
			}
			
			esprimo = true;
			divisor = 2;
			do {
				
				if (num % divisor == 0) {
					esprimo = false;
					break;
				}
				divisor++;
								
			} while (divisor < num);
			
			if (esprimo) {
				System.out.println("Tu numero es primo = " +num);
			}else {
				System.out.println("Tu numero es compuesto = " +num);
			}
			num++;
		} while (num <= limitemax); {
				
			}
			
		}
    
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioTablasDeMultiplicar() {
		
//			3º.- Crea un ejercicio que imprima en pantalla todas las tablas de multiplicar desde el 1 hasta el 15. 
//		Debes utilizar únicamente bucles de tipo "do...while".
		

		int num = 0;
		int factor = 1;
		
		do {
			num++;
			System.out.println();
			
			System.out.println("Tabla de multiplicar del = " +num);
			
			System.out.println();
			
			factor = 1;
			
			do {
				System.out.println(factor + " x " + num + " = " + (factor * num));
				factor++;
				
			} while (factor <= 10);
			
		} while (num < 15);
	

		    }
		
	
	/**
	 * 
	 */
	
	public static void cuartoEjercicioPasaAbinario() {
		
//		4º.- Crea un programa que pida al usuario un número e 
//		imprima ese número en binario. Tienes prohibido el uso del bucle "for".

		
		
		Scanner sc = new Scanner(System.in);

		int num;
		int resto;
		String binario = "";
		System.out.print("Introduce un numero = ");
		num = sc.nextInt();
		
		
		if (num == 0) {
			System.out.print("Tu numero binario es = " +num);
			System.out.println();
		}
		else {
			while (num > 0) {
				resto = num % 2;
				binario = resto + binario;
			num = num/2;

		}
		System.out.println("Tu numero binario es = "+binario);	
		}
		  
	}
	

	public static void QuintoEjercicioFactorial() {
		
//		5º.- Calcula el factorial de un número dado por el usuario. Debes usar sólo el bucle while.


		Scanner sc = new Scanner(System.in);
		int num ;
		
		int contador = 1;
		
		int factorial = 1;
		
		System.out.print("Introduce un numero del que deses calcular el factorial = ");
		num = sc.nextInt();
		
		if (num < 1) {
			System.out.println("A tu numero no se le puede calcular el factorial");
		}else {
			contador = 1;
			factorial = 1;
			while (contador <= num) {
				
				factorial = factorial * contador;
				contador++;
				
		}
		
			System.out.println("Tu factorial es = "+ factorial);
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		  
	}
}