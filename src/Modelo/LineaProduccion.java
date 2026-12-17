package Modelo;

public class LineaProduccion {

    private int numero;
    private Orden orden;
    private Carro carro;
    private boolean motorColocado;
    private boolean carroceriaColocada;
    private boolean llantasColocadas;

    public LineaProduccion(int numero) {
        this.numero = numero;
        limpiar();
    }

    public int getNumero() {
        return numero;
    }

    public boolean estaLibre() {
        return orden == null;
    }

    public void asignarOrden(Orden nuevaOrden) {

        if (nuevaOrden == null || !estaLibre()) {
            return;
        }

        orden = nuevaOrden;
        carro = nuevaOrden.crearCarro();

        motorColocado = false;
        carroceriaColocada = false;
        llantasColocadas = false;
    }

    public boolean necesita(Tipo_material tipo) {

        if (carro == null || tipo == null) {
            return false;
        }

        return (!motorColocado && carro.getMotor() == tipo)
                || (!carroceriaColocada && carro.getCarroceria() == tipo)
                || (!llantasColocadas && carro.getLlantas() == tipo);
    }

    public boolean colocarMaterial(Material material) {

        if (material == null || carro == null) {
            return false;
        }

        Tipo_material tipo = material.getTipo();

        if (!necesita(tipo)) {
            return false;
        }

        if (!motorColocado && carro.getMotor() == tipo) {
            motorColocado = true;
        } else if (!carroceriaColocada && carro.getCarroceria() == tipo) {
            carroceriaColocada = true;
        } else if (!llantasColocadas && carro.getLlantas() == tipo) {
            llantasColocadas = true;
        }

        return true;
    }

    public boolean estaCompleto() {

        if (carro == null) {
            return false;
        }

        return motorColocado
                && carroceriaColocada
                && (!carro.requiereLlantas() || llantasColocadas);
    }

    public Carro finalizarCarro() {

        if (!estaCompleto()) {
            return null;
        }

        Carro carroTerminado = carro;

        limpiar();

        return carroTerminado;
    }

    public int getCantidadFaltantes() {

        if (carro == null) {
            return 0;
        }

        int faltantes = 0;

        if (!motorColocado) {
            faltantes++;
        }

        if (!carroceriaColocada) {
            faltantes++;
        }

        if (carro.requiereLlantas() && !llantasColocadas) {
            faltantes++;
        }

        return faltantes;
    }

    public Orden getOrden() {
        return orden;
    }

    public Carro getCarro() {
        return carro;
    }

    public boolean estaMotorColocado() {
        return motorColocado;
    }

    public boolean estaCarroceriaColocada() {
        return carroceriaColocada;
    }

    public boolean estanLlantasColocadas() {
        return llantasColocadas;
    }

    private void limpiar() {
        orden = null;
        carro = null;
        motorColocado = false;
        carroceriaColocada = false;
        llantasColocadas = false;
    }
}
