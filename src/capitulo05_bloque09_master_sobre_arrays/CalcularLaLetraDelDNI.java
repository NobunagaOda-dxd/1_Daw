package capitulo05_bloque09_master_sobre_arrays;

import java.util.Scanner;

public class CalcularLaLetraDelDNI {
	
//	3.- Calcula la letra de un DNI, pediremos el DNI por teclado y nos devolverá el DNI completo. 
//	Para calcular la letra, cogeremos el resto de dividir nuestro dni entre 23, el resultado debe estar entre 0 y 22. 
//	Haz un método donde según el resultado de la anterior formula busque en un array de caracteres la posición que corresponda a la letra. 
//	El orden de los caracteres del array es: T, R, W, A, G, M, Y, F, P, D, X, B, N, J, Z, S, Q, V, H, L, C, K, E.
//	Por ejemplo, si introduzco 70588387, el resultado sera de 7 que corresponde a ‘F’.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char abecedario[] = new char[] {
			    'T','R','W','A','G','M','Y','F','P','D',
			    'X','B','N','J','Z','S','Q','V','H','L',
			    'C','K','E'
			};
		System.out.print("Introduce tu numero de DNI = ");
		int num = sc.nextInt();
		
		char letra = AveriguarLetraDelDNI(abecedario , num);
		System.out.println("Tu letra del DNI es = " + letra);
		
	}

	public static char AveriguarLetraDelDNI(char abecedario[] , int num) {
		char letra = 0;
		int divisor = 0;
		for (int i = 0; i < abecedario.length; i++) {
			divisor = num % 23;
			letra = abecedario[divisor];
		}
		
		
		
		
		return letra;
	}
	
	
}
