package capitulo05_bloque10_profesionalesdearrays;

import java.util.Random;

public class RecibeArrayTransformaEnString {
	
//	1.- Un método llamado "stringFromArray", que reciba un array de números enteros y devuelva una cadena de caracteres. 
//	El método debe recorrer el array, de la misma forma en la que harías para mostrarlo en consola, pero en lugar de imprimir 
//	en consola debes construir un objeto StringBuffer. Finalmente debes devolver el String proveniente del StringBuffer e imprimirlo en el método "main".

	public static void main(String[] args) {

		int array[] = new int[5];
		
		InizializaArray(array);
		String str = ContruyeStringBuffer(array);
		System.out.println(str +" ");
		
	}
	
	public static void InizializaArray(int array[]) {
		Random rand = new Random();
		
		for (int i = 0; i < array.length; i++) {
			array[i] = rand.nextInt(0,101);
		}
	}
	
	/**
	 * 
	 * @param array
	 * @return
	 */
	
	public static String ContruyeStringBuffer(int array[]) {
		StringBuffer str = new StringBuffer();
		String str1;
		for (int i = 0; i < array.length; i++) {
			str.append(array[i]); 
		} 
		
		str1 = str.toString();
		
		return str1;
		
	}

}
