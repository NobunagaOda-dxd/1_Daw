package capitulo01.ejercicios.bloque01;
import java.util.Scanner;

public class Ejercicios_bloque2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
////			primerEjercicioIndicamayor();
////			segundoEjerciciomuestraelmenor();
////			tercerEjercicioPide5VariablesMuestralaMayor();
////			cuartoejercicioPide5MuestraElMenor();
//				quintoEjercicioPideymuestramenoresymayores();
//				sextoEjercicioMuestrapares();
//				septimoEjercicoMuestraparesaniveldebits();
	}
		
		
		/*
		 * 1º.- Realiza un ejercicio
		 *  que pida dos variables al usuario, tras lo cual,
			muestre en pantalla el número mayor 
			de los dos introducidos.
		 * * 
		 * */
		
	public static void primerEjercicioIndicamayor() {
	  
		Scanner sc = new Scanner(System.in); 
		int num1;
		int num2;
		
		System.out.println("Intruce un numero");
		num1 = sc.nextInt();
		
		System.out.println("Intruce otro numero");
		num2 = sc.nextInt();
		
		if (num1 > num2) {
			System.out.println("el numero mayor es " +num1);
		} else if (num2 > num1) {
			System.out.println("el numero mayor es " +num2);
		} else {
			System.out.println("los numeros son iguales");
		}
		
		
	}
	
	/*
	 * 2º.- Repetir el ejercicio anterior para mostrar el número menor de los dos
			  introducidos .
	 * * 
	 * */
	
	public static void segundoEjerciciomuestraelmenor() {
		
		Scanner sc = new Scanner(System.in); 
		int num1;
		int num2;
		
		System.out.println("Intruce un numero");
		num1 = sc.nextInt();
		
		System.out.println("Intruce otro numero");
		num2 = sc.nextInt();
		
		if (num1 < num2) {
			System.out.println("el numero menor es " +num1);
		} else if (num2 < num1) {
			System.out.println("el numero menor es " +num2);
		} else {
			System.out.println("los numeros son iguales");
		}
		
	
	}
	
	/*3º.- Repetir el ejercicio 1º de este bloque de ejercicios, pero pidiendo al
	usuario cinco variables. Es decir, se pedirán al usuario cinco variables y se
	mostrará el mayor valor en pantalla.
	/*
	 * 
	 * */
	
	public static void tercerEjercicioPide5VariablesMuestralaMayor() {
		
		Scanner sc = new Scanner(System.in);
		
		int num1;
		int num2;
		int num3;
		int num4;
		int num5;
		
		System.out.println("Introduce el primer numero");
		num1 = sc.nextInt();
		
		System.out.println("Introduce el segundo numero");
		num2 = sc.nextInt();
		
		System.out.println("Introduce el tercer numero");
		num3 = sc.nextInt();
		
		System.out.println("Introduce el cuarto numero");
		num4 = sc.nextInt();
		
		System.out.println("Introduce el quinto numero");
		num5 = sc.nextInt();
		
		if (num1 > num2 && num1 > num3 && num1 > num4 && num1 > num5 ) {
			System.out.println("Tu numero mayor es = " +num1);
		}
		else if (num2 > num1 && num2 > num3 && num2 > num4 && num2 > num5 ) {
			System.out.println("Tu numero mayor es = " +num2);
		}
		else if (num3 > num1 && num3 > num2 && num3 > num4 && num4 > num5 ) {
			System.out.println("Tu numero mayor es = " +num3);
		}
		else if (num4 > num1 && num4 > num2 && num4 > num3 && num4 > num5 ) {
			System.out.println("Tu numero mayor es = " +num4);
		}
		else if (num5 > num1 && num5 > num2 && num5 > num3 && num5 > num4 ) {
			System.out.println("Tu numero mayor es = " +num5);
		}else {
			System.out.println("tus numeros son iguales" );
		}
	}
		public static void cuartoejercicioPide5MuestraElMenor() {
		
		/*
		 * 4º.- Repetir el ejercicio 3º de este bloque de ejercicios, pero mostrando el
			menor valor de los cinco introducidos por el usuario.
		 * 
		 * */	
		

			Scanner sc = new Scanner(System.in);
			
			int num1;
			int num2;
			int num3;
			int num4;
			int num5;
			
			System.out.println("Introduce el primer numero");
			num1 = sc.nextInt();
			
			System.out.println("Introduce el segundo numero");
			num2 = sc.nextInt();
			
			System.out.println("Introduce el tercer numero");
			num3 = sc.nextInt();
			
			System.out.println("Introduce el cuarto numero");
			num4 = sc.nextInt();
			
			System.out.println("Introduce el quinto numero");
			num5 = sc.nextInt();
			
			if (num1 < num2 && num1 < num3 && num1 < num4 && num1 < num5 ) {
				System.out.println("Tu numero menor es = " +num1);
			}
			else if (num2 < num1 && num2 < num3 && num2 < num4 && num2 < num5 ) {
				System.out.println("Tu numero menor es = " +num2);
			}
			else if (num3 < num1 && num3 < num2 && num3 < num4 && num4 < num5 ) {
				System.out.println("Tu numero menor es = " +num3);
			}
			else if (num4 < num1 && num4 < num2 && num4 < num3 && num4 < num5 ) {
				System.out.println("Tu numero menor es = " +num4);
			}
			else if (num5 < num1 && num5 < num2 && num5 < num3 && num5 < num4 ) {
				System.out.println("Tu numero menor es = " +num5);
			}else {
				System.out.println("tus numeros son iguales" );
				}
			
	}
		/*
		 * 5º.- Pedir al usuario cinco números, e imprimir posteriormente el mayor valor
			introducido y el menor valor introducido.
		 *  
		 *  
		 *  
		 *  */
		public static void quintoEjercicioPideymuestramenoresymayores() {
		
Scanner sc = new Scanner(System.in);
			
			int num1;
			int num2;
			int num3;
			int num4;
			int num5;
			
			System.out.println("Introduce el primer numero");
			num1 = sc.nextInt();
			
			System.out.println("Introduce el segundo numero");
			num2 = sc.nextInt();
			
			System.out.println("Introduce el tercer numero");
			num3 = sc.nextInt();
			
			System.out.println("Introduce el cuarto numero");
			num4 = sc.nextInt();
			
			System.out.println("Introduce el quinto numero");
			num5 = sc.nextInt();
			
			if (num1 < num2 && num1 < num3 && num1 < num4 && num1 < num5 ) {
				System.out.println("Tu numero menor es = " +num1);
			}
			else if (num2 < num1 && num2 < num3 && num2 < num4 && num2 < num5 ) {
				System.out.println("Tu numero menor es = " +num2);
			}
			else if (num3 < num1 && num3 < num2 && num3 < num4 && num4 < num5 ) {
				System.out.println("Tu numero menor es = " +num3);
			}
			else if (num4 < num1 && num4 < num2 && num4 < num3 && num4 < num5 ) {
				System.out.println("Tu numero menor es = " +num4);
			}
			else if (num5 < num1 && num5 < num2 && num5 < num3 && num5 < num4 ) {
				System.out.println("Tu numero menor es = " +num5);
			}if (num1 > num2 && num1 > num3 && num1 > num4 && num1 > num5 ) {
				System.out.println("Tu numero mayor es = " +num1);
			}
			else if (num2 > num1 && num2 > num3 && num2 > num4 && num2 > num5 ) {
				System.out.println("Tu numero mayor es = " +num2);
			}
			else if (num3 > num1 && num3 > num2 && num3 > num4 && num4 > num5 ) {
				System.out.println("Tu numero mayor es = " +num3);
			}
			else if (num4 > num1 && num4 > num2 && num4 > num3 && num4 > num5 ) {
				System.out.println("Tu numero mayor es = " +num4);
			}
			else if (num5 > num1 && num5 > num2 && num5 > num3 && num5 > num4 ) {
				System.out.println("Tu numero mayor es = " +num5);
			}else {
				System.out.println("tus numeros son iguales" );
			}
			
		
						
			
			
		}	
		
		public static void sextoEjercicioMuestrapares() {
		
			/*
			 *6º.- Realizar un ejercicio en Java que pida un número al usuario e indique en
				pantalla si se trata de un número par o impar. Recuerda que un número par
				es aquel cuyo resto de su división entre dos sea siempre cero, y recuerda
				que un número impar es aquel cuyo resto de su división entre dos sea
				siempre uno.

			 *  
			 *  
			 *  
			 *  */
			
			Scanner sc = new Scanner(System.in);
			
			int num1;
			System.out.println("Introduce un numero");
			num1 = sc.nextInt();
			
			if (num1 %2 == 0) {
				System.out.println("Tu numero es par");
			}else {
				System.out.println("tu numero es impar");
			}
			
			
						
			
		}
		
		
		public static void septimoEjercicoMuestraparesaniveldebits() {
			
//			7º.- Utiliza la operación AND y el operador "if", para tratar de averiguar 
//			si un número introducido por el usuario es par o impar. 
//			Sería recomendable que estudiases el código de la 
//			clase "OperadoresANivelDeBits" del capítulo 1 de este tutorial.
			
			
			Scanner sc = new Scanner(System.in);
			
			int num1;
			System.out.println("Introduce un numero");
			num1 = sc.nextInt();
			
			if ((num1 & 1)== 0) {
				System.out.println("Tu numero es par");
			}else {
				System.out.println("tu numero es impar");
			}

								
		
		}
}
