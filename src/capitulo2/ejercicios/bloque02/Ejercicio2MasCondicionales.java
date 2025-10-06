package capitulo2.ejercicios.bloque02;

import java.util.Scanner;

public class Ejercicio2MasCondicionales {

	public static void main(String[] args) {
		
//		primerEjercicioAcumula();
//		segundoEjercicioCuenta();

	}

	
	public static void primerEjercicioAcumula() {
			
//		1º.- Realiza un ejercicio que acumule cinco números introducidos por el usuario, es decir, 
//		que sume las cantidades introducidas, pero realizando cuatro categorías: números negativos, 
//		números bajos (entre 0 y 25, ambos inclusive), números medios (entre 26 y 250, ambos inclusie) y 
//		números grandes (mayores de 250). Al finalizar el programa, 
//		se debe mostrar el total de las sumas de los números introducidos en cada una de las categorías.
//		
		
		
		
		Scanner sc = new Scanner(System.in);
		
		int numneg = 0
		,numbaj = 0
		,nummed = 0
		,numgran = 0
		,num;
		
		System.out.println("Introduce primer número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg + num;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj + num;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed + num;
		}else if (num > 250) {
			numgran = numgran + num;
		}
		
		System.out.println("Introduce segundo número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg + num;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj + num;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed + num;
		}else if (num > 250) {
			numgran = numgran + num;
		}
		
		System.out.println("Introduce tercer número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg + num;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj + num;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed + num;
		}else if (num > 250) {
			numgran = numgran + num;
		}
		
		System.out.println("Introduce cuarto número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg + num;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj + num;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed + num;
		}else if (num > 250) {
			numgran = numgran + num;
		}
		
		System.out.println("Introduce quinto número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg + num;
			
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj + num;
			
		}else if (num >= 26 && num <= 250) {
			nummed = nummed + num;
			
		}else if (num > 250) {
			numgran = numgran + num;
			
		}
		
		System.out.println("la suma de numeros negativos son= " +numneg);
		System.out.println("la sumas de numeros bajos son= " +numbaj);
		System.out.println("la sumas de numeros medios son= " +nummed);
		System.out.println("la sumas de numeros grandes son= " +numgran);
}
	
	public static void segundoEjercicioCuenta() {
		
//		2º.- Realiza un ejercicio igual al anterior, pero al acabar, 
//		el programa no debe mostrar la suma de los números, sino cuantos han entrado en cada categoría. 
//		A esto se llama contadores, 
//		a diferencia del ejercicio anterior, que reciben el nombre de acumuladores.
		
		
		Scanner sc = new Scanner(System.in);
		
		int numneg = 0
		,numbaj = 0
		,nummed = 0
		,numgran = 0
		,num;
		
		System.out.println("Introduce primer número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg +1;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj +1;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed +1;
		}else if (num > 250) {
			numgran = numgran +1;
		}
		
		System.out.println("Introduce segundo número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg +1;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj +1;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed +1;
		}else if (num > 250) {
			numgran = numgran +1;
		}
		
		System.out.println("Introduce tercer número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg +1;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj +1;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed +1;
		}else if (num > 250) {
			numgran = numgran +1;
		}
	
		System.out.println("Introduce cuarto número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg +1;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj +1;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed +1;
		}else if (num > 250) {
			numgran = numgran +1;
		}
		
		System.out.println("Introduce quinto número:");
		num = sc.nextInt();
		
		if (num < 0) {
			numneg = numneg +1;
		}else if (num >= 0 && num <= 25) {
			numbaj = numbaj +1;
		}else if (num >= 26 && num <= 250) {
			nummed = nummed +1;
		}else if (num > 250) {
			numgran = numgran +1;
		}
		
		System.out.println("Tus numeros negativos son= " +numneg);
		System.out.println("Tus numeros bajos son= " +numbaj);
		System.out.println("Tus numeros medios son= " +nummed);
		System.out.println("Tus numeros grandes son= " +numgran);
		
	}
	
	
	
	
}
