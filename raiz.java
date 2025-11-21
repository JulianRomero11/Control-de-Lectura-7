package Repositorio;

import java.util.Scanner; 

public class raiz {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Ingrese un numero:");
		double num1 = sc.nextDouble();
		
		System.out.println("\n");
		System.out.println("La raiz cuadra de " + num1 + " es: "); 
		System.out.println(Math.sqrt (num1));
		
		sc.close();
		
	}

}
