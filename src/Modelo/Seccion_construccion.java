package Modelo;

import Estructuras.Lista;

public class Seccion_construccion {

    public static final int CANTIDAD_LINEAS = 3;

    private Lista<LineaProduccion> lineas;

    public Seccion_construccion() {

        lineas = new Lista<>();

        for (int numero = 1; numero <= CANTIDAD_LINEAS; numero++) {
            lineas.agregar(new LineaProduccion(numero));
        }
    }

    public int getCantidadLineas() {
        return lineas.getTamanio();
    }

    public LineaProduccion getLinea(int posicion) {

        if (posicion < 0 || posicion >= lineas.getTamanio()) {
            return null;
        }

        return lineas.obtener(posicion);
    }

    public LineaProduccion buscarLineaLibre() {

        for (int i = 0; i < lineas.getTamanio(); i++) {

            LineaProduccion linea = lineas.obtener(i);

            if (linea.estaLibre()) {
                return linea;
            }
        }

        return null;
    }

    public boolean hayLineaLibre() {
        return buscarLineaLibre() != null;
    }

    public int getCarrosEnProceso() {

        int cantidad = 0;

        for (int i = 0; i < lineas.getTamanio(); i++) {

            if (!lineas.obtener(i).estaLibre()) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public boolean hayCarrosEnProceso() {
        return getCarrosEnProceso() > 0;
    }

    public boolean esMaterialUtil(Tipo_material tipo) {

        if (tipo == null) {
            return false;
        }

        for (int i = 0; i < lineas.getTamanio(); i++) {

            if (lineas.obtener(i).necesita(tipo)) {
                return true;
            }
        }

        return false;
    }

    public double getGananciaEnProceso() {

        double ganancia = 0;

        for (int i = 0; i < lineas.getTamanio(); i++) {

            LineaProduccion linea = lineas.obtener(i);

            if (!linea.estaLibre()) {
                ganancia += linea.getCarro().getGanancia();
            }
        }

        return ganancia;
    }
}
