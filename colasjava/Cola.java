/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colasjava;

/**
 *
 * @author aidas
 * @param <T>
 */
public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamano;

    /**
     * Inicializa una cola vacía.
     */
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamano = 0;
    }

    /**
     * Agrega un nuevo elemento al final de la cola.
     *
     * @param valor Elemento a encolar.
     */
    public void enqueue(T valor) {
        Nodo<T> nuevoNodo = new Nodo<>(valor);
        if (isEmpty()) {
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            finalCola.setSiguiente(nuevoNodo);
            finalCola = nuevoNodo;
        }
        tamano++;
    }

    /**
     * Retira y devuelve el elemento ubicado en el frente de la cola.
     *
     * @return Elemento desencolado.
     * @throws IllegalStateException Si la cola está vacía.
     */
    public T dequeue() 
    {
        if (isEmpty()) 
        {
            throw new IllegalStateException("La cola esta vacia; no es posible desencolar.");
        }
        T valorExtraido = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) 
        {
            finalCola = null;
        }
        tamano--;
        return valorExtraido;
    }

    /**
     * Consulta el elemento en el frente de la cola.
     *
     * @return Elemento en el frente de la cola.
     * @throws IllegalStateException Si la cola está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola esta vacia; no hay elemento en el frente.");
        }
        return frente.getDato();
    }

    /**
     * Verifica si la cola esta vacia.
     *
     * @return {@code true} si está vacía, {@code false} en caso contrario.
     */
    public boolean isEmpty() {
        if (frente == null) {
            return true;
        }
        return false;
    }

    /**
     * Devuelve la cantidad actual de elementos en la cola.
     *
     * @return Número de elementos encolados.
     */
    public int getTamano() {
        return tamano;
    }

    /**
     * Obtiene el nodo actual en el frente de la cola.
     *
     * @return Nodo frente o {@code null} si está vacía.
     */
    public Nodo<T> getFrente() {
        return frente;
    }

    /**
     * Obtiene el nodo actual en el final de la cola.
     *
     * @return Nodo final o {@code null} si está vacía.
     */
    public Nodo<T> getFinalCola() {
        return finalCola;
    }
}
