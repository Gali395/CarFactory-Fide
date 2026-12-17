package Estructuras;

public class NodoAscenso {

    private String puesto;
    private String empleado;
    private NodoAscenso izquierdo;
    private NodoAscenso derecho;

    public NodoAscenso(String puesto, String empleado) {
        this.puesto = puesto;
        this.empleado = empleado;
        this.izquierdo = null;
        this.derecho = null;
    }

    public String getPuesto() {
        return puesto;
    }

    public String getEmpleado() {
        return empleado;
    }

    public void setEmpleado(String empleado) {
        this.empleado = empleado;
    }

    public NodoAscenso getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAscenso izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAscenso getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAscenso derecho) {
        this.derecho = derecho;
    }

    public boolean esHoja() {
        return izquierdo == null && derecho == null;
    }

    public boolean estaDecidido() {
        return empleado != null;
    }
}




