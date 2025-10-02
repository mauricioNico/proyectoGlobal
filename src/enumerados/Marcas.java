package enumerados;

public enum Marcas {
NISSAN(40000000), FORD(20000000), CHEVROLET(25000000), AUDI(50000000);
Marcas(double precio) {
	this.precio=precio;
}

public double getPrecio() {
	return precio;
}

private double precio;
}
