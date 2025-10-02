package listas;

import java.util.ArrayList;

public class Principal {

	public static void main(String[] args) {
ArrayList<Auto> miAuto=new ArrayList<Auto>();
//devolver el tamaño actual de la colección:
System.out.println(miAuto.size());
//add agrega un elemento al ArrayList
miAuto.add(new Auto("Azul","Chevrolet"));
System.out.println(miAuto.size());
miAuto.add(new Auto("Rojo","Ford Ka"));
//invocación al método toString para devolver los elementos de la colección de objetos
System.out.println(miAuto);
try {//get obtiene el elemento de una posición determinada
	System.out.println(miAuto.get(1));
} catch (Exception e) {
	// TODO Auto-generated catch block
	System.out.println("Índice fuera de rango");
}
	Auto otroAuto=new Auto();
	miAuto.add(otroAuto);
	System.out.println(miAuto);
	//remove para eliminar el ULTIMO ELEMENTO
	miAuto.remove(miAuto.size()-1);  // tres elementos size 3 (0,1,2)
	System.out.println(miAuto);
	//cambiar un objeto de mi colección por otro:
	miAuto.set(1, new Auto("Gris grafito","Peugeot 207"));
	System.out.println("-------------------------");
	for(Auto a:miAuto) {
		System.out.println("Color: "+a.getColor()+" - Marca: "+a.getMarca());
	}
	
	}

}
