package enumerados;

public enum Patentes {
AB(710,"BX"),AF(911,"JO");
	Patentes(int i, String string) {
		this.setLetras(string);
		this.setNumero(i);
}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public String getLetras() {
		return letras;
	}
	public void setLetras(String letras) {
		this.letras = letras;
	}
	private int numero;
	private String letras;
}
