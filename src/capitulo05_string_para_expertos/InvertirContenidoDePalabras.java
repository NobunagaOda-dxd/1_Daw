package capitulo05_string_para_expertos;

import java.util.Scanner;

public class InvertirContenidoDePalabras {

//	5.- Invertir contenido de palabras. Crea un método que tome una cadena y devuelva una nueva cadena donde las palabras están invertidas. 
//	Por ejemplo, "Hola Mundo" se convierte en "aloH odnuM".
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		String str1 = CambioDeMayusculasAMinusculas(str);
		
		CambioDeMayusculasAMinusculas(str);
	        
        String palabraMasGrande = invertirPalabras(str1);
	        
        System.out.println("Tu palabra más grande es = " + palabraMasGrande);
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	
	public static String CambioDeMayusculasAMinusculas(String str) {
		char [] cuenta =  str.toCharArray();
		
		for (int i = 0; i < cuenta.length; i++) {
			char c = cuenta[i];
			if (c >= 65 && c <= 90 ) {
				cuenta[i] = (char) (c + 32);
			}
		}
		
		return new String(cuenta);
	}	

	
	 public static String invertirPalabras(String str1) {
	        String palabraActual = "";
	        String invertida1= "";
	        String invertida = "";
	        
	        for (int i = str1.length()-1; i >= 0; i--) {
	            char c = str1.charAt(i);
	            
	            if (c != ' ') { 
	                palabraActual += c;
	            }
	            else if (c == ' ') {
	            	invertida += palabraActual;
					palabraActual = " ";
				}
	            
	        }   
	        
	        return invertida;
	    }
	}
