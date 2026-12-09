package s052_Singleton;

import java.util.Scanner;

public class GestorPartidas {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Indique su nombre:");
		String name=sc.nextLine();
		
		Partida j1=Partida.getInstancia();
		Partida j2=Partida.getInstancia();
		
		j1.setNombre(name);
		j1.MostrarInfo();
		j2.MostrarInfo();
		j2.AumentarNivel(name);
		j1.MostrarInfo();
		j2.MostrarInfo();
		
		sc.close();
	}

}
