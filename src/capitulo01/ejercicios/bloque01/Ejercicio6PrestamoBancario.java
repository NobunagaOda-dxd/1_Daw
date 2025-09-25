package capitulo01.ejercicios.bloque01;

import java.util.Scanner;

public class Ejercicio6PrestamoBancario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			
			// TODO Auto-generated method stub
			
			/* 
			 * 6º.- Realiza un ejercicio en C para el cálculo de la cuota mensual de una hipóteca 
			 * (tema tan importante hoy día ;-)). La formula para la cuota mensual es:

	                                                                    N
	                                              Im * ( 1 + Im )
	Cuota Mensual = Capital * ---------------------
	                                                            N
	                                              ( 1 + Im )   -   1


	                                                        Interés Anual
	                                                          -------------
	                                                                12
	Donde: Im es el Interes mensual = ----------------
	                                                               100

	Interés Anual = Euribor + Diferencial (Ganancia del banco o caja)
	Capital = Cantidad de unidades monetarias de la hipoteca
	N = Número de plazos mensuales de la hipoteca.

	Se deben pedir al usuario los datos de Euribor (float), 
	Diferencial (float), Capital (float) y 
	Número de plazos mensuales para pagar la hipoteca (int). 
	A partir de esos datos se debe calcular 
	y mostrar al usuario el importe de la cuota mensual.
			 * 
			 * */
			
			
			Scanner sc = new Scanner (System.in);
			
			float Euribor ;
			float Diferen;
			float Capi;
			int hipo;
			double IA;
			double IM;
			double CM;
			
			System.out.println("Introduce euribor: ");
			Euribor = sc.nextFloat();
					
			System.out.println("Introduce Capital: ");
			Capi = sc.nextFloat();
			
			System.out.println("Introduce Diferencial: ");
			Diferen = sc.nextFloat();
			
			System.out.println("Introduce Número de plazos para pagar la hipoteca: ");
			hipo = sc.nextInt();
			
			IA = (Euribor + Diferen);
			IM = (IA)/12*100;
			CM = Capi*(IM*(Math.pow((1+IM),hipo)))/Math.pow(1+IM,hipo)-1;
			
			System.out.println("El Capital mensual es :" + CM) ;
			
		
	}

}
