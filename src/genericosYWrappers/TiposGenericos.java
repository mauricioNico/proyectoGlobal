package genericosYWrappers;

public class TiposGenericos<A, Z> {
/**
 * estos tipos son genéricos, estas variables pueden ser de cualquier tipo de dato
 * y esto se define en el main (en tiempo de ejecución)
 */
private A codigo; 
private Z numero;

public TiposGenericos() {
	
}
public TiposGenericos(A codigo, Z numero) {
	this.codigo = codigo;
	this.numero = numero;
}
public A getCodigo() {
	return codigo;
}
public void setCodigo(A codigo) {
	this.codigo = codigo;
}
public Z getNumero() {
	return numero;
}
public void setNumero(Z numero) {
	this.numero = numero;
}
@Override
public String toString() {
	return "TiposGenericos [codigo=" + codigo + ", numero=" + numero + "]";
}
}
