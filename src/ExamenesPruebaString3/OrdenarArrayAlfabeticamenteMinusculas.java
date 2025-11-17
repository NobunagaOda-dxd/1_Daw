package ExamenesPruebaString3;


public class OrdenarArrayAlfabeticamenteMinusculas {

		
		public static void main(String[] args) {
			
			String palabras[]  = new String[] {"pera","manzana","uva","naranja","kiwi"};
			
			mostrarArray(palabras);
			OrdenarAlfabeticamente(palabras);
			mostrarArrayO(palabras);


		}
		
		
		public static void mostrarArray(String palabras[]) {
			System.out.println("Array sin ordenar");
			for (int i = 0; i < palabras.length; i++) {
				System.out.print(palabras[i] + " ");
			}
			System.out.println();
		}
		
		
		public static void OrdenarAlfabeticamente (String palabras[]) {
			for (int i = 0; i < palabras.length; i++) {
				for (int j = i + 1; j < palabras.length; j++) {
					 if (palabras[i].compareToIgnoreCase(palabras[j]) > 0) {
			              String aux = palabras[i];
			              palabras[i] = palabras[j];
			              palabras[j] = aux;
			          }
				}
			}
		}
		
		
		public static void mostrarArrayO(String palabras[]) {
			System.out.println("Array ordenada");
			for (int i = 0; i < palabras.length; i++) {
				System.out.print(palabras[i] + " ");
			}
		}

	}
