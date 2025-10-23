package examenespruebas;

import java.util.Random;
import java.util.Scanner;

public class quinta_prueba {



	    public static void main(String[] args) {

	        // Llama aquí al método que quieras probar
//	        contadorDeDigitos();
//	        segundaMayorNota();
//	        numerosParesFibonacci();
//	        numerosPrimosGemelos();
	        menuCalculosMatematicos();
	    }

	    // -------------------------------------------------------------------------
	    // 1. CONTADOR DE DÍGITOS
	    // -------------------------------------------------------------------------
	    public static void contadorDeDigitos() {

	        // Generamos un número aleatorio entre 0 y 10.000
	        Random rand = new Random();
	        int num = rand.nextInt(0, 10000);

	        System.out.println("Tu número es: " + num);

	        // Variables para contar dígitos y sumar sus valores
	        int suma = 0;
	        int contador = 0;
	        int aux = num;

	        // Recorremos los dígitos
	        while (aux > 0) {
	            suma += aux % 10;
	            aux /= 10;
	            contador++;
	        }

	        // Mostramos resultados
	        System.out.println("La suma de sus dígitos es: " + suma);
	        System.out.println("Cantidad de dígitos: " + contador);
	    }

	    // -------------------------------------------------------------------------
	    // 2. SEGUNDA MAYOR NOTA
	    // -------------------------------------------------------------------------
	    public static void segundaMayorNota() {

	        Random rand = new Random();
	        int[] notas = new int[10];

	        // Generamos las notas y las mostramos
	        System.out.print("Notas: ");
	        for (int i = 0; i < notas.length; i++) {
	            notas[i] = rand.nextInt(0, 11); // entre 0 y 10
	            System.out.print(notas[i] + " ");
	        }

	        // Buscamos la mayor y la segunda mayor
	        int mayor = Integer.MIN_VALUE;
	        int segundoMayor = Integer.MIN_VALUE;

	        for (int nota : notas) {
	            if (nota > mayor) {
	                segundoMayor = mayor;
	                mayor = nota;
	            } else if (nota > segundoMayor && nota < mayor) {
	                segundoMayor = nota;
	            }
	        }

	        System.out.println("\nLa segunda mayor nota es: " + segundoMayor);
	    }

	    // -------------------------------------------------------------------------
	    // 3. NÚMEROS PARES DE FIBONACCI
	    // -------------------------------------------------------------------------
	    public static void numerosParesFibonacci() {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introduce cuántos números pares de la serie de Fibonacci quieres mostrar: ");
	        int cantidad = sc.nextInt();

	        int a = 0, b = 1, c;
	        int contador = 0;

	        // Generamos la serie y mostramos solo los pares
	        System.out.println("Números pares de Fibonacci:");
	        while (contador < cantidad) {
	            c = a + b;
	            a = b;
	            b = c;

	            if (c % 2 == 0) {
	                System.out.print(c + " ");
	                contador++;
	            }
	        }
	        System.out.println();
	    }

	    // -------------------------------------------------------------------------
	    // 4. NÚMEROS PRIMOS GEMELOS
	    // -------------------------------------------------------------------------
	    public static void numerosPrimosGemelos() {

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Introduce el límite inferior: ");
	        int min = sc.nextInt();
	        System.out.print("Introduce el límite superior: ");
	        int max = sc.nextInt();

	        System.out.println("Pares de números primos gemelos en el rango:");

	        // Recorremos el rango
	        for (int i = min; i <= max - 2; i++) {
	            if (esPrimo(i) && esPrimo(i + 2)) {
	                System.out.println("(" + i + ", " + (i + 2) + ")");
	            }
	        }
	    }

	    // Método auxiliar para verificar si un número es primo
	    public static boolean esPrimo(int n) {
	        if (n < 2) return false;
	        for (int i = 2; i <= Math.sqrt(n); i++) {
	            if (n % i == 0)
	                return false;
	        }
	        return true;
	    }

	    // -------------------------------------------------------------------------
	    // 5. MENÚ DE CÁLCULOS MATEMÁTICOS
	    // -------------------------------------------------------------------------
	    public static void menuCalculosMatematicos() {

	        Scanner sc = new Scanner(System.in);
	        Random rand = new Random();
	        int opcion;

	        do {
	            System.out.println("\n--- MENÚ DE CÁLCULOS MATEMÁTICOS ---");
	            System.out.println("1. Calcular el área de un pentágono");
	            System.out.println("2. Calcular el área de un trapecio");
	            System.out.println("3. Generar números aleatorios hasta que la media esté entre 49 y 51");
	            System.out.println("0. Salir");
	            System.out.print("Elige una opción: ");
	            opcion = sc.nextInt();

	            switch (opcion) {
	                case 1:
	                    System.out.print("Introduce la longitud del lado: ");
	                    double lado = sc.nextDouble();
	                    System.out.print("Introduce el apotema: ");
	                    double apotema = sc.nextDouble();
	                    double areaPentagono = (5 * lado * apotema) / 2;
	                    System.out.println("Área del pentágono: " + areaPentagono);
	                    break;

	                case 2:
	                    System.out.print("Introduce la base mayor: ");
	                    double baseMayor = sc.nextDouble();
	                    System.out.print("Introduce la base menor: ");
	                    double baseMenor = sc.nextDouble();
	                    System.out.print("Introduce la altura: ");
	                    double altura = sc.nextDouble();
	                    double areaTrapecio = ((baseMayor + baseMenor) * altura) / 2;
	                    System.out.println("Área del trapecio: " + areaTrapecio);
	                    break;

	                case 3:
	                    double media = 0;
	                    int suma = 0;
	                    int contador = 0;
	                    while (media < 49 || media > 51) {
	                        int num = rand.nextInt(101);
	                        suma += num;
	                        contador++;
	                        media = (double) suma / contador;
	                    }
	                    System.out.println("Media alcanzada: " + media + " tras generar " + contador + " números.");
	                    break;

	                case 0:
	                    System.out.println("Saliendo del programa...");
	                    break;

	                default:
	                    System.out.println("Opción no válida. Intenta de nuevo.");
	                    break;
	            }
	        } while (opcion != 0);
	    }
}
