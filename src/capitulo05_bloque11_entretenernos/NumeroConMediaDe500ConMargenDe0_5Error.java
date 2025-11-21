package capitulo05_bloque11_entretenernos;

import java.util.Random;

//3.- Realizar un programa que genere números aleatorios entre 1 y 1000 hasta que el valor medio de los números generados se aproxime a
//500 con un margen de error de 0,5.
//El programa deberá decir cuantos números aleatorios han sido generados cuando finalice.

public class NumeroConMediaDe500ConMargenDe0_5Error {
	public static void main(String[] args) {
		Random rand = new Random();
		float num;
		float total = 0;
		float media = 0;
		int contador = 0;
		do {
			num = rand.nextFloat(1 , 1000);
			total += num;
			contador++;
			media = total / contador;
		} while (!(media > 499.5 && media < 500.5));
		 
		System.out.println("Han hecho falta esta cantidad de numeros = " + contador);
		System.out.println("La media obtenida final = "+media);
	}
}
