package Logica;

import Estructuras.Lista;
import Estructuras.ArbolAscensos;
import Modelo.Carro;
import Modelo.Seccion_construccion;
import Modelo.Cinta_transportadora;
import Modelo.Fabrica;
import Modelo.Hub;
import Modelo.Material;
import Modelo.Orden;
import Modelo.LineaProduccion;

public class Juego {

    public static final int CANTIDAD_FABRICAS = 3;
    public static final int CANTIDAD_PEDIDOS = 15;

    private Fabrica fabrica1;
    private Fabrica fabrica2;
    private Fabrica fabrica3;

    private int fabricaActual;
    private Economia economia;
    private double dineroFabricasAnteriores;
    private Generador_Materiales generadorMateriales;
    private Generador_pedidos generadorPedidos;
    private ArbolAscensos arbolAscensos;
    private String mensaje;

    public Juego() {

        fabrica1 = new Fabrica(1, "Fábrica 1", 90000, 3);
        fabrica1.agregarTipoCarro(Carro.TipoCarro.SEDAN);
        fabrica1.agregarTipoCarro(Carro.TipoCarro.PICKUP);

        fabrica2 = new Fabrica(2, "Fábrica 2", 125000, 4);
        fabrica2.agregarTipoCarro(Carro.TipoCarro.SEDAN);
        fabrica2.agregarTipoCarro(Carro.TipoCarro.PICKUP);
        fabrica2.agregarTipoCarro(Carro.TipoCarro.MAQUINARIA);

        fabrica3 = new Fabrica(3, "Fábrica 3", 275000, 5);
        fabrica3.agregarTipoCarro(Carro.TipoCarro.PICKUP);
        fabrica3.agregarTipoCarro(Carro.TipoCarro.MAQUINARIA);
        fabrica3.agregarTipoCarro(Carro.TipoCarro.SUPERAUTO);

        generadorMateriales = new Generador_Materiales();
        generadorPedidos = new Generador_pedidos();
        arbolAscensos = new ArbolAscensos();

        fabricaActual = 1;
        dineroFabricasAnteriores = 0;
        iniciarFabrica();
    }

    public Fabrica getFabricaActual() {

        switch (fabricaActual) {
            case 1:
                return fabrica1;

            case 2:
                return fabrica2;

            default:
                return fabrica3;
        }
    }

    public int getNumeroFabricaActual() {
        return fabricaActual;
    }

    private void iniciarFabrica() {

        Fabrica fabrica = getFabricaActual();
        fabrica.reiniciarSecciones();

        economia = new Economia();

        Lista<Orden> pedidos = generadorPedidos.generarPedidos(fabrica, CANTIDAD_PEDIDOS);
        fabrica.getCentroDistribucion().setPedidos(pedidos);
        rellenarCinta();

        mensaje = fabrica.getNombre() + ": seleccione un pedido del HUB para comenzar.";
    }

    public boolean avanzarFabrica() {

        if (!estaFabricaCompletada() || fabricaActual >= CANTIDAD_FABRICAS) {
            return false;
        }

        dineroFabricasAnteriores += economia.getDinero();
        fabricaActual++;
        iniciarFabrica();

        return true;
    }

    public void reiniciarFabrica() {
        iniciarFabrica();
    }

    public void reiniciarJuego() {

        fabricaActual = 1;
        dineroFabricasAnteriores = 0;
        arbolAscensos = new ArbolAscensos();
        iniciarFabrica();
    }

    public boolean estaFabricaCompletada(double dinero) {
        return dinero >= getFabricaActual().getMeta();
    }

    public boolean estaFabricaCompletada() {
        return estaFabricaCompletada(economia.getDinero());
    }

    public boolean estaFabricaFallida() {

        if (estaFabricaCompletada()) {
            return false;
        }

        Fabrica fabrica = getFabricaActual();

        double dineroAlcanzable = economia.getDinero() + fabrica.getCentroDistribucion().getGananciaPendiente() + fabrica.getConstruccion().getGananciaEnProceso();
        return dineroAlcanzable < fabrica.getMeta();
    }

    public boolean estaFabricaFinalizada() {
        return estaFabricaCompletada() || estaFabricaFallida();
    }

    public boolean estaJuegoCompletado() {
        return fabricaActual == CANTIDAD_FABRICAS && estaFabricaCompletada();
    }

    public boolean iniciarPedido(int posicionPedido) {

        if (estaFabricaFinalizada()) {
            return false;
        }

        Fabrica fabrica = getFabricaActual();
        Hub hub = fabrica.getCentroDistribucion();

        if (hub.getPedido(posicionPedido) == null) {
            return false;
        }

        LineaProduccion linea = fabrica.getConstruccion().buscarLineaLibre();

        if (linea == null) {
            mensaje = "Las tres líneas de producción están ocupadas.";
            return false;
        }

        Orden pedido = hub.retirarPedido(posicionPedido);
        linea.asignarOrden(pedido);

        mensaje = "Pedido #" + pedido.getIdentificador() + " enviado a la línea " + linea.getNumero() + ".";

        return true;
    }

    public boolean puedeColocarMaterial(int posicionCinta, int indiceLinea) {

        Fabrica fabrica = getFabricaActual();
        Material material = fabrica.getCinta().obtenerMaterial(posicionCinta);
        LineaProduccion linea = fabrica.getConstruccion().getLinea(indiceLinea);

        if (material == null || linea == null || estaFabricaFinalizada()) {
            return false;
        }

        return linea.necesita(material.getTipo());
    }

    public boolean colocarMaterial(int posicionCinta, int indiceLinea) {

        if (estaFabricaFinalizada()) {
            return false;
        }

        Fabrica fabrica = getFabricaActual();
        Cinta_transportadora cinta = fabrica.getCinta();
        Seccion_construccion construccion = fabrica.getConstruccion();
        Material material = cinta.obtenerMaterial(posicionCinta);
        LineaProduccion linea = construccion.getLinea(indiceLinea);

        if (material == null || linea == null) {
            return false;
        }

        if (!linea.necesita(material.getTipo())) {

            mensaje = "La línea " + linea.getNumero() + " no necesita este material: " + material.getNombre() + ".";

            return false;
        }

        cinta.retirarMaterial(posicionCinta);
        linea.colocarMaterial(material);

        mensaje = "Material colocado en la línea " + linea.getNumero() + ": " + material.getNombre() + ".";

        if (linea.estaCompleto()) {

            Carro carro = linea.finalizarCarro();
            economia.agregarGananciaCarro(carro);

            fabrica.getCentroDistribucion().registrarCarroCompletado();
            mensaje = "¡Vehículo terminado! " + carro.getNombre() + ": +" + Economia.formatearDinero(carro.getGanancia()) + ".";
        }

        rellenarCinta();

        return true;
    }

    public boolean desecharMaterial(int posicionCinta) {

        if (estaFabricaFinalizada()) {
            return false;
        }

        Fabrica fabrica = getFabricaActual();
        Material material = fabrica.getCinta().retirarMaterial(posicionCinta);

        if (material == null) {
            return false;
        }

        double perdida = fabrica.getBasurero().desechar(material);

        economia.agregarPerdidaMaterial(material);
        mensaje = "Material desechado: " + material.getNombre() + ". Pérdida: -" + Economia.formatearDinero(perdida) + ".";

        rellenarCinta();

        return true;
    }

    private void rellenarCinta() {

        Fabrica fabrica = getFabricaActual();
        Cinta_transportadora cinta = fabrica.getCinta();

        if (cinta.necesitaReposicion()) {
            while (!cinta.estaLlena()) {
                cinta.agregarMaterial(generadorMateriales.generarMaterial(fabrica));
            }
        }
    }

    public String getMensaje() {
        return mensaje;
    }

    public Economia getEconomia() {
        return economia;
    }

    public ArbolAscensos getArbolAscensos() {
        return arbolAscensos;
    }

    public void registrarAscensoSiCorresponde() {

        if (estaFabricaCompletada() && arbolAscensos.getRondasJugadas() < fabricaActual) {
            arbolAscensos.avanzarRonda();
        }
    }

    public void registrarGananciaCarro(Carro carro) {
        economia.agregarGananciaCarro(carro);
    }

    public void registrarPerdidaMaterial(Material material) {
        economia.agregarPerdidaMaterial(material);
    }

    public double getDineroActual() {
        return economia.getDinero();
    }

    public double getPerdidasTotales() {
        return economia.getPerdidasTotales();
    }

    public double getDineroTotalJuego() {
        return dineroFabricasAnteriores + economia.getDinero();
    }

    public Lista<Orden> getPedidos() {
        return getFabricaActual().getCentroDistribucion().getPedidos();
    }

    public Lista<Material> generarMateriales(int cantidad) {
        return generadorMateriales.generarMateriales(cantidad);
    }

    public Orden getPedido(int posicion) {
        return getFabricaActual().getCentroDistribucion().getPedido(posicion);
    }

    public void eliminarPedido(int posicion) {
        getFabricaActual().getCentroDistribucion().retirarPedido(posicion);
    }

    public int getCantidadPedidos() {
        return getFabricaActual().getCentroDistribucion().getCantidadPedidos();
    }
}
