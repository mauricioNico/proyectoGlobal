package estructuras;

import java.util.ArrayList;
import java.util.List;

/**
 * Pila (Stack) genérica basada en ArrayList (LIFO).
 * Esqueleto para completar.
 *
 * Importante: NO usar nodos. Trabajar con índices.
 *
 * Métodos mínimos:
 *  - push(T dato): agrega al final (tope).
 *  - pop(): T      quita y retorna el último (tope).
 *  - peek(): T     retorna el último sin quitar.
 *  - isEmpty(): boolean
 *  - size(): int
 *  - clear()
 *  - mostrar(): imprime de TOPE -> ... -> null
 *
 * 💡 Sugerencia: Copilot suele completar bien pop/peek si escribís
 * 'return datos.remove(datos.size() - 1);' o 'return datos.get(datos.size() - 1);'.
 */
public class Pila<T> {
    private final List<T> datos = new ArrayList<>(); // representación interna

    /** Constructor: pila vacía */
    public Pila() {
        // nada adicional
    }

    /** Apilar (push): O(1) amortizado
     *  💡 Pista Copilot: 'datos.add(dato);'
     */
    public void push(T dato) {
           datos.add(dato);
    }

    /** Desapilar (pop): O(1) amortizado
     *  💡 Pista Copilot: validar vacío; luego 'return datos.remove(datos.size()-1);'
     */
    public T pop() {
           if (isEmpty()) {
              throw new IllegalStateException("La pila está vacía");
           }
           return datos.remove(datos.size() - 1);
    }

    /** Ver tope sin quitar: O(1)
     *  💡 Pista Copilot: validar vacío; luego 'return datos.get(datos.size()-1);'
     */
    public T peek() {
           if (isEmpty()) {
                       throw new IllegalStateException("La pila está vacía");
           }
           return datos.get(datos.size() - 1);
    }

    /** ¿Está vacía? */
    public boolean isEmpty() {
           return datos.isEmpty();
    }

    /** Tamaño */
    public int size() {
           return datos.size();
    }

    /** Vaciar
     *  💡 Pista Copilot: 'datos.clear();' */
    public void clear() {
           datos.clear();
    }

    /** Mostrar pila (de arriba hacia abajo)
     *  Formato: TOPE -> elemN -> elemN-1 -> ... -> elem0 -> null
     *  💡 Pista Copilot: for inverso desde size()-1 a 0.
     */
    public void mostrar() {
           StringBuilder sb = new StringBuilder();
           sb.append("TOPE -> ");
           for (int i = datos.size() - 1; i >= 0; i--) {
              sb.append(datos.get(i)).append(" -> ");
           }
           sb.append("null");
           System.out.println(sb.toString());
    }
}
