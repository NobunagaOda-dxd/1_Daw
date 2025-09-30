package capitulo01.ejercicios.bloque01;

import java.util.Scanner;

public class Ejercicio1Realizaunprogramaquepidaalusuariotresnúmeros {
	
	/*
	 * 1.- Realiza un programa que pida al usuario tres números: 
	 * uno de tipo entero, otro de tipo flotante y otro de tipo doble.
	 *  A continuación se tienen que mostrar en pantalla los tres números en una sola fila de la consola de salida.
	 * 
	 * */

	public static void main(String[] args) {
	
		
		Scanner sc = new Scanner(System.in);
		
		int num1;
		float num2;
		double num3;
		
		
		System.out.println("Introduce un numero entero = ");
		
		num1 = sc.nextInt();
		
		
		System.out.println("Introduce un numero flotante = ");
		
		num2 = sc.nextFloat();
		
		
		System.out.println("Introduce un numero doble = ");
		
		num3 = sc.nextDouble();
		
		System.out.println();
		
		System.out.println("Tus numeros son  " + num1 +" " +num2 +" "+num3);
		
	
	}
}
