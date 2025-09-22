package capitulo01.ejercicios.bloque01;

import javax.swing.JOptionPane;

public class Ejercicio1Realizaunprogramaquepidaalusuariotresnúmeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String stringNumero = JOptionPane.showInputDialog("Introduzca un número entero:");
		int numero = Integer.parseInt(stringNumero);
		
		String stringNumeroFlotante = JOptionPane.showInputDialog("Introduzca un número flotante:");
		float numeroFlotante = Float.parseFloat(stringNumeroFlotante);
		
		String stringNumeroDouble = JOptionPane.showInputDialog("Introduzca un número doble:");
		double numeroDouble = Double.parseDouble(stringNumeroDouble);
		
		
		
		
		
		System.out.println("Todos los numeros   " + numero +"   " + numeroFlotante + "   " + numeroDouble );		
	
	}
}
