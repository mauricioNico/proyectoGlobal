package aplicacion;

import enumerados.Colores;

public class ManejoColores {
	 public static void main (String[] args) {
	   System.out.println("Colores: " );
	System.out.println(Colores.AZUL+"-"+Colores.BLANCO+"-"+Colores.AMARILLO+"-");
	for(Colores c: Colores.values()) {
		System.out.println(c+"-"+c.getHexadecimal()+"-"+c.getRgb());
	}
	Colores c=Colores.VERDE;
	System.out.println(c.ordinal()+1+"° lugar");
	switch(c) {
	case ROJO:
	case AZUL:
	case AMARILLO:System.out.println("Color primario");
	break;
	default:
		break;
	
	}
	
	
	}
}