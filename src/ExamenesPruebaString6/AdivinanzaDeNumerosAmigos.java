package ExamenesPruebaString6;

import java.util.Scanner;

public class AdivinanzaDeNumerosAmigos {
	
//	a. (1.95 puntos) Adivinanza de números amigos (dificultad media). Dos números ‘a’ y ‘b’ se llaman
//	"números amigables" si la suma de los divisores propios de ‘a’ (excluyendo a ‘a’ mismo) es igual a ‘b’ y la
//	suma de los divisores propios de ‘b’ es igual a ‘a’. Escribe un programa que reciba un número entero y
//	encuentre el número amigable de menor valor mayor que él, si existe. El par más pequeño de números
//	amigos es (220, 284), y son amigos porque los divisores propios de 220 son 1, 2, 4, 5, 10, 11, 20, 22, 44,
//	55 y 110, de los cuales la suma es 284; y los divisores propios de 284 son 1, 2, 4, 71 y 142, de los cuales
//	la suma es 220
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.print("Introduce el numero que quieres saber que es amigable = ");
		num = sc.nextInt();
		
		 ComprobarSiEsAmigable(num);		
	}
	
	/**
	 * 
	 * @param num
	 */
	
	public static void ComprobarSiEsAmigable(int num) {
		int num2 = 0;
		int divisor = 1, divisor1 = 1;
		int total = 0, total1 = 0;
		boolean esamigable = true;
		
		for (int i = divisor; i < num; i++) {
			if (num % i == 0) {
				total = total + i;
			}
		}
		num2 = total;
		for (int i = divisor1; i < num2 ; i++) {
			if (num2 % i == 0) {
				total1 = total1 + i;
			}
		}
		
		if (total1 == num && total == num2 ) {
			esamigable = true;
		}else {
			esamigable = false;
		}
		
		
		if (esamigable) {
			System.out.print("Tu numero " + num + " Tiene de amigable el " + num2 );
		}else {
			System.out.println("No tiene amigable");
		}
		
		
	}

}
