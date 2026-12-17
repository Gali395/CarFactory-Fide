package Modelo;

import Estructuras.Lista;

public class Hub {

    private Lista<Orden> pedidos;
    private int carrosCompletados;

    public Hub() {
        pedidos = new Lista<>();
        carrosCompletados = 0;
    }

    public void setPedidos(Lista<Orden> pedidos) {
        if (pedidos == null) {
            this.pedidos = new Lista<>();
        } else {
            this.pedidos = pedidos;
        }
    }

    public Lista<Orden> getPedidos() {
        return pedidos;
    }

    public int getCantidadPedidos() {
        return pedidos.getTamanio();
    }

    public boolean tienePedidos() {
        return !pedidos.estaVacia();
    }

    public Orden getPedido(int posicion) {
        if (posicion < 0 || posicion >= pedidos.getTamanio()) {
            return null;
        }

        return pedidos.obtener(posicion);
    }

    public Orden retirarPedido(int posicion) {
        if (posicion < 0 || posicion >= pedidos.getTamanio()) {
            return null;
        }

        return pedidos.eliminar(posicion);
    }

    public double getGananciaPendiente() {
        return calcularGananciaPendiente(0);
    }

    private double calcularGananciaPendiente(int posicion) {
        if (posicion >= pedidos.getTamanio()) {
            return 0;
        }

        Orden orden = pedidos.obtener(posicion);

        return orden.crearCarro().getGanancia()
                + calcularGananciaPendiente(posicion + 1);
    }

    public void registrarCarroCompletado() {
        carrosCompletados++;
    }

    public int getCarrosCompletados() {
        return carrosCompletados;
    }
}
