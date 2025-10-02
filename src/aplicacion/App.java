package aplicacion;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
import java.time.YearMonth; // Necesitamos esta importación para validar el día en el mes
import entidades.Administrativo;
import entidades.Alumno;
import entidades.Director;
import entidades.Dni;
import entidades.Persona;
import entidades.Profesor;
import estructuras.*;
// import estructuras.Secuencia; // Comentado porque no se encuentra la clase Secuencia

/**
 * Esta clase es la ejecutable y permite cargar usuarios en una lista
 * @author Universitas
 */
public class App {

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) { 
            Persona[] personas;

            int cantidad = 0;
            while (true) {
                try {
                    System.out.print("Ingresar la cantidad de personas a cargar: ");
                    cantidad = Integer.parseInt(teclado.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
           
                }
            }
            personas = new Persona[cantidad];

            for (int pos = 0; pos < personas.length; pos++) {
                int tipoPersona = 0;
                while (true) {
                    System.out.println("Ingreso tipo de Persona:");
                    System.out.println("1 - Alumno.");
                    System.out.println("2 - Director.");
                    System.out.println("3 - Profesor.");
                    System.out.println("4 - Administrativo.");
                    System.out.println();

                    String numeroAux = teclado.nextLine();
                    if (numeroAux.equals("1") || numeroAux.equals("2") || numeroAux.equals("3") || numeroAux.equals("4")) {
                        tipoPersona = Integer.parseInt(numeroAux);
                        break;
                    } else {
                        System.out.println("Opción inválida. Intente nuevamente.");
                    }
                }

                System.out.println("Cargando la persona: \"" + (pos + 1) + "\"");

                System.out.print("Ingresá el nombre: ");
                String nombre = teclado.nextLine();

                System.out.print("Ingresá el apellido: ");
                String apellido = teclado.nextLine();

                String tipoDoc = "";
                int codTipoDocumento = 0;
                while (true) {
                    System.out.print("Ingresa el tipo de documento (1-DNI, 2-LC, 3-LE): ");
                    try {
                        tipoDoc = teclado.nextLine();
                        if (tipoDoc.equals("1") || tipoDoc.equals("2") || tipoDoc.equals("3")) {
                            codTipoDocumento = Integer.parseInt(tipoDoc);
                            break;
                        } else {
                            System.out.println("Opción inválida, intente nuevamente.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                    }
                }
                switch (codTipoDocumento) {
                    case 1:
                        tipoDoc = "DNI";
                        break;
                    case 2:
                        tipoDoc = "LC";
                        break;
                    case 3:
                        tipoDoc = "LE";
                        break;
                }

                int dniNumero = 0;
                while (true) {
                    try {
                        System.out.print("Ingresar el número de documento: ");
                        dniNumero = Integer.parseInt(teclado.nextLine());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                    }
                }

                System.out.println("Ingrese la Fecha de Nacimiento de la Persona [" + (pos + 1) + "]: ");
                LocalDate fechaNacimiento = obtenerFecha(teclado);

                int edad = calcularEdad(fechaNacimiento);

                Persona p = null;
                switch (tipoPersona) {

                    case 1: // alumno
                        int cantidadCursos = 0;
                        while (true) {
                            try {
                                System.out.print("Ingrese la cantidad de cursos de la Persona [" + (pos + 1) + "]: ");
                                cantidadCursos = Integer.parseInt(teclado.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                            }
                        }
                        String[] cursos = agregarCursos(cantidadCursos, teclado);
                        p = new Alumno(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, cursos);
                        break;

                    case 2: // Director
                        System.out.println("Ingrese la Fecha de inicio del Cargo de la Persona [" + (pos + 1) + "]: ");
                        LocalDate fechaCargoDirector = obtenerFecha(teclado);

                        System.out.print("Ingrese la Carrera encargada de la Persona [" + (pos + 1) + "]: ");
                        String carrera = teclado.nextLine();

                        float sueldoDir = 0f;
                        while (true) {
                            try {
                                System.out.print("Ingrese el Sueldo de la Persona [" + (pos + 1) + "]: ");
                                sueldoDir = Float.parseFloat(teclado.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                            }
                        }

                        p = new Director(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, fechaCargoDirector, sueldoDir, carrera);
                        break;

                    case 3: // Profesor
                        System.out.println("Ingrese la Fecha de inicio del Cargo de la Persona [" + (pos + 1) + "]: ");
                        LocalDate fechaCargoProf = obtenerFecha(teclado);

                        float sueldoProf = 0f;
                        while (true) {
                            try {
                                System.out.print("Ingrese el Sueldo de la Persona [" + (pos + 1) + "]: ");
                                sueldoProf = Float.parseFloat(teclado.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                            }
                        }

                        int cantidadCursosProf = 0;
                        while (true) {
                            try {
                                System.out.print("Ingrese la cantidad de cursos de la Persona [" + (pos + 1) + "]: ");
                                cantidadCursosProf = Integer.parseInt(teclado.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                            }
                        }
                        String[] cursosProf = agregarCursos(cantidadCursosProf, teclado);
                        p = new Profesor(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, fechaCargoProf, sueldoProf, cursosProf);
                        break;

                    case 4: // Administrativo
                        System.out.println("Ingrese la Fecha de inicio del Cargo de la Persona [" + (pos + 1) + "]: ");
                        LocalDate fechaCargoAdmin = obtenerFecha(teclado);

                        float sueldoAdmin = 0f;
                        while (true) {
                            try {
                                System.out.print("Ingrese el Sueldo de la Persona [" + (pos + 1) + "]: ");
                                sueldoAdmin = Float.parseFloat(teclado.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
                            }
                        }

                        p = new Administrativo(nombre, apellido, new Dni(tipoDoc, dniNumero), edad, fechaCargoAdmin, sueldoAdmin);
                        break;
                }
                personas[pos] = p;
            }

     /*       for (Persona persona : personas) {
                System.out.println(persona);
                System.out.println(persona.mostrarTipoPersona());
            } */
//Repaso de como ordenar... como ordenaría por otra cosa?
//se crea una rutina para transformar una secuencia en Array y ordenarla por apellido            

Secuencia<Persona> secuencia = new Secuencia<>();
for (entidades.Persona p : personas) secuencia.agregar(p);
secuencia.mostrar();
/*Persona[] arrSeq = copiarAArray(secuencia);
ordenarBurbujaPorApellido(arrSeq);
secuencia.mostrar();*/

    /*
     * Introducir las personas en una cola:
     * Introducir las personas en una pila:
     * Introducir personas en una lista
     */
Cola<Persona> colaPersonas = new Cola<>();
for (Persona p : personas) colaPersonas.enqueue(p);
System.out.println("---- Personas en la Cola ----");
colaPersonas.mostrar();         
  
Pila<Persona> pilaPersonas = new Pila<>();
for (Persona p : personas) pilaPersonas.push(p);
System.out.println("---- Personas en la Pila ----");    
pilaPersonas.mostrar();

ListaSimple<Persona> listaPersonas = new ListaSimple<>();
for (Persona p : personas) listaPersonas.insertarAlFinal(p);
System.out.println("---- Personas en la Lista Simple ----");    
listaPersonas.mostrar();

    //  ordenarBurbujaPorApellido(personas);
    ordenarBurbujaPorEdad(personas);
System.out.println("--- Lista Ordenada por edad ---");
  for (Persona persona : personas) {
                System.out.println(persona);
                System.out.println(persona.mostrarTipoPersona());
            }
        }



    }

    /**
     * 
     */
         // Método para copiar una Secuencia<Persona> a un array de Persona
                    private static Persona[] copiarAArray(Secuencia<Persona> secuencia) {
                        Persona[] array = new Persona[secuencia.size()];
                        for (int i = 0; i < secuencia.size(); i++) {
                            array[i] = secuencia.obtener(i);
                        }
                        return array;
                    }


private static void ordenarBurbujaPorApellido(Persona[] personas) {
    int n = personas.length;
    boolean huboIntercambio;
    do {
        huboIntercambio = false;
        for (int i = 0; i < n - 1; i++) {
            String a1 = personas[i].getApellido();
            String a2 = personas[i+1].getApellido();
            if (a1.compareToIgnoreCase(a2) > 0) {
                entidades.Persona aux = personas[i];
                personas[i] = personas[i+1];
                personas[i+1] = aux;
                huboIntercambio = true;
            }
        }
        n--; // el mayor "flota" al final en cada pasada
    } while (huboIntercambio);
}

private static void ordenarBurbujaPorEdad(Persona[] personas) {
    int n = personas.length;
    boolean huboIntercambio;
    do {
        huboIntercambio = false;
        for (int i = 0; i < n - 1; i++) {
            int a1 = personas[i].getEdad();
            int a2 = personas[i+1].getEdad();
            if (a1 > a2) {
                entidades.Persona aux = personas[i];
                personas[i] = personas[i+1];
                personas[i+1] = aux;
                huboIntercambio = true;
            }
        }
        n--; // el mayor "flota" al final en cada pasada
    } while (huboIntercambio);
}




    /*

    ### Método `obtenerFecha` con Validaciones Mejoradas

    */
    private static LocalDate obtenerFecha(Scanner teclado) {
        int anio, mes, dia;
        int anioActual = LocalDate.now().getYear(); // Obtenemos el año actual

        while (true) {
            try {
                System.out.print("Ingrese el año (1900-" + anioActual + "): "); // Mensaje actualizado
                anio = Integer.parseInt(teclado.nextLine());
                if (anio < 1900 || anio > anioActual) { // Validación con el año actual
                    System.out.println("Año inválido. Debe estar entre 1900 y " + anioActual + ".");
                    continue;
                }

                System.out.print("Ingrese el mes en número (1-12, ej: 1 para enero): ");
                mes = Integer.parseInt(teclado.nextLine());
                if (mes < 1 || mes > 12) {
                    System.out.println("Mes inválido. Debe estar entre 1 y 12.");
                    continue;
                }

                YearMonth yearMonthObject = YearMonth.of(anio, mes);
                int diasEnMes = yearMonthObject.lengthOfMonth();

                System.out.print("Ingrese el día: ");
                dia = Integer.parseInt(teclado.nextLine());
                if (dia < 1 || dia > diasEnMes) {
                    System.out.println("Día inválido para el mes y año seleccionados. El día debe estar entre 1 y " + diasEnMes + ".");
                    continue;
                }

                return LocalDate.of(anio, mes, dia);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número válido...");
            } catch (Exception e) {
                System.out.println("Fecha inválida. Por favor, ingrese los datos correctamente.");
            }
        }
    }
   /*

    ---

    ### Métodos Auxiliares

   */
    // Método para calcular edad
    private static int calcularEdad(LocalDate fechaNacimiento) {
        LocalDate fechaActual = LocalDate.now();
        Period periodo = Period.between(fechaNacimiento, fechaActual);
        return periodo.getYears();
    }

    // Método para agregar cursos
    private static String[] agregarCursos(int cantidad, Scanner teclado) {
        String[] cursos = new String[cantidad];
        for (int i = 0; i < cursos.length; i++) {
            System.out.print("Ingrese el curso [" + (i + 1) + "]: ");
            cursos[i] = teclado.nextLine();
        }
        return cursos;
    }
}