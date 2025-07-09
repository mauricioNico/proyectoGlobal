package ejemploInterfaces;

public class Circulo implements Repo {
private double radio;
	public double getRadio() {
	return radio;
}
public void setRadio(double radio) {
	this.radio = radio;
}
	@Override
	public double calcularArea() {
		// TODO Auto-generated method stub
	return PI*this.radio*this.radio;
	}

}
