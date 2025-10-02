package aplicacion;
import enumerados.Marcas;

public class RepasoEnumerados {

	public static void main(String[] args) {
System.out.println(Marcas.CHEVROLET);
Marcas m=Marcas.CHEVROLET;
System.out.println(m.ordinal());
for(Marcas marcas:Marcas.values()) {
	System.out.println(marcas);
}
	System.out.println("Vehículo: "+Marcas.CHEVROLET+" precio: "+m.getPrecio());
	}

}
