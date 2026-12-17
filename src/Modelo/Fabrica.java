package Modelo;

import Estructuras.Lista;

public class Fabrica {

    private int id;
    private String nombre;
    private double meta;
    private int capacidadCinta;
    private Lista<Carro.TipoCarro> tiposCarro;

    private Seccion_construccion construccion;
    private Cinta_transportadora cinta;
    private Basurero basurero;
    private Hub hub;

    public Fabrica(int id, String nombre, double meta, int capacidadCinta) {

        this.id = id;
        this.nombre = nombre;
        this.meta = meta;
        this.capacidadCinta = capacidadCinta;
        tiposCarro = new Lista<>();

        reiniciarSecciones();
    }

    public void reiniciarSecciones() {
        construccion = new Seccion_construccion();
        cinta = new Cinta_transportadora(capacidadCinta);
        basurero = new Basurero();
        hub = new Hub();
    }

    public int getIdentificador() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getMeta() {
        return meta;
    }

    public int getCapacidadCinta() {
        return capacidadCinta;
    }

    public Seccion_construccion getConstruccion() {
        return construccion;
    }

    public Cinta_transportadora getCinta() {
        return cinta;
    }

    public Basurero getBasurero() {
        return basurero;
    }

    public Hub getCentroDistribucion() {
        return hub;
    }

    public void agregarTipoCarro(Carro.TipoCarro tipo) {

        if (tipo == null || tiposCarro.contiene(tipo)) {
            return;
        }

        tiposCarro.agregar(tipo);
    }

    public Lista<Carro.TipoCarro> getTiposCarro() {
        return tiposCarro;
    }

    public boolean producirCarro(Carro.TipoCarro tipo) {
        return tipo != null && tiposCarro.contiene(tipo);
    }

    public boolean utilizaMaterial(Tipo_material tipo) {

        if (tipo == null) {
            return false;
        }

        for (int i = 0; i < tiposCarro.getTamanio(); i++) {

            Carro carro = new Carro(tiposCarro.obtener(i));

            if (carro.getMotor() == tipo
                    || carro.getCarroceria() == tipo
                    || carro.getLlantas() == tipo) {
                return true;
            }
        }

        return false;
    }
}
