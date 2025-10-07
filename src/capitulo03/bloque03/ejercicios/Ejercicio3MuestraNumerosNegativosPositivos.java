package capitulo03.bloque03.ejercicios;

import java.util.Scanner;

public class Ejercicio3MuestraNumerosNegativosPositivos {

	public static void main(String[] args) {

//		3º.- Realiza un ejercicio que pida números al usuario, tantos como indique el usuario. 
//		al final debe aparecer cuantos números positivos y negativos se han introducido.
		
		Scanner sc = new Scanner(System.in);

		int num = 1;
		int num1 = 0;
		int numneg = 0;
		int numpos = 0;
		
	for (int i = 1; num != 0; i++) {
		System.out.print("Introduce el " + i +" numero (con 0 sales) =");
		num = sc.nextInt();
		
		if (num > 0) {
			numpos = numpos + 1;
			
		}else if (num < 0) {
			numneg = numneg + 1;
		}
				}
		System.out.println("Tus numeros positivo "+numpos);
		System.out.println("Tus numeros negativos "+numneg);

	
      }

        }