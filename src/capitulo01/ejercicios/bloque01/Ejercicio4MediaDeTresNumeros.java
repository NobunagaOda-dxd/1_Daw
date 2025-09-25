package capitulo01.ejercicios.bloque01;

import java.util.Scanner;

public class Ejercicio4MediaDeTresNumeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * 4.- Realiza un programa que muestre la media de tres números introducidos.
		 * 
		 * 
		 * */
		
		Scanner sc = new Scanner(System.in);
		
		double num1;
		double num2;
		double num3;
		
		System.out.println("Introduce tres numeros:");
		num1 = sc.nextInt();
		num2 = sc.nextDouble();
		num3 = sc.nextDouble();
		
		System.out.println();
		
		System.out.println("Tus numeros son " + num1 +" " +num2 +" "+num3);
		
		System.out.println();
		
		System.out.println("Tu media es: " +(num1+num2+num3)/3);
		
		
	}

}
