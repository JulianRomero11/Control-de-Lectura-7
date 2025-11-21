package Repositorio;

import java.util.Scanner; 

public class expresion_algoritmica {
	
	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("   Expresion Matematica    ");
		 System.out.println("\n");
		 System.out.println("                   (b mod 5) + 8 ");
		 System.out.println(" 4 (mod a) - 3 * (-----------------) ");
		 System.out.println("                   (c + b) mod 5");
		 System.out.println("\n");
		 
		 System.out.print("  Asignacion de valores para cada letra  ");
		 System.out.println("\n");
		 
		 System.out.println("Ingrese el valor para a: ");
		 double a = sc.nextDouble();
		 System.out.println("Ingrese el valor para b: ");
		 double b = sc.nextDouble();
		 System.out.println("Ingrese el valor para c: ");
		 double c = sc.nextDouble();
		 System.out.println("\n");
		 
		 System.out.print("   Expresion Algoritmica   ");
		 System.out.println("\n");
		 System.out.println("  (4 % a - 3 * ((b % 5 + 8) / (c + b % 5))) / (a * c);  ");
		 System.out.println("\n");
		 
		 System.out.print("   Resultado   ");
		 System.out.println("\n");
		 
		 double resultado = (4 % a - 3 * ((b % 5 + 8) / (c + b % 5))) / (a * c);
		 
		 System.out.println("El resultado es: " + resultado);	 
		 
		 sc.close();
		
	}

}
