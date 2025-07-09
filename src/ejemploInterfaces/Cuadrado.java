package ejemploInterfaces;

public class Cuadrado implements Repo {
private double lado;




public double getLado() {
	return lado;
}

public void setLado(double lado) {
	this.lado = lado;
}

@Override
public double calcularArea() {
	// TODO Auto-generated method stub
	System.out.println("Color del cuadrado: "+colorCuadrado);
	return this.lado*this.lado;
}
}
