package capitulo05_string_para_expertos;

import java.util.Scanner;

public class EncontrarLaPalabraMasLarga {

//	4.- Encontrar la palabra más larga. Crea un método que encuentre y devuelva la palabra más larga en una cadena.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		String str1 = CambioDeMayusculasAMinusculas(str);
		
		LaPalabraMasGrande(str1);
		CambioDeMayusculasAMinusculas(str);
	        
        String palabraMasGrande = LaPalabraMasGrande(str1);
	        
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

	
	 public static String LaPalabraMasGrande(String str1) {
	        String palabraActual = "";
	        String palabraMasGrande = "";
	        
	        for (int i = 0; i < str1.length(); i++) {
	            char c = str1.charAt(i);
	            
	            if (c != ' ') { 
	                palabraActual += c;
	            } else {
	            	
	                if (palabraActual.length() > palabraMasGrande.length()) {
	                    palabraMasGrande = palabraActual;
	                }
	                palabraActual = ""; 
	            }
	        }
	        
	        if (palabraActual.length() > palabraMasGrande.length()) {
	            palabraMasGrande = palabraActual;
	        }
	        
	        return palabraMasGrande;
	    }
	}
