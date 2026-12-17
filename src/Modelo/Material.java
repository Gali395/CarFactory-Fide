package Modelo;

public class Material {

    private Tipo_material tipo;

    public Material(Tipo_material tipo) {
        this.tipo = tipo;
    }

    public Tipo_material getTipo() {
        return tipo;
    }

    public String getNombre() {
        return tipo.getNombre();
    }

    public double getValor() {
        return tipo.getValor();
    }

    public double calcularPerdidaPorDesecho() {
        return getValor() * 0.60;
    }
}
