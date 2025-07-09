package enumerados;

public enum Colores {
	NEGRO("000000", "0,0,0"), AZUL("0000FF", "0,0,255"), 
	MARRON("4E3B31", "78,59,49"), GRIS("808080", "128,128,128"),
	VERDE("008000", "0,128,0"), NARANJA("FF6600", "255,102,0"), 
	ROSA("FFC0CB", "255,192,203"), PURPURA("800080", "128,0,128"), 
	ROJO("FF0000", "255,0,0"), BLANCO("FFFFFF", "255,255,255"),
	AMARILLO("FFFF00", "255,255,0");
	Colores(String rgb, String hexadecimal) {
		this.setHexadecimal(hexadecimal);
		this.setRgb(rgb);
	}

	public String getHexadecimal() {
		return hexadecimal;
	}

	public void setHexadecimal(String hexadecimal) {
		this.hexadecimal = hexadecimal;
	}

	public String getRgb() {
		return rgb;
	}

	public void setRgb(String rgb) {
		this.rgb = rgb;
	}

	private String rgb,hexadecimal;
}

