package Logica;

import Modelo.Carro;
import Modelo.Material;

public class Economia {

    private double dinero;
    private double perdidasTotales;

    public Economia() {
        dinero = 0;
        perdidasTotales = 0;
    }

    public void agregarGananciaCarro(Carro carro) {

        if (carro == null) {
            return;
        }

        dinero += carro.getGanancia();
    }

    public void agregarPerdidaMaterial(Material material) {

        if (material == null) {
            return;
        }

        double perdida = material.calcularPerdidaPorDesecho();

        dinero -= perdida;
        perdidasTotales += perdida;
    }

    public double getDinero() {
        return dinero;
    }

    public double getPerdidasTotales() {
        return perdidasTotales;
    }

    public static String formatearDinero(double cantidad) {

        long valor = Math.round(cantidad);
        String numero = Long.toString(Math.abs(valor));
        String resultado = "";

        for (int i = 0; i < numero.length(); i++) {

            if (i > 0 && (numero.length() - i) % 3 == 0) {
                resultado += ",";
            }

            resultado += numero.charAt(i);
        }

        if (valor < 0) {
            return "-$" + resultado;
        }

        return "$" + resultado;
    }
}
