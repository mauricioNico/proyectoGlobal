package abstractas;

public abstract class Vehiculo {
private Patente patente;

public Patente getPatente() {
	return patente;
}

public void setPatente(Patente patente) {
	this.patente = patente;
}

public abstract void encender();

}
