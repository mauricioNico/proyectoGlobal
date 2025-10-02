package genericosYWrappers;

public class Envoltorios {

	public static void main(String[] args) {
Integer numero=42;
//número se transforma en cadena haciendo uso de su método de instancia toString()
String valor=numero.toString();
System.out.println(valor+numero);
String numero2="8900";
//cadena se transforma en número haciendo uso de la clase envoltorio (método static)
numero=Integer.parseInt(numero2);
System.out.println(numero/2);
String numeroAConvertir="564";
if(esNumero(numeroAConvertir)) {
Integer numero3=Integer.valueOf(numeroAConvertir);
System.out.println("Conversión exitosa: "+numero3);
}
else
	System.out.println("No se puede transformar en un número entero");
	}
	public static boolean esNumero(String str) {
	    try {
	        Integer.parseInt(str);
	        return true;
	    } catch (NumberFormatException e) {
	        return false;
	    }
	}
}
