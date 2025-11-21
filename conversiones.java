package Repositorio;

import java.util.Scanner; 

public class conversiones {
	
	public static void main(String[] args) {
		
		double numero;
		int entero;
		float flotante;
		char caracter;
		short corto;
		long largo;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dame el número double: ");
		numero = sc.nextDouble();
		
		System.out.println ("   Conversion:   ");
		
		entero = (int) numero;
		flotante = (float) numero;
		caracter = (char) numero;
		corto = (short) numero;
		largo = (long) numero;
		
		System.out.println ("\n");
		System.out.println ("int = " + entero);
		System.out.println ("float = " + flotante);
		System.out.println ("char = " + caracter);
		System.out.println ("short = " + corto);
		System.out.println ("long = " + largo);
			
		sc.close();
		
	}

}
