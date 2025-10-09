package capitulo03.bloque03.ejercicios;

import java.util.Scanner;

public class MasSobreElBucleFor {

public static void main(String[] args) {
		
		
//		primerEjercicioMedia();
		segundoEjercicioMayorMenor();
//		tercerEjercicioMultiplos();
//		cuartoEjercicioMultiplosLimitaUsuario();


	}

	
	public static void primerEjercicioMedia() {
//	1º.- Media de una cantidad de números introducidos por el usuario. El usuario especificará una cantidad de números, 
//		tras lo cual se le deben pedir tantos como este haya indicado. Al final se debe imprimir la media.
		
		Scanner sc = new Scanner(System.in);
		
		int contador;
		int num;
		int num1 = 0;
		
		System.out.print("Introduce cuantos numeros quieres pedir = ");
		contador = sc.nextInt();
		
		for ( int i = 0; i < contador ; i++) {
			System.out.print("Introduce tu "+i+" numero = ");
			num = sc.nextInt();
			num1 = num + num1;				
			
			}
		
		num1 = num1/contador;
		
		System.out.print("Tu media es = "+num1);
				
	}
	
	/**
	 * 
	 */

	public static void segundoEjercicioMayorMenor () {
//		2º.- Mayor y menor de una cantidad de números dada por el usuario. 
//		El usuario introducirá una cantidad de números, tras lo cual se le deben pedir tantos como este haya indicado. 
//		Al final se debe imprimir el mayor y el menor de todos los introducidos.
		
		Scanner sc = new Scanner(System.in);
		int num;
		int mayor = 0;
		int menor = 0;
		int contador;
		
		
		System.out.print("Introduce cuantos numeros quieres pedir = ");
		contador = sc.nextInt();
		
		System.out.print("Introduce tu 1 numero = ");
		num = sc.nextInt();
		mayor = num;
		menor = num;
		
		for (int i = 2; i <= contador; i++) {
			System.out.print("Introduce tu "+i+" numero = ");
			num = sc.nextInt();
			if (num > mayor) {
				mayor = num;
			}if (num < menor ) {
				menor = num;
			}
		}
		
		System.out.println("Tu numero mayor es = " +mayor);
		System.out.println("Tu numero menor es = " +menor);
		

		
	}
	
	
	/**
	 * 
	 */
	public static void tercerEjercicioMultiplos() {
		
//		3º.- Ejercicio que obtenga todos los múltiplos de un número introducido por el usuario. 
//		Se imprimirán todos los múltiplos menores de 100, este será el límite.
		
		Scanner sc = new Scanner(System.in);
		
		int limite = 100;
		int num;
		
		System.out.print("Introduce el numero que quieres saber sus multiplos = ");
		num = sc.nextInt();
		
		for (int i = 1; (num*i) < limite; i++) {
			int multiplo = num*i;
			System.out.println("Tus multiplos menores de 100 son = "+multiplo);

		}		
	}
	
	
	/**
	 * 
	 */
	public static void cuartoEjercicioMultiplosLimitaUsuario() {
		
//		4º.- Reforma el ejercicio anterior, para que el límite sea también introducido por el usuario.
		
		
		Scanner sc = new Scanner(System.in);
		
		int limite ;
		int num;
		
		System.out.print("Introduce el limite que quieres establecer = ");
		limite = sc.nextInt();
		
		System.out.print("Introduce el numero que quieres saber sus multiplos = ");
		num = sc.nextInt();
		
		
		for (int i = 1; (num*i) < limite; i++) {
			int multiplo = num*i;
			System.out.println("Tus multiplos menores de 100 son = "+multiplo);

		}
		
		
		
		  
	}
}
	
	