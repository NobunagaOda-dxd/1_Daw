package capitulo05_string_para_expertos;

import java.util.Scanner;

public class CifradoCesar {
	
//	2.- Cifrado César. Crea un método que tome una cadena y un número como argumentos, y aplique el cifrado César a la cadena. 
//	El cifrado César consiste en mover cada letra en el alfabeto por un número fijo. 
//	Por ejemplo, con un desplazamiento de 3, "hola" se convierte en "krod".
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		
		cifrarCodigoCesar(str);
		
		String arreglada = cifrarCodigoCesar(str);
		
		System.out.print("Tu codificacion en cesar es =  " + arreglada);
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	
	public static String cifrarCodigoCesar(String str) {
		String resultado = "";
		
		for (int i = 0; i < str.length(); i++) {
			
			 if (str.charAt(i) != ' ') {
				 int codigo = (int)  str.charAt(i) + 3;
				char codigoLetra = (char) codigo;
				 resultado = (String) resultado + codigoLetra;
			} 
		}
		 return resultado;

	}
}	
