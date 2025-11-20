package ExamenesPruebasString4;

public class LaSerieDeRafanacci {
	
//	c. (2,5 puntos) Serie de Rafanacci. Explicación: el ejercicio recuerda a la serie de Fibonacci, en la
//	que cada número era la suma de los dos anteriores, quedando 1 -> 1 -> 2 -> 3 -> 5 -> 8 -> 13....;
//	en la serie de Rafanacci cada número será la multiplicación de los dos anteriores, más la mitad
//	del número inmediatamente anterior, quedando 1 -> (0*1)+0,5 = 0,5 -> (1*0,5) + 0,25 = 0,75 ->
//	(0,5*0,75) + 0,365 = 0,74 ............... Crea una clase Java con un método “main” que introduzca
//	en un array los 10 primeros términos de la serie de Rafanacci
	
	public static void main(String[] args) {

		double divisor;
		double num = 0;
		double num2 = 1; 
		double total = 0;
		double array[] = new double[10];
		for (int i = 0; i < array.length; i++) {
					if (i == 0) {
						divisor = num2 / 2;
						total =  ((num * num2) + divisor);
						array[i] = total;
					}else if (i != 0) {
						divisor = total / 2;
						num = num2;
						num2 = total;
						total =  ((num * num2) + divisor);
						array[i] = total;
					}
		}
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
	}

}
