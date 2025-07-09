package teoriaAbsInt;

public abstract class Persona implements Identificable {
	    protected String nombre;
	    protected int edad;

	    public Persona(String nombre, int edad) {
	        this.nombre = nombre;
	        this.edad = edad;
	    }

	    public String getNombre() {
	        return nombre;
	    }

	    public int getEdad() {
	        return edad;
	    }

	    // Método abstracto que deben implementar las subclasses
	    public abstract void mostrarInfo();

	    // Implementación del método de la interfaz
	    public String obtenerIdentificador() {
	        return "Nombre: " + nombre;
	    }
	}

