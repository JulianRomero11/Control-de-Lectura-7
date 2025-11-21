package Repositorio;

import java.util.Scanner;

public class factorial {
	
	public static void main(String [] args ) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print ("Valor de n: ");
		int n = sc.nextInt();
		
		int fac = 1;
		
		for (int x = 1; x <= n; x++)
			
		fac = fac * x;
		
		System.out.printf ("El factorial de %d es = %d \n", n, fac);
		
		sc.close();
	
	}

}