package aplicacion;

import java.util.Scanner;

import enumerados.Constantes;
import enumerados.Patentes;

public class ManejoEnumeradosEjemplo {

	public static void main(String[] args) {
		try(Scanner ingreso=new Scanner(System.in)){
		System.out.println("Escala: ");
		//System.out.println(Constantes.ALTO+" - "+Constantes.MEDIO+" - "+Constantes.BAJO+":");
		for(Constantes nivel:Constantes.values()) {
			System.out.println(nivel);
		}
		System.out.print("Ingresa tu nivel: ");
		String nivel=ingreso.nextLine();
		Constantes n = null;
		if(nivel.equalsIgnoreCase(String.valueOf(Constantes.ALTO))) {
			n=Constantes.ALTO;
			System.out.println("Tu nivel es "+n.getCategoria());
		}
		else if(nivel.equalsIgnoreCase(String.valueOf(Constantes.MEDIO))) {
			n=Constantes.MEDIO;
			System.out.println("Tu nivel es "+n.getCategoria());
		}
		else if(nivel.equalsIgnoreCase(String.valueOf(Constantes.BAJO))) {
			n=Constantes.BAJO;
			System.out.println("Tu nivel es "+n.getCategoria());
		}
		else
			System.out.println("Ingreso no valuado");
	
		System.out.print("Ingresa las dos primeras letras de la patente: ");
		String pat=ingreso.nextLine();
		Patentes p=null;
		switch(pat) {
		case "AB":
		case "ab":	
			p=Patentes.AB;
	System.out.print(p.getNumero()+p.getLetras());
		break;
		case "AF":
		case "af":	
			p=Patentes.AF;
	System.out.print(p.getNumero()+p.getLetras());
		break;
		default:
			System.out.print("Patente no encontrada...");
		}}}
}
