package estructuras;

/**
 * Lista enlazada simple genérica.
 * Esqueleto para completar en clase.
 *
 * Requisitos:
 *  - Permitir agregar al inicio y al final.
 *  - Eliminar por valor (primera ocurrencia).
 *  - Buscar (contiene).
 *  - Mostrar el contenido en consola.
 *  - size(), isEmpty(), clear().
 *
 * 💡 Sugerencia: probá usar GitHub Copilot. Escribí el comentario del método
 * y la primera línea; Copilot puede sugerirte una implementación. Aceptá solo si entendés.
 */
public class ListaSimple<T> {
    private Nodo cabeza;
    private int tam;

    /** Nodo interno de la lista (usa el T externo) */
    class Nodo {
        T dato;
        Nodo siguiente;
        Nodo(T d) { this.dato = d; }
    }

    /** Constructor: lista vacía
     *  💡 Copilot: escribí 'cabeza = null; tam = 0;' y mirá la sugerencia. */
    public ListaSimple() {
    cabeza = null;
    tam = 0;
    }

    /** Inserta un elemento al inicio de la lista. O(1).
     *  💡 Pista Copilot: intentá escribir 'Nodo nuevo = new Nodo(dato); nuevo.siguiente = ...'
     *  y dejá que sugiera el resto. */
    public void insertarAlInicio(T dato) {
    Nodo nuevo = new Nodo(dato);
    nuevo.siguiente = cabeza;
    cabeza = nuevo;
    tam++;
    }

    /** Inserta un elemento al final de la lista. O(n).
     *  💡 Pista Copilot: empezá con 'if (cabeza == null) ...' y luego un while hasta el último. */
    public void insertarAlFinal(T dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tam++;
    }

    /**
     * Elimina la primera ocurrencia del valor indicado.
     * Casos a contemplar (repasados en clase):
     *  1) El valor está en la cabeza (inicio).
     *  2) El valor está en el medio.
     *  3) El valor está en el último nodo (final).
     * Si no existe, no modifica la lista.
     *
     *  💡 Pista Copilot: pensá en 'actual' y 'actual.siguiente'. Si 'cabeza' coincide, reasigná.
     */
    public void eliminar(T dato) {
        if (cabeza == null) return;
        // Caso 1: el valor está en la cabeza
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tam--;
            return;
        }
        // Caso 2 y 3: buscar en el resto
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                tam--;
                return;
            }
            actual = actual.siguiente;
        }
    }

    /** Devuelve true si la lista contiene el valor. O(n).
     *  💡 Pista Copilot: usá un while recorriendo 'actual' y comparando equals. */
    public boolean contiene(T dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    /** Muestra los elementos por consola en formato: a -> b -> c -> null
     *  💡 Pista Copilot: recorré con while y armá el print con ' -> '. */
    public void mostrar() {
        Nodo actual = cabeza;
        StringBuilder sb = new StringBuilder();
        while (actual != null) {
            sb.append(actual.dato).append(" -> ");
            actual = actual.siguiente;
        }
        sb.append("null");
        System.out.println(sb.toString());
    }

    /** Cantidad de elementos.
     *  💡 Pista Copilot: retorná el contador 'tam'. */
    public int size() {
    return tam;
    }

    /** ¿Está vacía?
     *  💡 Pista Copilot: compará 'tam' con 0. */
    public boolean isEmpty() {
    return tam == 0;
    }

    /** Vacía la lista.
     *  💡 Pista Copilot: 'cabeza = null; tam = 0;'. */
    public void clear() {
    cabeza = null;
    tam = 0;
    }
}
