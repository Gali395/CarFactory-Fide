package Vista;

import Estructuras.ArbolAscensos;
import Estructuras.NodoAscenso;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class VentanaAscensos extends JFrame {

    private static final int ANCHO_CAJA = 205;
    private static final int ALTO_CAJA = 32;
    private static final int ANCHO_COLUMNA = 260;
    private static final int ALTO_FILA = 50;
    private static final int MARGEN = 20;
    private static final int PRIMERA_FILA = 95;
    private static final int GROSOR_LINEA = 2;

    private static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 18);
    private static final Font FUENTE_TEXTO = new Font("Arial", Font.PLAIN, 13);
    private static final Font FUENTE_NEGRITA = new Font("Arial", Font.BOLD, 13);

    private static final Color COLOR_JUGADOR = new Color(255, 240, 150);
    private static final Color COLOR_DECIDIDO = Color.WHITE;
    private static final Color COLOR_SIN_DECIDIR = new Color(225, 225, 225);
    private static final Color COLOR_LINEA = new Color(110, 110, 110);

    private int hojasColocadas;

    public VentanaAscensos() {

        setTitle("Ascensos en la empresa");
        setSize(1045, 600);
        setResizable(false);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLayout(null);
    }

    public void mostrar(ArbolAscensos arbol) {

        getContentPane().removeAll();

        crearEncabezado(arbol);

        hojasColocadas = 0;
        colocarNodo(arbol.getRaiz(), 0);

        JButton botonCerrar = new JButton("Continuar");
        botonCerrar.setFont(FUENTE_TEXTO);
        botonCerrar.setBackground(Color.WHITE);
        botonCerrar.setFocusPainted(false);
        botonCerrar.setBounds(830, 510, 175, 32);

        botonCerrar.addActionListener(e -> setVisible(false));

        add(botonCerrar);

        revalidate();
        repaint();
        setVisible(true);
    }

    private void crearEncabezado(ArbolAscensos arbol) {

        JLabel titulo = new JLabel("Ascensos en la empresa");
        titulo.setFont(FUENTE_TITULO);
        titulo.setBounds(MARGEN, 10, 600, 30);
        add(titulo);

        String texto = "Fábricas superadas: " + arbol.getRondasJugadas() + " de " + ArbolAscensos.TOTAL_RONDAS + ".  Puesto actual del jugador: " + arbol.getPuestoJugador() + ".";

        if (arbol.jugadorEsGerenteGeneral()) {
            texto += "  ¡Ganó el juego!";
        }

        JLabel estado = new JLabel(texto);
        estado.setFont(FUENTE_NEGRITA);
        estado.setBounds(MARGEN, 45, 980, 25);
        add(estado);
    }

    private int colocarNodo(NodoAscenso nodo, int profundidad) {

        int columna = ArbolAscensos.TOTAL_RONDAS - profundidad;
        int x = MARGEN + columna * ANCHO_COLUMNA;
        int y;

        if (nodo.esHoja()) {

            y = PRIMERA_FILA + hojasColocadas * ALTO_FILA;
            hojasColocadas++;

        } else {

            int yIzquierdo = colocarNodo(nodo.getIzquierdo(), profundidad + 1);
            int yDerecho = colocarNodo(nodo.getDerecho(), profundidad + 1);

            y = (yIzquierdo + yDerecho) / 2;

            crearLlave(x, y, yIzquierdo, yDerecho);
        }

        crearCaja(nodo, x, y);

        return y;
    }

    private void crearCaja(NodoAscenso nodo, int x, int y) {

        String texto;

        if (nodo.esHoja()) {
            texto = nodo.getEmpleado();
        } else if (nodo.estaDecidido()) {
            texto = nodo.getPuesto() + ": " + nodo.getEmpleado();
        } else {
            texto = nodo.getPuesto() + ": por decidir";
        }

        JLabel caja = new JLabel(texto);

        caja.setHorizontalAlignment(JLabel.CENTER);
        caja.setOpaque(true);
        caja.setBorder(BorderFactory.createLineBorder(COLOR_LINEA));
        caja.setBounds(x, y, ANCHO_CAJA, ALTO_CAJA);

        if (ArbolAscensos.JUGADOR.equals(nodo.getEmpleado())) {
            caja.setBackground(COLOR_JUGADOR);
            caja.setFont(FUENTE_NEGRITA);
        } else if (nodo.estaDecidido()) {
            caja.setBackground(COLOR_DECIDIDO);
            caja.setFont(FUENTE_TEXTO);
        } else {
            caja.setBackground(COLOR_SIN_DECIDIR);
            caja.setFont(FUENTE_TEXTO);
        }

        add(caja);
    }

    private void crearLlave(int xPuesto, int yPuesto, int yIzquierdo,
            int yDerecho) {

        int mitadCaja = ALTO_CAJA / 2;

        int xCandidatos = xPuesto - ANCHO_COLUMNA + ANCHO_CAJA;

        int xMedio = (xCandidatos + xPuesto) / 2;

        crearLinea(xCandidatos, yIzquierdo + mitadCaja,
                xMedio - xCandidatos, GROSOR_LINEA);

        crearLinea(xCandidatos, yDerecho + mitadCaja,
                xMedio - xCandidatos, GROSOR_LINEA);

        crearLinea(xMedio, yIzquierdo + mitadCaja,
                GROSOR_LINEA, yDerecho - yIzquierdo + GROSOR_LINEA);

        crearLinea(xMedio, yPuesto + mitadCaja,
                xPuesto - xMedio, GROSOR_LINEA);
    }

    private void crearLinea(int x, int y, int ancho, int alto) {

        JPanel linea = new JPanel();

        linea.setBackground(COLOR_LINEA);
        linea.setBounds(x, y, ancho, alto);

        add(linea);
    }
}
