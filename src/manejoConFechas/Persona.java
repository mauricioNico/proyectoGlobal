package manejoConFechas;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Persona {
    private String nombre;
    private int edad;
    private LocalDate fechaNacimiento;

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Persona p = new Persona();
        p.cargarDatos();
        System.out.println(p); // usa toString() automáticamente
    }

    public void cargarDatos() {
        System.out.print("Ingrese el nombre: ");
        this.nombre = teclado.nextLine();
      this.fechaNacimiento=obtenerFecha();
      this.edad = calcularEdad(this.fechaNacimiento); //mensaje que es un tipo de dato int
            }
    

	private LocalDate obtenerFecha() {
        System.out.print("Ingrese el año: ");
        int anio = teclado.nextInt();
        System.out.print("Ingrese el mes en número, ej: 1 para enero: ");
        int mes = teclado.nextInt();
        System.out.print("Ingrese el día: ");
        int dia = teclado.nextInt();

        return LocalDate.of(anio,mes,dia);
    }
	private int calcularEdad(LocalDate fechaNacimiento) {
		LocalDate fechaActual = LocalDate.now();
		Period periodo=Period.between(fechaNacimiento, fechaActual);
		return periodo.getYears();  
	}
	
    @Override
    public String toString() {
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = fechaNacimiento.format(formatter);
        return "Persona{" +
               "nombre='" + nombre + '\'' +
               ", edad=" + edad +
               ", fechaNacimiento=" + fechaFormateada +
               '}';
    }

  
}