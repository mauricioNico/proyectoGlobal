package listas;
import java.util.ArrayList;

// Clase genérica que contiene un ArrayList del tipo E
public class EjemploGenerico {
    public static void main(String[] args) {
        // Crear una colección para Autos
        MiColeccion<Autos> coleccionAutos = new MiColeccion<>();
        coleccionAutos.agregar(new Autos("Nissan"));
        coleccionAutos.agregar(new Autos("Mazda"));

        // Crear una colección para Personas
        MiColeccion<Persona> coleccionPersonas = new MiColeccion<>();
        coleccionPersonas.agregar(new Persona("Ana"));
        coleccionPersonas.agregar(new Persona("Luis"));

        // Mostrar los autos
        System.out.println("Autos:");
        coleccionAutos.mostrar();

        // Mostrar las personas
        System.out.println("\nPersonas:");
        coleccionPersonas.mostrar();
    }
}


class Autos {
    String marca;

    public Autos(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Auto{marca='" + marca + "'}";
    }
}


class Persona {
    String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "'}";
    }
}

// Clase genérica MiColeccion
class MiColeccion<E> {
    private ArrayList<E> micole = new ArrayList<>();

    public void agregar(E elemento) {
        micole.add(elemento);
    }

    public void mostrar() {
        for (E elemento : micole) {
            System.out.println(elemento);
        }
    }
}