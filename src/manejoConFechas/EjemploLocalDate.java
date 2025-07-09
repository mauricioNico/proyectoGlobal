package manejoConFechas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EjemploLocalDate {
    public static void main(String[] args) {
        // Obtener la fecha actual
    	LocalDate fechaActual = LocalDate.now(); //paso de mensaje
    	//System.out.println(fechaActual);
       // Formatear la fecha como una cadena
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = fechaActual.format(formato);
       // Imprimir la fecha formateada
        System.out.println("Fecha actual: " + fechaFormateada);
      // Sumar días a la fecha actual
        LocalDate fechaSumaDias = fechaActual.plusDays(20);
        fechaFormateada = fechaSumaDias.format(formato);
        System.out.println("Fecha después de sumar 20 días: " + fechaFormateada);
        // Restar años
        LocalDate fechaRestaAños = fechaActual.minusYears(5);
        fechaFormateada = fechaRestaAños.format(formato);
        System.out.println("Fecha después de restar 5 años: " + fechaFormateada);
        // Sumar semanas a la fecha actual
        LocalDate fechaSumaWeeks = fechaActual.plusWeeks(3);
        fechaFormateada = fechaSumaWeeks.format(formato);
        System.out.println("Fecha después de sumar 3 semanas: " + fechaFormateada);
    }
}
