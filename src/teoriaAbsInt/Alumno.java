package teoriaAbsInt;

public class Alumno extends Persona{
	 private String matricula;
	    private String tipoDeAlumno; // atributo definido en la clase, pero accesible vía la interfaz

	    public Alumno(String nombre, int edad, String matricula, String tipoDeAlumno) {
	        super(nombre, edad);
	        this.matricula = matricula;
	        this.tipoDeAlumno = tipoDeAlumno;
	    }

	    public String getMatricula() {
	        return matricula;
	    }

	    @Override
	    public String getTipo() {
	        return tipoDeAlumno;
	    }

	    @Override
	    public void setTipo(String tipo) {
	        this.tipoDeAlumno = tipo;
	    }

	    @Override
	    public void mostrarInfo() {
	        System.out.println("Alumno: " + nombre + ", Edad: " + edad +
	            ", Matrícula: " + matricula + ", Tipo: " + getTipo());
	    }
	}

