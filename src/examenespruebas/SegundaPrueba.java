package examenespruebas;

import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

import java.util.Random;
import java.util.Scanner;

public class SegundaPrueba {

    public static void main(String[] args) {

//        menuAreasYMedia();
//        mostrarMultiplosYTablas();
//        mostrarDivisoresHastaCero();
//        mostrarNumerosParesAleatorios();
//        calcularSumaMultiplos5YMediaImpares();

    }

    // 1️⃣ MENÚ: área de pentágono, trapecio y media
    public static void menuAreasYMedia() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- MENÚ DE CÁLCULOS ---");
            System.out.println("1. Área de un pentágono");
            System.out.println("2. Área de un trapecio");
            System.out.println("3. Media de números aleatorios");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Introduce la longitud del lado: ");
                    double lado = sc.nextDouble();
                    System.out.print("Introduce la apotema: ");
                    double apotema = sc.nextDouble();
                    double areaPentagono = (5 * lado * apotema) / 2;
                    System.out.println("Área del pentágono = " + areaPentagono);
                    break;

                case 2:
                    System.out.print("Introduce la base mayor: ");
                    double baseMayor = sc.nextDouble();
                    System.out.print("Introduce la base menor: ");
                    double baseMenor = sc.nextDouble();
                    System.out.print("Introduce la altura: ");
                    double altura = sc.nextDouble();
                    double areaTrapecio = ((baseMayor + baseMenor) * altura) / 2;
                    System.out.println("Área del trapecio = " + areaTrapecio);
                    break;

                case 3:
                    Random rand = new Random();
                    double suma = 0;
                    int contador = 0;
                    double media;

                    do {
                        int num = rand.nextInt(101);
                        suma += num;
                        contador++;
                        media = suma / contador;
                    } while (media < 49 || media > 51);

                    System.out.println("Media final = " + media + " (tras " + contador + " números)");
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("❌ Error: opción no válida.");
                    break;
            }
        }
        sc.close();
    }

    // 2️⃣ Múltiplos y tablas
    public static void mostrarMultiplosYTablas() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el número base: ");
        int num = sc.nextInt();
        System.out.print("Introduce el límite máximo: ");
        int limite = sc.nextInt();

        System.out.println("\nMúltiplos de " + num + " hasta " + limite + ":");
        for (int i = num; i <= limite; i += num) {
            System.out.println("→ " + i);
            System.out.println("Tabla de multiplicar del " + i + ":");
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }
        sc.close();
    }

    // 3️⃣ Mostrar divisores hasta que el usuario ponga 0
    public static void mostrarDivisoresHastaCero() {
        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.print("Introduce un número (0 para salir): ");
            num = sc.nextInt();

            if (num != 0) {
                System.out.println("Divisores de " + num + ":");
                for (int i = 1; i <= num; i++) {
                    if (num % i == 0) {
                        System.out.println(i);
                    }
                }
            }
        } while (num != 0);
        System.out.println("Programa terminado.");
        sc.close();
    }

    // 4️⃣ Mostrar 10 números pares entre 20–30 o 40–50
    public static void mostrarNumerosParesAleatorios() {
        Random rand = new Random();
        int contador = 0;

        System.out.println("10 números pares aleatorios entre 20–30 o 40–50:");
        while (contador < 10) {
            int num = rand.nextInt(20, 51);
            if ((num >= 20 && num <= 30 || num >= 40 && num <= 50) && num % 2 == 0) {
                System.out.println(num);
                contador++;
            }
        }
    }

    // 5️⃣ Suma de múltiplos de 5 y media de impares
    public static void calcularSumaMultiplos5YMediaImpares() {
        Random rand = new Random();
        int[] numeros = new int[10];
        int sumaMultiplos5 = 0;
        int sumaImpares = 0;
        int contadorImpares = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(101);
        }

        System.out.println("Números generados:");
        for (int num : numeros) {
            System.out.print(num + " ");
            if (num % 5 == 0) sumaMultiplos5 += num;
            if (num % 2 != 0) {
                sumaImpares += num;
                contadorImpares++;
            }
        }
        System.out.println("\nSuma de múltiplos de 5 = " + sumaMultiplos5);
        if (contadorImpares > 0)
            System.out.println("Media de impares = " + (double) sumaImpares / contadorImpares);
        else
            System.out.println("No hay impares.");
    }
}
