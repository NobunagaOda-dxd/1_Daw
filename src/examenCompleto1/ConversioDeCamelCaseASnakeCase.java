package examenCompleto1;

public class ConversioDeCamelCaseASnakeCase {
//	2. (2 puntos - Dificultad Media) Conversión de CamelCase a SnakeCase (Strings)
//	Ejercicio recuperado del examen del 21/11/2024.
//	Dada una cadena de caracteres en formato camelCase (donde las palabras se unen sin espacios y cada nueva palabra empieza con mayúscula, excepto la primera), implementa un método que la transforme a snake_case (palabras separadas por guiones bajos y todo en minúscula).
//	Ejemplo: Si el método recibe "estoEsUnEjemplo", debe devolver "esto_es_un_ejemplo".
//	Debes recorrer la cadena carácter a carácter utilizando bucles y detectar las mayúsculas para insertar el guion bajo correspondiente.
	
	public static void main(String[] args) {

		String str = "estoEsUnEjemplo";
		char array[] = str.toCharArray();
		String Snake;
		
		System.out.print(str);
		
		Snake = convertirDeCamelASnake(array);
		System.out.println();
		System.out.println(Snake);
		
	}

	public static String convertirDeCamelASnake(char array[]) {
		String snake = "";
		
		for (int i = 0; i < array.length; i++) {
			char c = array[i];
			if (c >= 65 && c <= 90) {
				snake += (char)'_';
				snake += (char) (c + 32);	
			}else {
				snake += c;
			}
		}
		return snake;
	}
	
	
}
