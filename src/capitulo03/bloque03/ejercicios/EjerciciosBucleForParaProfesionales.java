package capitulo03.bloque03.ejercicios;

import java.util.Scanner;


public class EjerciciosBucleForParaProfesionales {

public static void main(String[] args) {
		
		
//		primerEjercicioMediaySuma();
		segundoEjercicioMostrarMayoryMenor();
//		tercerEjercicioTablaDeMultiplicar();
//		cuartoEjercicioPositivosYNegativos();


	}

	
	public static void primerEjercicioMediaySuma() {
//		1º.- Realiza un ejercicio que pida números al usuario. El programa debe detenerse cuando el usuario introduzca el número 0 (cero), 
//		que no debe tenerse en cuenta para ninguna operación aritmética, simplemente para salir de la aplicación. Cuando el programa haya terminado, 
//		se debe sacar en pantalla el valor de la suma  y de la media de todos los números.
		
		
		Scanner sc = new Scanner(System.in);
		
		int num = 1;
		int suma = 0;
		int acumula;
		int acumula1;
		int contador = 0;
		acumula = num;
		acumula1 = acumula;
		for (int i = 1; num !=0; i++) {
			System.out.print("Introduce tu "+i+" numero (introduce 0 para salir) = ");
			num = sc.nextInt();
			if (num != 0) {
				suma = num + suma;
				contador = contador +1;
			}
			
			acumula = suma / contador;
			
			
		}
		System.out.println("Tu suma de numeros es = "+suma);
		System.out.print("Tu media de numeros es = "+acumula);
				
	}
	
	/**
	 * 
	 */

	public static void segundoEjercicioMostrarMayoryMenor () {
//		2º.- Realiza un ejercicio que pida números al usuario hasta que este introduzca el 0 (cero). Al finalizar el ejercicio se debe imprimir en pantalla 
//		el valor mayor y el menor introducido. 
//		El valor 0 (cero) no debe tenerse en cuenta.
		
		Scanner sc = new Scanner(System.in);
        int num;
        int mayor = 0;
        int menor = 0;
        boolean primero = true; 


        while (true) {
            System.out.print("Introduce un número (0 para salir): ");
            num = sc.nextInt();

            if (num == 0) {
                break;
            }
            
            if (primero) {
                mayor = num;
                menor = num;
                primero = false;
            } else {
            	
                if (num > mayor) {
                    mayor = num;
                }
                if (num < menor) {
                    menor = num;
                }
            }
        }

        if (primero) {
            System.out.println("No se introdujeron números válidos.");
        } else {
            System.out.println("Tu número mayor es: " + mayor);
            System.out.println("Tu número menor es: " + menor);
        }

    }
	
	/**
	 * 
	 */
	
	public static void tercerEjercicioTablaDeMultiplicar() {
		
//		3º.- Realiza un ejercicio que pida números al usuario, hasta que uno de ellos sea 0 (cero). 
//		Para cada número introducido se debe mostrar en pantalla su tabla de multiplicar, desde el 0 (cero) hasta el 10.
		

		        Scanner sc = new Scanner(System.in);
		        int num = 0;

		     while (true) {
				System.out.print("Introduce un numero (0 para terminar) = ");
				num = sc.nextInt();
				if (num == 0) {
					System.out.print("Tu programa a terminado");
					break;
				}
			
		     
		     for (int i = 1; i <= 10; i++) {
					System.out.println(i + " x " + num + " = " + (i * num));
				}
		     System.out.println();
		     }

		    }
		
	
	/**
	 * 
	 */
	
	public static void cuartoEjercicioPositivosYNegativos() {
		
//		4º.- Realiza un ejercicio que pida números al usuario, hasta que uno de ellos sea 0 (cero). 
//		Al finalizar se debe imprimir en pantalla cuantos son positivos y cuantos negativos. No debes tener en cuenta el 0 (cero).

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
	
	