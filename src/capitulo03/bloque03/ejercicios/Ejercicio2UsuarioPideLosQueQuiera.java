package capitulo03.bloque03.ejercicios;

import java.util.Scanner;

public class Ejercicio2UsuarioPideLosQueQuiera {

	public static void main(String[] args) {
		
//		2º.- Modifica el ejercicio anterior de manera que, en lugar de que el programa siempre pida cuatro números, 
//		sea el usuario el que decida cuantos números se van a pedir.
		
		Scanner sc = new Scanner(System.in);

		int num = 1;
		int num1 = 0;
		
		System.out.print("Introduce cuantos numeros vas a pedir= ");
		int reps = sc.nextInt();
		
		
	for (int  i = 0; i < reps ; i++) {
		System.out.print("Introduce el " + (i + 1) + " numero = ");
		num = sc.nextInt();
		
		if (num > 10) {
			num1 = num1 + num;
		}
		
	}
	System.out.print("La suma de tus numeros es = "+num1);
      }

        }
