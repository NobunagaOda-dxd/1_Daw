package capitulo01.ejercicios.bloque01;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Ejercicio2Igualsoloquemostrarcadavezquelopones {
	
	/*
	 * 2.- Realiza un programa igual al anterior, con la particularidad de que ahora se debe mostrar cada número justo 
	 * a continuación del momento en que ha sido introducido.
	 * 
	 * */	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		int num1;
		float num2;
		double num3;
		
		System.out.println("Introduce un numero entero:");
		num1 = sc.nextInt();
		System.out.println("Tu numero entero es=  " + num1);
		
		System.out.println();
		
		System.out.println("Introduce un numero float:");
		num2 = sc.nextFloat();
		System.out.println("Tu numero flotante es=  " + num2);
		
		System.out.println();
		
		
		System.out.println("Introduce un numero doble:");
		num3 = sc.nextDouble();
		System.out.println("Tu numero doble es=  " + num3);
		
	}

}
