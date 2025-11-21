package Repositorio;

import java.util.Scanner; 

public class potencia {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Ingrese un numero:");
		double num1 = sc.nextDouble();
		
		System.out.print("Ingrese otro numero:");
		double num2 = sc.nextDouble();
		
		System.out.println("\n");
		System.out.println("El resultado de "+ num1 + " elevado " + num2 + " es: "); 
		System.out.println(Math.pow (num1, num2));
		
		sc.close();
		
	}

}
