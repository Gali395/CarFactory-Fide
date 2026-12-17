
package Pruebas;

import Estructuras.Lista;
import Logica.Economia;
import Logica.Juego;
import Logica.Generador_Materiales;
import Logica.Generador_pedidos;
import Modelo.Carro;
import Modelo.Fabrica;
import Modelo.Material;
import Modelo.Tipo_material;
import Modelo.Orden;

public class PruebasConsola {

    public static void main(String[] args) {

        Lista<Orden> pedidos = new Lista<>();

        pedidos.agregar(new Orden(1, Carro.TipoCarro.SEDAN));
        pedidos.agregar(new Orden(2, Carro.TipoCarro.SUPERAUTO));
        pedidos.agregar(new Orden(3, Carro.TipoCarro.PICKUP));

        if (pedidos.getTamanio() != 3) {
            throw new RuntimeException("Error al agregar pedidos");
        }

        Orden pedidoSeleccionado = pedidos.obtener(0);

        if (pedidoSeleccionado.getIdentificador() != 1) {
            throw new RuntimeException("Error al consultar pedidos");
        }

        pedidos.eliminar(0);

        if (pedidos.getTamanio() != 2) {
            throw new RuntimeException("Error al eliminar pedidos");
        }

        System.out.println("Prueba de lista completada correctamente.");

        Generador_pedidos generadorPedidos = new Generador_pedidos();

        Fabrica fabricaPrueba = new Fabrica(1, "Fábrica de prueba", 90000, 3);

        fabricaPrueba.agregarTipoCarro(Carro.TipoCarro.SEDAN);
        fabricaPrueba.agregarTipoCarro(Carro.TipoCarro.PICKUP);

        Lista<Orden> pedidosGenerados = generadorPedidos.generarPedidos(fabricaPrueba, 15);

        System.out.println("\n=== PEDIDOS GENERADOS ===");

        for (int i = 0; i < pedidosGenerados.getTamanio(); i++) {

            Orden pedido = pedidosGenerados.obtener(i);

            System.out.println(pedido.obtenerDescripcion());
        }

        System.out.println("Total de pedidos: " + pedidosGenerados.getTamanio());

        Generador_Materiales generadorMateriales = new Generador_Materiales();

        Lista<Material> materiales = generadorMateriales.generarMateriales(10);

        System.out.println("\n=== MATERIALES GENERADOS ===");

        for (int i = 0; i < materiales.getTamanio(); i++) {

            Material material = materiales.obtener(i);

            System.out.println(material.getNombre() + " | Valor: $" + material.getValor());
        }

        Economia economia = new Economia();

        Carro carro = new Carro(Carro.TipoCarro.SEDAN);

        economia.agregarGananciaCarro(carro);

        System.out.println("\n=== ECONOMÍA DE LA FÁBRICA ===");
        System.out.println("Ganancia por vehículo: $" + carro.getGanancia());
        System.out.println("Dinero actual: $" + economia.getDinero());

        Material materialDesechado = new Material(Tipo_material.MOTOR_LUJO);

        economia.agregarPerdidaMaterial(materialDesechado);

        System.out.println("Pérdidas: $" + economia.getPerdidasTotales());
        System.out.println("Dinero después de pérdidas: $" + economia.getDinero());

        Juego juego = new Juego();

        Fabrica fabrica = juego.getFabricaActual();

        System.out.println("\n=== CONTROL DEL JUEGO ===");
        System.out.println("Fábrica: " + fabrica.getNombre());
        System.out.println("Meta: $" + fabrica.getMeta());
        System.out.println("Capacidad de cinta: " + fabrica.getCapacidadCinta());

        System.out.println("Dinero inicial: $" + juego.getDineroActual());

        System.out.println("Cantidad de pedidos: " + juego.getCantidadPedidos());

        System.out.println("\nTodas las pruebas finalizaron correctamente.");
    }
}
