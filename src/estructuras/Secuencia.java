package estructuras;

import java.util.ArrayList;
import java.util.List;

/**
 * Secuencia genérica basada en lista dinámica (ArrayList).
 * Esqueleto para completar.
 *
 * Métodos mínimos:
 *  - agregar(T dato)
 *  - obtener(int i): T
 *  - eliminar(int i): T
 *  - mostrar(): imprime elementos en orden
 *  - size(), isEmpty(), clear()
 *
 * 💡 Sugerencia: empezá a escribir el método y dejá que Copilot sugiera 'datos.add', 'datos.get', 'datos.remove'.
 */
public class Secuencia<T> {
    private final List<T> datos = new ArrayList<>();

    /** Agrega un elemento al final.
     *  💡 Copilot: 'datos.add(dato);' */
    public void agregar(T dato) {
           datos.add(dato);
    }

    /** Obtiene el elemento en la posición indicada.
     *  💡 Copilot: validar índice; luego 'return datos.get(i);' */
    public T obtener(int i) {
           if (i < 0 || i >= datos.size()) {
              throw new IndexOutOfBoundsException("Índice fuera de rango: " + i);
           }
           return datos.get(i);
    }

    /** Elimina y retorna el elemento en la posición indicada.
     *  💡 Copilot: validar índice; luego 'return datos.remove(i);' */
    public T eliminar(int i) {
           if (i < 0 || i >= datos.size()) {
              throw new IndexOutOfBoundsException("Índice fuera de rango: " + i);
           }
           return datos.remove(i);
    }

    /** Muestra la secuencia por consola, separados por coma.
     *  💡 Copilot: for-each sobre 'datos' construyendo la salida. */
    public void mostrar() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < datos.size(); i++) {
                sb.append(datos.get(i));
                if (i < datos.size() - 1) {
                    sb.append(", ");
                }
            }
            System.out.println(sb.toString());
    }

    public int size() {
           return datos.size();
    }

    public boolean isEmpty() {
           return datos.isEmpty();
    }

    public void clear() {
           datos.clear();
    }
}
