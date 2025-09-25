package capitulo01.ejercicios.bloque01;

import javax.swing.JOptionPane;

public class Ejercicio3PideTresNumerosSuma {

	/*
	 * 
	3.- Realiza un programa que pida al usuario tres números y calcule 
	y muestre en pantalla la suma de los tres.
	 * 
	 * 
	 * */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String stringNumero = JOptionPane.showInputDialog("Introduzca un número entero:");
		int numero = Integer.parseInt(stringNumero);
		
		String stringNumero2 = JOptionPane.showInputDialog("Introduzca un número entero:");
		int numero2 = Integer.parseInt(stringNumero2);
		
		String stringNumero3 = JOptionPane.showInputDialog("Introduzca un número entero:");
		int numero3 = Integer.parseInt(stringNumero3);
		
		System.out.println("la suma de tus numeros son: " + (numero + numero2 + numero3));
		
	}

}
