package capitulo03.bloque03.ejercicios;

import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio1SumaMayor10 {

	public static void main(String[] args) {
		
		
		
//		
//		1º.- Realiza un programa que pida al usuario cuatro números enteros, y calcule la suma solo de aquellos números introducidos por el usuario, 
//		que sean mayores de 10. Es decir, que si el usuario introduce el 5, el 15, el 6 y el 25, el programa debe calcular la suma solo de 15 más 25, 
//		ya que 5 y 6 son menores de 10.

		
		Scanner sc = new Scanner(System.in);

		int num = 0;
		int num1;
		
		
	for (int i = 1; i < 5; i++) {
		System.out.print("Introduce un numero =");
		num1 = sc.nextInt();
		
		if (num1 > 10) {
			num += num1;
		}
		
		
		
}
	System.out.println("La suma de tus numeros es = "+num);
	
		}
	
	}