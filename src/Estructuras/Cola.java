package Estructuras;

public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamanio;

    public Cola() {
        frente = null;
        finalCola = null;
        tamanio = 0;
    }

    public void encolar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (estaVacia()) {
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            finalCola.setSiguiente(nuevoNodo);
            finalCola = nuevoNodo;
        }

        tamanio++;
    }

    public T desencolar() {
        if (estaVacia()) {
            return null;
        }

        T dato = frente.getDato();
        frente = frente.getSiguiente();
        tamanio--;

        if (frente == null) {
            finalCola = null;
        }

        return dato;
    }

    public T obtenerFrente() {
        if (estaVacia()) {
            return null;
        }

        return frente.getDato();
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }
}
