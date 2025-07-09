package enumerados;

public enum Constantes {
	
BAJO("<6"), MEDIO("6 - 9"), ALTO(">9");
	private String categoria;
Constantes(String categoria) {
	this.setCategoria(categoria);
}
public String getCategoria() {
	return categoria;
}
public void setCategoria(String categoria) {
	this.categoria = categoria;
}
}
