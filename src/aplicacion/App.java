package aplicacion;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
import entidades.Administrativo;
import entidades.Alumno;
import entidades.Director;
import entidades.Dni;
import entidades.Persona;
import entidades.Profesor;
/**
 * Esta clase es la ejecutable y permite cargar usuarios en una lista
 * @author Universitas
 * 
 */

public class App {private static Scanner teclado = new Scanner(System.in);
	public static void main(String[] args) {
		Persona[] personas; //declarando un array...
		String tipoDoc, numeroAux;
		int cantidad, codTipoDocumento, dniNumero, edad, cantidadCursos = 0;
		boolean evaluacionNumero;
		char caracter;
		Persona p = null;
		//aplicamos una rutina para verificar que se ingresen números únicamente para la cantidad de elementos:
		do {
			evaluacionNumero = true;
			System.out.print("Ingresar la cantidad de personas a cargar: ");
			numeroAux = teclado.next();
			teclado.nextLine();
			for (int i = 0; i < numeroAux.length(); i++) {
				caracter = numeroAux.charAt(i);
				if (!esNumero(caracter)) {
					evaluacionNumero = false;
					break;
				}
			}
		} while (!evaluacionNumero);
		cantidad = Integer.valueOf(numeroAux);
		personas = new Persona[cantidad];
		for (int pos = 0; pos < personas.length; pos++) {
			
			do {
			System.out.println("Ingreso tipo de Persona:");
			System.out.println("1 - Alumno.");
			System.out.println("2 - Director.");
			System.out.println("3 - Profesor.");
			System.out.println("4 - Administrativo.");
			System.out.println();
			numeroAux = teclado.next();
			}while(!numeroAux.equals("1") && !numeroAux.equals("2") && !numeroAux.equals("3") && !numeroAux.equals("4"));
			int tipoPersona=Integer.parseInt(numeroAux);
			teclado.nextLine();
			System.out.println("Cargando la persona: \"" + (pos + 1) + "\"");
			System.out.print("Ingresá el nombre: ");
			String nombre = teclado.nextLine();
			System.out.print("Ingresá el apellido: ");
			String apellido = teclado.nextLine();
			System.out.println("Ingresar el tipo de documento: ");

			do {
				System.out.print("1 - DNI, 2 - LC, 3 - LE: ");
				tipoDoc = teclado.next();
			} while (!tipoDoc.equals("1") && !tipoDoc.equals("2") && !tipoDoc.equals("3"));
			codTipoDocumento = Integer.valueOf(tipoDoc);
			switch (codTipoDocumento) {
			case 1:
				tipoDoc = "DNI";
				break;
			case 2:
				tipoDoc = "LC";
				break;
			case 3:
				tipoDoc = "LE";
			}
			do {
				evaluacionNumero = true;
				System.out.print("Ingresar el número de documento: ");
				numeroAux = teclado.next();
				for (int i = 0; i < numeroAux.length(); i++) {
					caracter = numeroAux.charAt(i);
					if (!esNumero(caracter)) {
						evaluacionNumero = false;
						break;
					}
				}
			} while (!evaluacionNumero);
			dniNumero = Integer.valueOf(numeroAux);
			System.out.println("Ingrese la Fecha de Nacimiento de la Persona [" + (pos + 1) + "]: ");
			LocalDate fechaNacimiento=obtenerFecha();
			edad=calcularEdad(fechaNacimiento);
			switch (tipoPersona) {
			
			case 1:// alumno
/*
 * Antes de llamar a nextInt() o nextFloat(), usar hasNextInt() / hasNextFloat() para verificar.
Si no hay número válido, pedirle al usuario que ingrese nuevamente esa información.
 * 
 */
				System.out.print("Ingrese la cantidad de cursos de la Persona [" + (pos + 1) + "]: ");
				while (!teclado.hasNextInt()) {
				    System.out.print("Entrada inválida. Por favor, ingrese un número válido...");
				    teclado.next(); // consume la entrada inválida
				}
				cantidadCursos = teclado.nextInt();
			           			        	
				
				

				p = new Alumno(nombre, apellido, new Dni(tipoDoc, dniNumero), edad,
						agregarCursos(cantidadCursos));
				
				break;
			case 2: //Director
				System.out.println("Ingrese la Fecha de inicio del Cargo de la Persona [" + (pos + 1) + "]: ");
				LocalDate fechaCargo = obtenerFecha();

				System.out.println("Ingrese la Carrera encargada de la Persona [" + (pos + 1) + "]: ");
				String carrera = teclado.next();

				System.out.print("Ingrese el Sueldo de la Persona [" + (pos + 1) + "]: ");
				float sueldo = teclado.nextFloat();

				p = new Director(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, fechaCargo,
						sueldo, carrera);
				break;

			case 3: //Profesor
				System.out.println("Ingrese la Fecha de inicio del Cargo de la Persona [" + (pos + 1) + "]: ");
				fechaCargo = obtenerFecha();

				System.out.print("Ingrese el Sueldo de la Persona [" + (pos + 1) + "]: ");
				sueldo = teclado.nextFloat();

				System.out.print("Ingrese la cantidad de cursos de la Persona [" + (pos + 1) + "]: ");
				cantidadCursos = teclado.nextInt();

				p = new Profesor(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, fechaCargo,
						sueldo, agregarCursos(cantidadCursos));
				break;

			case 4: //Administrativo
				System.out.println("Ingrese la Fecha de inicio del Cargo de la Persona [" + (pos + 1) + "]: ");
				fechaCargo = obtenerFecha();

				System.out.print("Ingrese el Sueldo de la Persona [" + (pos + 1) + "]: ");
				sueldo = teclado.nextFloat();

				p = new Administrativo(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, fechaCargo,
						sueldo);
				break;
			}		
			personas[pos]=p;
			
			
			
		
				}
		// mostramos el tipo de persona usando el foreach
				for (

				Persona persona : personas) {
					System.out.println(persona);
					System.out.println(persona.mostrarTipoPersona());
				}
			
teclado.close();
	}
/**
 * 
 * @param letra es un caracter a evaluar
 * @return true si el caracter es un número, false en caso contrario
 */
	
	
	
	public static boolean esNumero(char letra) {
		char[] numeros = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
		// si el caracter a evaluar esta dentro de los numeros retornamos que es numero.
		for (int j = 0; j < numeros.length; j++) {
			if (letra == numeros[j]) {
				return true;
			}
		}
		return false;
	}
	private static LocalDate obtenerFecha() {
        System.out.print("Ingrese el año: ");
        int anio = teclado.nextInt();
        System.out.print("Ingrese el mes en número, ej: 1 para enero: ");
        int mes = teclado.nextInt();
        System.out.print("Ingrese el día: ");
        int dia = teclado.nextInt();

        return LocalDate.of(anio,mes,dia);
    }
	private static int calcularEdad(LocalDate fechaNacimiento) {
		LocalDate fechaActual = LocalDate.now();
		Period periodo=Period.between(fechaNacimiento, fechaActual);
		return periodo.getYears();  
	}
	private static String[] agregarCursos(int cantidad) {
		String[] cursos = new String[cantidad];

		for (int i = 0; i < cursos.length; i++) {
			System.out.print("Ingrese el curso [" + (i + 1) + "] : ");
			cursos[i] = teclado.next();
		}
		return cursos;

	}
}
