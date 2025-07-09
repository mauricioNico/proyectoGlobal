package teoriaAbsInt;

public class Main {

	public static void main(String[] args) {
		 // Creamos un alumno
        Alumno alumno = new Alumno("Juan Pérez", 20, "A12345", "Regular");
        alumno.mostrarInfo();

        // Tratamos a alumno como referencia del tipo de la interfaz
        Identificable ident = alumno;

        // Accedemos a métodos definidos en la interfaz
        System.out.println("Identificador: " + ident.obtenerIdentificador()); // nombre
        System.out.println("Tipo vía interfaz: " + ident.getTipo()); // tipo

        // Modificamos el atributo 'tipoDeAlumno' a través de la interfaz
        ident.setTipo("Especial");

        // Mostramos que el cambio afectó al objeto original
        System.out.println("Luego de cambiar el tipo:");
        System.out.println("Tipo en alumno: " + alumno.getTipo()); // ahora debería ser "Especial"

	}

}
