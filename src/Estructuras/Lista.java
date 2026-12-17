package Estructuras;

public class Lista<T> {

    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamanio;

    public Lista() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public void agregar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (estaVacia()) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.setSiguiente(nuevoNodo);
            cola = nuevoNodo;
        }

        tamanio++;
    }

    public void agregarAlInicio(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (estaVacia()) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            nuevoNodo.setSiguiente(cabeza);
            cabeza = nuevoNodo;
        }

        tamanio++;
    }

    public T obtener(int posicion) {
        validarPosicion(posicion);

        Nodo<T> actual = cabeza;

        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }

        return actual.getDato();
    }

    public T eliminarPrimero() {
        if (estaVacia()) {
            return null;
        }

        T dato = cabeza.getDato();
        cabeza = cabeza.getSiguiente();
        tamanio--;

        if (cabeza == null) {
            cola = null;
        }

        return dato;
    }

    public T eliminar(int posicion) {
        validarPosicion(posicion);

        if (posicion == 0) {
            return eliminarPrimero();
        }

        Nodo<T> anterior = cabeza;

        for (int i = 0; i < posicion - 1; i++) {
            anterior = anterior.getSiguiente();
        }

        Nodo<T> eliminado = anterior.getSiguiente();
        anterior.setSiguiente(eliminado.getSiguiente());

        if (eliminado == cola) {
            cola = anterior;
        }

        tamanio--;

        return eliminado.getDato();
    }

    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;

        while (actual != null) {
            if (dato == null) {
                if (actual.getDato() == null) {
                    return true;
                }
            } else if (dato.equals(actual.getDato())) {
                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }

    private void validarPosicion(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            throw new IndexOutOfBoundsException("Posición inválida");
        }
    }
}
