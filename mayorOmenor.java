package Repositorio;

import java.util.Scanner;

public class mayorOmenor {
	
    public static void main(String[] args) {
        
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.print("Ingrese su edad:");
    	int edad = sc.nextInt();
    	

        if (edad >= 18) {
            System.out.println("Usted es mayor de edad");
        } else
        	System.out.print("Usted es menor de edad");
        
        sc.close();
        
        	
    }
}