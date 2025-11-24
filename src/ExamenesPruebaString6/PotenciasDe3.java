package ExamenesPruebaString6;

import java.util.Scanner;

public class PotenciasDe3 {
	
//	b. (1.95 puntos) Potencias de 3 (dificultad media). Crea un programa que reciba un número entero positivo
//	y verifique si puede expresarse como una suma de números consecutivos de la forma 3
//	n
//	, es decir,
//
//	3
//	1+32+⋯+3k
//	, para algún ‘k’. Si es posible, muestra la combinación. Si no, devuelve un mensaje indicando
//
//	que no puede expresarse de esa manera. Por ejemplo, el número 39 es igual a 31 + 32 + 33
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.print("Introduce el numero que quieres saber si se puede expresar de forma consecutiva 3 = ");
		num = sc.nextInt();
		
		 ComprobarSiEsConsecutivo3(num);		
	}
	
	/**
	 * 
	 * @param num
	 */
	
	public static void ComprobarSiEsConsecutivo3(int num) {
		int potencia = 3;
		int total = 0;
		boolean esConsecutivo = false;
		
		for (int i = 1; i < num;i++) {
			potencia = (int) Math.pow(3, i);
			total += potencia;
			if (total == num) {
				esConsecutivo = true;
				break;
			}
		}
		
		
		
		if (esConsecutivo) {
			System.out.print("Tu numero es consecutivo 3" );
		}else {
			System.out.println("Tu numero no es consecutivo 3");
		}
		
		
	}

}
