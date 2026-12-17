package Modelo;

import Estructuras.Cola;

public class Cinta_transportadora {

    public static final int LIMITE_REPOSICION = 3;

    private Cola<Material> materiales;
    private int capacidad;

    public Cinta_transportadora(int capacidad) {
        this.capacidad = capacidad;
        materiales = new Cola<>();
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getCantidadMateriales() {
        return materiales.getTamanio();
    }

    public int getEspaciosLibres() {
        return capacidad - materiales.getTamanio();
    }

    public boolean estaLlena() {
        return materiales.getTamanio() >= capacidad;
    }

    public boolean estaVacia() {
        return materiales.estaVacia();
    }

    public boolean necesitaReposicion() {
        return materiales.getTamanio() <= LIMITE_REPOSICION;
    }

    public boolean agregarMaterial(Material material) {

        if (material == null || estaLlena()) {
            return false;
        }

        materiales.encolar(material);
        return true;
    }

    public Material obtenerMaterial(int posicion) {

        if (!esPosicionValida(posicion)) {
            return null;
        }

        Material materialBuscado = null;
        int cantidad = materiales.getTamanio();

        for (int i = 0; i < cantidad; i++) {
            Material material = materiales.desencolar();

            if (i == posicion) {
                materialBuscado = material;
            }

            materiales.encolar(material);
        }

        return materialBuscado;
    }

    public Material retirarMaterial(int posicion) {

        if (!esPosicionValida(posicion)) {
            return null;
        }

        Cola<Material> auxiliar = new Cola<>();
        Material materialRetirado = null;
        int cantidad = materiales.getTamanio();

        for (int i = 0; i < cantidad; i++) {
            Material material = materiales.desencolar();

            if (i == posicion) {
                materialRetirado = material;
            } else {
                auxiliar.encolar(material);
            }
        }

        while (!auxiliar.estaVacia()) {
            materiales.encolar(auxiliar.desencolar());
        }

        return materialRetirado;
    }

    public boolean esPosicionValida(int posicion) {
        return posicion >= 0 && posicion < materiales.getTamanio();
    }
}
