package Logica;

import Estructuras.Lista;
import Modelo.Carro;
import Modelo.Fabrica;
import Modelo.Orden;

public class Generador_pedidos {

    public Lista<Orden> generarPedidos(Fabrica fabrica, int cantidad) {

        Lista<Orden> pedidos = new Lista<>();
        if (fabrica == null || fabrica.getTiposCarro().estaVacia() || cantidad <= 0) {
            return pedidos;
        }

        double gananciaTotal;

        do {
            pedidos = new Lista<>();
            gananciaTotal = 0;

            for (int i = 1; i <= cantidad; i++) {
                int posicion = (int) (Math.random() * fabrica.getTiposCarro().getTamanio());
                Carro.TipoCarro tipo = fabrica.getTiposCarro().obtener(posicion);
                Orden pedido = new Orden(i, tipo);
                pedidos.agregar(pedido);
                gananciaTotal += pedido.crearCarro().getGanancia();
            }

        } while (gananciaTotal < fabrica.getMeta());

        return pedidos;
    }
}
