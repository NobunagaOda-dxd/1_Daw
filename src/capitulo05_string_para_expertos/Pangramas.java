package capitulo05_string_para_expertos;

import java.util.Scanner;

public class Pangramas {



//6.- Pangramas. Crea un método que compruebe si una cadena de caracteres es un pangrama. 
//Un pangrama es una frase que contiene todas las letras del alfabeto al menos una vez.	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.print("Introduce una palabra = ");
		str = sc.nextLine();
		
		String str1 = CambioDeMayusculasAMinusculas(str);
		
		pangrama(str1);
		CambioDeMayusculasAMinusculas(str);
		
		if (pangrama(str1)) {
			System.out.println("Tu frase es un pangrama");
		} else {
			System.out.println("Tu frase no es un pangrama");
		}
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
	
	
	public static boolean pangrama(String str1) {
		boolean tieneA=false, tieneB=false, tieneC=false, tieneD=false, tieneE=false, tieneF=false, tieneG=false, tieneH=false, tieneI=false, tieneJ=false;
		boolean tieneK=false, tieneL=false, tieneM=false, tieneN=false, tieneO=false, tieneP=false, tieneQ=false, tieneR=false, tieneS=false, tieneT=false;
		boolean tieneU=false, tieneV=false, tieneW=false, tieneX=false, tieneY=false, tieneZ=false;
		
		for (int i = 0; i < str1.length(); i++) {
			char c = str1.charAt(i);
			
			if (c == 'a') tieneA = true;
			if (c == 'b') tieneB = true;
			if (c == 'c') tieneC = true;
			if (c == 'd') tieneD = true;
			if (c == 'e') tieneE = true;
			if (c == 'f') tieneF = true;
			if (c == 'g') tieneG = true;
			if (c == 'h') tieneH = true;
			if (c == 'i') tieneI = true;
			if (c == 'j') tieneJ = true;
			if (c == 'k') tieneK = true;
			if (c == 'l') tieneL = true;
			if (c == 'm') tieneM = true;
			if (c == 'n') tieneN = true;
			if (c == 'o') tieneO = true;
			if (c == 'p') tieneP = true;
			if (c == 'q') tieneQ = true;
			if (c == 'r') tieneR = true;
			if (c == 's') tieneS = true;
			if (c == 't') tieneT = true;
			if (c == 'u') tieneU = true;
			if (c == 'v') tieneV = true;
			if (c == 'w') tieneW = true;
			if (c == 'x') tieneX = true;
			if (c == 'y') tieneY = true;
			if (c == 'z') tieneZ = true;
		}
		
		if (tieneA && tieneB && tieneC && tieneD && tieneE && tieneF && tieneG && tieneH && tieneI && tieneJ &&
			tieneK && tieneL && tieneM && tieneN && tieneO && tieneP && tieneQ && tieneR && tieneS && tieneT &&
			tieneU && tieneV && tieneW && tieneX && tieneY && tieneZ) {
			
			return true;
		} else {
			return false;
		}
	}
}