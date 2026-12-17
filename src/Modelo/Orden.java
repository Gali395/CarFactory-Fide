package Modelo;

public class Orden {

    private int id;
    private Carro.TipoCarro tipoCarro;

    public Orden(int id, Carro.TipoCarro tipoCarro) {
        this.id = id;
        this.tipoCarro = tipoCarro;
    }

    public int getIdentificador() {
        return id;
    }

    public Carro.TipoCarro getTipoCarro() {
        return tipoCarro;
    }

    public Carro crearCarro() {
        return new Carro(tipoCarro);
    }

    public String obtenerDescripcion() {
        return "Orden #" + id + " - " + tipoCarro.getNombre();
    }
}
