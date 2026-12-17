package Modelo;

public class Carro {

    public enum TipoCarro {

        SEDAN("Sedan de lujo", 5000),
        PICKUP("Pick-up de alta gama", 12000),
        MAQUINARIA("Maquinaria de alta gama", 17500),
        SUPERAUTO("Superauto deportivo", 20000);

        private final String nombre;
        private final double ganancia;

        TipoCarro(String nombre, double ganancia) {
            this.nombre = nombre;
            this.ganancia = ganancia;
        }

        public String getNombre() {
            return nombre;
        }

        public double getGanancia() {
            return ganancia;
        }
    }

    private TipoCarro tipo;
    private Tipo_material motor;
    private Tipo_material carroceria;
    private Tipo_material llantas;

    public Carro(TipoCarro tipo) {
        this.tipo = tipo;

        switch (tipo) {
            case SEDAN:
                motor = Tipo_material.MOTOR_LUJO;
                carroceria = Tipo_material.CARROCERIA;
                llantas = Tipo_material.LLANTAS_DEPORTIVAS;
                break;

            case PICKUP:
                motor = Tipo_material.MOTOR_LUJO;
                carroceria = Tipo_material.CARROCERIA;
                llantas = Tipo_material.LLANTAS_TRABAJO;
                break;

            case MAQUINARIA:
                motor = Tipo_material.MOTOR_DEPORTIVO;
                carroceria = Tipo_material.CARROCERIA_ESPECIAL;
                llantas = Tipo_material.LLANTAS_TRABAJO;
                break;

            case SUPERAUTO:
                motor = Tipo_material.MOTOR_DEPORTIVO;
                carroceria = Tipo_material.CARROCERIA;
                llantas = Tipo_material.LLANTAS_DEPORTIVAS;
                break;
        }
    }

    public TipoCarro getTipo() {
        return tipo;
    }

    public String getNombre() {
        return tipo.getNombre();
    }

    public double getGanancia() {
        return tipo.getGanancia();
    }

    public Tipo_material getMotor() {
        return motor;
    }

    public Tipo_material getCarroceria() {
        return carroceria;
    }

    public Tipo_material getLlantas() {
        return llantas;
    }

    public boolean requiereLlantas() {
        return llantas != null;
    }
}
