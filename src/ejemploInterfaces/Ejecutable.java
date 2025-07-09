package ejemploInterfaces;

public class Ejecutable {

	public static void main(String[] args) {
		Cuadrado c=new Cuadrado();
		 c.setLado(12);
		   System.out.println(c.calcularArea()+"m2");
	}

}
