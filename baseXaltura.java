package Repositorio;

import java.util.Scanner; 

public class baseXaltura {
	
	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese valor de la base del rectangulo: ");
        double base = sc.nextDouble();
        
        System.out.print("Ingrese valor de la altura del rectangulo: ");
        double altura = sc.nextDouble();
        
        double area = base * altura;
        
        System.out.print("El area del rectangulo es: " + area);
        
        sc.close();

	}
}