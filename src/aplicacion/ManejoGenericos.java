package aplicacion;
import java.time.LocalDate;

import genericosYWrappers.TiposGenericos;
public class ManejoGenericos {

	public static void main(String[] args) {
TiposGenericos<Integer,Integer> clase1=new TiposGenericos<Integer,Integer>(221,4082178);
TiposGenericos<String,Integer>clase2=new TiposGenericos<>();
TiposGenericos<LocalDate,String>clase3=new TiposGenericos<>();
clase1.setCodigo(221);
clase1.setNumero(4082238);
clase2.setCodigo("Diagonal 74 NRO ");
clase2.setNumero(467);
clase3.setCodigo(LocalDate.now());
clase3.setNumero("Roberto");
System.out.println(clase3.toString());
	}

}
