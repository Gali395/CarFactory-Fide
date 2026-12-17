package Estructuras;

public class Pila<T> {

    private Nodo<T> tope;
    private int tamanio;

    public Pila() {
        tope = null;
        tamanio = 0;
    }

    public void apilar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        nuevoNodo.setSiguiente(tope);
        tope = nuevoNodo;

        tamanio++;
    }

    public T desapilar() {
        if (estaVacia()) {
            return null;
        }

        T dato = tope.getDato();
        tope = tope.getSiguiente();

        tamanio--;

        return dato;
    }

    public T obtenerTope() {
        if (estaVacia()) {
            return null;
        }

        return tope.getDato();
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }
}
