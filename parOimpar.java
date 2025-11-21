package Repositorio;

import java.util.Scanner;

public class parOimpar {
	
public static void main(String [] args ) {
		
		Scanner sc = new Scanner(System.in);
		
		int par = 0;
		
		System.out.print("Ingrese cantidad de numeros a evaluar: ");
		int n = sc.nextInt();
		
		System.out.println ("Dame los "+ n +" números: ");
		int i = 0;
		
		while (i < n) {
		int num = sc.nextInt();
		
		if (num % 2==0)
			
		par+=1;
		i++;
		
		}
		
		System.out.printf("Números pares = %d, Números impares = %d\n",par, (n-
		par));
		
		sc.close();
		
	}
}
