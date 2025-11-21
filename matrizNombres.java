package Repositorio;

public class matrizNombres {
	
	public static void main(String[] args) {
		
		String[][] nombres = {
				
		{"|Julian", "Jimena|"},{"|Carlos", "Sandra|"}
		
		};
		
		System.out.println("Matriz de nombres:");
		System.out.println("\n");
		System.out.println(nombres[0][0] + " " + nombres[0][1]);
		System.out.println(nombres[1][0] + " " + nombres[1][1]);

	}
}