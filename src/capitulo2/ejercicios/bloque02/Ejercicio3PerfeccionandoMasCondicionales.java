package capitulo2.ejercicios.bloque02;

import java.util.Scanner;

public class Ejercicio3PerfeccionandoMasCondicionales {

public static void main(String[] args) {
		
		
//		primerEjercicioCalificaciones();
//		segundoEjercicioCalculadoraAvanzada();
//		tercerEjercicioCalculoFormulas();
		cuartoEjercicioCompra();


	}

	
	public static void primerEjercicioCalificaciones() {
		
//		1º.- Realiza un ejercicio que califique la nota obtenida por un alumno/a en un examen. 
//		El ejercicio pedirá al usuario la nota numérica, y se imprimirá en pantalla su traducción a nota de texto: 
//		muy deficiente, insuficiente, suficiente, bien, notable y sobresaliente. 
//		Debes realizar el ejercicio a través de una sentencia switch, no de if anidados.
		
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		
		System.out.print("Introduce tu nota ");
		num= sc.nextInt();
		
		switch (num) {
		case 0:
		case 1:
			System.out.println("Muy deficiente"); 
			break;
		case 2:
		case 3:
		case 4:
			System.out.println("insuficiente");
			break;
		case 5:
			System.out.println("Suficiente");
			break;
		case 6:
			System.out.println("Bien");
			break;
		case 7:
		case 8:
			System.out.println("Notable");
			break;
		case 9:
		case 10:
			System.out.println("Sobresaliente");
			break;
		default:
			System.out.println("Error, esta nota no pertenece a ninguna nota");
	}
		
		
				
	}

	public static void segundoEjercicioCalculadoraAvanzada() {
		
		
//		2º.- Realiza una calculadora avanzada, pero con la particularidad 
//		de que las operaciones deben ser raices, potencias y el módulo de la división.
		
		
		Scanner sc = new Scanner(System.in);
		
		int opcion;
		double num1 ,num2;
		
		System.out.println("Menú\n"
				+ "1.- Raices\n"
				+ "2.- Potencias\n"
				+ "3.- Modulo de la division");
		
		
		System.out.print("Selecciona opcion = " );
		opcion = sc.nextInt();
		
						
		
		switch (opcion) {
		case 1:
			System.out.print("Introduce un numero= ");
			num1 = sc.nextDouble();
			System.out.print("la raiz vale: " + Math.sqrt(num1));
			
			break;
		case 2:
			System.out.print("Dame el primer numero= ");
			num1 = sc.nextDouble();
			System.out.print("Dame el segundo numero= ");
			num2 = sc.nextDouble();
			System.out.print("la potencia vale: " + Math.pow(num1, num2));
			break;
		case 3:
			System.out.print("Dame el primer numero= ");
			num1 = sc.nextDouble();
			System.out.print("Dame el segundo numero= ");
			num2 = sc.nextDouble();
			System.out.print("el modulo de division es: " + num1 % num2);
			break;
		default:
			System.out.println("Esa opción no esta recogida en el menu");
			break;
		}
		
		
		
	}
	
	public static void tercerEjercicioCalculoFormulas() {
		
		

//3º.- Realiza un programa que resuelva lo siguientes puntos:
//               a.- Que muestre un menú en pantalla con opciones para:
//                           1. Cálculo de la hipotenusa de un triángulo.
//                           2. Cálculo de la superficie de una circunferencia.
//                           3. Cálculo del perímetro de una circunferencia.
//                           4. Cálculo del área de un rectángulo.
//                           5. Cálculo del área de un triángulo.
//               b.- En la opción "1" debe pedir dos datos, correspondientes a las longitudes de los dos catetos de un triángulo. Se debe imprimir la longitud de la hipotenusa. 
//					Recuerda que Hipotenusa al cuadrado = cateto1 al cuadrado + cateto2 al cuadrado.
		
//               c.- En la opción "2" debe pedir la longitud del radio de una circunferencia e imprimir la superficie de la misma. 
//				Recuerda que el área es igual a PI por el radio al cuadrado. Recuerda también que PI es igual a 3,1416.
		
//               d.- En la opción "3" debe pedir la longitud del radio de una circunferencia e imprimir la longitud del perímetro de la misma. 
//					Recuerda que la longitud de la circunferencia = 2 por PI por el radio.
		
//               e.- En la opción "4" debe pedir las longitudes de la base y la altura de un rectángulo, e imprimir el área de dicho rectángulo. 
//					Recuerda que el área del rectángulo es igual a la base por la altura.
		
//               f.- En la opción "5" debe pedir la base y la altura de un tríangulo e imprimir el área del mismo. 
//					Recuerda que el área del triángulo es la mitad del área del rectángulo de igual base y altura.
		
//               g.- Si la opción no fuese "0", "1", "2", "3", "4" o "5", el programa deberá dar el mensaje de "opción incorrecta".
		
		Scanner sc = new Scanner(System.in);
		
		int opcion;
		double num1 ,num2,num3;
		
		System.out.println("Menú\n"
				+ "1.- Cálculo de la hipotenusa de un triángulo\n"
				+ "2.- Cálculo de la superficie de una circunferencia\n"
				+ "3.- Cálculo del perímetro de una circunferencia\n"
				+ "4. Cálculo del área de un rectángulo\n"
				+ "5. Cálculo del área de un triángulo" );
		
		
		System.out.print("Selecciona opcion = " );
		opcion = sc.nextInt();
		
		
		switch (opcion) {
		case 1:
			System.out.print("Introduce un cateto= ");
			num1 = sc.nextDouble();
			System.out.print("Dame el segundo cateto= ");
			num2 = sc.nextDouble();
			System.out.print("la hipotenusa del triangulo vale: " + (Math.sqrt(Math.pow(num1,2) + Math.pow(num2,2))));
			break;
		case 2:
			System.out.print("Dame la longitud del radio= ");
			num1 = sc.nextDouble();
			System.out.print("La superficie de la circunferencia es: " + 3.1416*Math.pow(num1,2));
			break;
		case 3:
			System.out.print("Dame longitud del radio= ");
			num1 = sc.nextDouble();
			System.out.print("El perimetro de la circunferencia es: " + 2*3.1416*num1);
			break;
		case 4:
			System.out.print("Dame Longitud de la base= ");
			num1 = sc.nextDouble();
			System.out.print("Dame La altura del rentangulo= ");
			num2 = sc.nextDouble();
			System.out.print("el area del rentangulo es: " + num1 * num2);
			break;
		case 5:
			System.out.print("Dame Longitud de la base= ");
			num1 = sc.nextDouble();
			System.out.print("Dame La altura del triangulo= ");
			num2 = sc.nextDouble();
			System.out.print("el area del triangulo es: " + (num1 * num2)%2);
			break;
		default:
			System.out.println("Esa opción no esta recogida en el menu");
			break;
		}
		
		
		
		
	}
	
	public static void cuartoEjercicioCompra() {
		
//		4º.- Escribe un programa que lea el importe de una compra y la cantidad recibida y calcule el cambio a devolver, 
//		teniendo en cuenta que el número de monedas que se devuelven debe ser mínimo. 
//		Suponer que el sistema monetario utilizado consta de monedas de 100, 50, 20, 5, y 1 unidad. 
//		El precio viene dado en unidades monetarias enteras.
//		Ejemplo: Pagamos con 2000 unidades monetarias un articulo que nos cuesta 375 unidades monetarias, 
//		la vuelta (1625 u) debería de ser de la siguiente forma:
//		- 16 monedas de 100 = 1600
//		- 1 moneda de 25 = 25
		
			Scanner sc = new Scanner(System.in);
		
		  int compra;
		  int venta;
		  int cambio;
		  
		  int monedas100 = 0,monedas50 = 0, monedas20 = 0, monedas5 = 0, monedas1 = 0 ;
		  
		  System.out.print("Introduce el precio de tu compra= ");
		  compra = sc.nextInt();
		  
		  System.out.print("Introduce el importe=");
		  venta = sc.nextInt();
		  
		  cambio = venta - compra;
		  
		  if (compra > venta) {
			System.out.println("Importe insuficiente");
		}else {
			System.out.print("Tu cambio es= " +cambio);
		}
		  System.out.println();
		  
		  if (cambio >= 100) {
			monedas100 = cambio/100;
			cambio = cambio%100; 
		} if (cambio >= 50) {
			monedas50 = cambio/50;
			cambio = cambio%50;
		} if (cambio >= 20) {
			monedas20 = cambio/20;
			cambio = cambio%20;
		} if (cambio >= 5) {
			monedas5 = cambio/5;
			cambio = cambio%5;
		} if (cambio >= 1) {
			monedas1 = cambio;
		}
		
		
		  if (monedas100 > 0) {
			System.out.println("Tus monedas de 100 son= "+monedas100);
		} if (monedas50 > 0) {
			System.out.println("Tus monedas de 50 son= "+monedas50);
		} if (monedas20 > 0) {
			System.out.println("Tus monedas de 20 son= " +monedas20);
		} if (monedas5 > 0) {
			System.out.println("Tus monedas de 5 son= "+ monedas5);
		} if (monedas1 > 0) {
			System.out.println("Tus monedas de 1 son = "+monedas1);
		}
		  
				  
		  
	}
}
	
	
	
	

