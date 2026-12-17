package Modelo;

public enum Tipo_material {

    MOTOR_LUJO("Motor de lujo", 500),
    MOTOR_DEPORTIVO("Motor especial deportivo", 2000),
    CARROCERIA("Carrocería", 500),
    CARROCERIA_ESPECIAL("Carrocería especial", 800),
    LLANTAS_DEPORTIVAS("Llantas deportivas", 2000),
    LLANTAS_TRABAJO("Llantas únicas de trabajo", 800);

    private final String nombre;
    private final double valor;

    Tipo_material(String nombre, double valor) {
        this.nombre = nombre;
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public double getValor() {
        return valor;
    }
}
