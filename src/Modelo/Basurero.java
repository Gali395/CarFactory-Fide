package Modelo;

import Estructuras.Pila;

public class Basurero {

    private Pila<Material> materialesDesechados;
    private double perdidaTotal;

    public Basurero() {
        materialesDesechados = new Pila<>();
        perdidaTotal = 0;
    }

    public double desechar(Material material) {

        if (material == null) {
            return 0;
        }

        materialesDesechados.apilar(material);

        double perdida = material.calcularPerdidaPorDesecho();
        perdidaTotal += perdida;

        return perdida;
    }

    public Material obtenerUltimoDesechado() {
        return materialesDesechados.obtenerTope();
    }

    public int getCantidadDesechados() {
        return materialesDesechados.getTamanio();
    }

    public boolean estaVacio() {
        return materialesDesechados.estaVacia();
    }

    public double getPerdidaTotal() {
        return perdidaTotal;
    }
}