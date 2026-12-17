package Estructuras;

public class ArbolAscensos {

public static final String JUGADOR = "Jugador";
public static final int TOTAL_RONDAS = 3;

    private NodoAscenso raiz;
    private int rondasJugadas;

    public ArbolAscensos() {
        rondasJugadas = 0;
        construirArbol();
    }

    private void construirArbol() {

        NodoAscenso regional1 = new NodoAscenso("Gerente regional", null);
        regional1.setIzquierdo(new NodoAscenso("Empleado", "Carlos"));
        regional1.setDerecho(new NodoAscenso("Empleado", "María"));

        NodoAscenso regional2 = new NodoAscenso("Gerente regional", null);
        regional2.setIzquierdo(new NodoAscenso("Empleado", JUGADOR));
        regional2.setDerecho(new NodoAscenso("Empleado", "Andrés"));

        NodoAscenso regional3 = new NodoAscenso("Gerente regional", null);
        regional3.setIzquierdo(new NodoAscenso("Empleado", "Sofía"));
        regional3.setDerecho(new NodoAscenso("Empleado", "Daniel"));

        NodoAscenso regional4 = new NodoAscenso("Gerente regional", null);
        regional4.setIzquierdo(new NodoAscenso("Empleado", "Lucía"));
        regional4.setDerecho(new NodoAscenso("Empleado", "Jorge"));

        NodoAscenso produccion1 = new NodoAscenso("Gerente de producción", null);
        produccion1.setIzquierdo(regional1);
        produccion1.setDerecho(regional2);

        NodoAscenso produccion2 = new NodoAscenso("Gerente de producción", null);
        produccion2.setIzquierdo(regional3);
        produccion2.setDerecho(regional4);

        raiz = new NodoAscenso("Gerente general", null);
        raiz.setIzquierdo(produccion1);
        raiz.setDerecho(produccion2);
    }

    public void avanzarRonda() {

        if (rondasJugadas >= TOTAL_RONDAS) {
            return;
        }

        if (rondasJugadas == 0) {
            decidir(raiz.getIzquierdo().getIzquierdo());
            decidir(raiz.getIzquierdo().getDerecho());
            decidir(raiz.getDerecho().getIzquierdo());
            decidir(raiz.getDerecho().getDerecho());

        } else if (rondasJugadas == 1) {
            decidir(raiz.getIzquierdo());
            decidir(raiz.getDerecho());

        } else if (rondasJugadas == 2) {
            decidir(raiz);
        }

        rondasJugadas++;
    }

    private void decidir(NodoAscenso nodo) {

        if (nodo == null || nodo.estaDecidido()) {
            return;
        }

        NodoAscenso izquierdo = nodo.getIzquierdo();
        NodoAscenso derecho = nodo.getDerecho();

        if (izquierdo == null || derecho == null) {
            return;
        }

        String empleadoIzquierdo = izquierdo.getEmpleado();
        String empleadoDerecho = derecho.getEmpleado();

        if (JUGADOR.equals(empleadoIzquierdo)) {
            nodo.setEmpleado(JUGADOR);
        } else if (JUGADOR.equals(empleadoDerecho)) {
            nodo.setEmpleado(JUGADOR);
        } else {
            nodo.setEmpleado(Math.random() < 0.5
                    ? empleadoIzquierdo
                    : empleadoDerecho);
        }
    }

    public String getPuestoJugador() {

        if (JUGADOR.equals(raiz.getEmpleado())) {
            return raiz.getPuesto();
        }

        NodoAscenso produccion1 = raiz.getIzquierdo();

        if (produccion1 != null
                && JUGADOR.equals(produccion1.getEmpleado())) {
            return produccion1.getPuesto();
        }

        NodoAscenso regional2 = produccion1.getDerecho();

        if (regional2 != null
                && JUGADOR.equals(regional2.getEmpleado())) {
            return regional2.getPuesto();
        }

        return "Empleado";
    }

    public boolean jugadorEsGerenteGeneral() {
        return JUGADOR.equals(raiz.getEmpleado());
    }

    public NodoAscenso getRaiz() {
        return raiz;
    }

    public int getRondasJugadas() {
        return rondasJugadas;
    }
}
