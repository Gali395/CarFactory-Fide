package Vista;

import Estructuras.Lista;
import Logica.Economia;
import Logica.Juego;
import Modelo.Carro;
import Modelo.Cinta_transportadora;
import Modelo.Fabrica;
import Modelo.Hub;
import Modelo.Material;
import Modelo.Orden;
import Modelo.LineaProduccion;
import Modelo.Basurero;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class VentanaFabrica extends JFrame implements ActionListener {

    private static final int PEDIDOS_VISIBLES = 9;
    private static final int CANTIDAD_LINEAS = 3;
    private static final int ESPACIOS_MAXIMOS = 5;

    private static final int SIN_SELECCION = -1;

    private static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 16);
    private static final Font FUENTE_NEGRITA = new Font("Arial", Font.BOLD, 13);
    private static final Font FUENTE_TEXTO = new Font("Arial", Font.PLAIN, 13);

    private static final Color COLOR_HUB = new Color(248, 203, 173);
    private static final Color COLOR_CONSTRUCCION = new Color(170, 185, 245);
    private static final Color COLOR_CINTA = new Color(165, 225, 190);
    private static final Color COLOR_BASURERO = new Color(215, 215, 215);
    private static final Color COLOR_RESALTADO = new Color(255, 240, 150);
    private static final Color COLOR_AMARILLO = Color.YELLOW;
    private static final Color COLOR_BLANCO = Color.WHITE;

    private Juego juego;
    private VentanaAscensos ventanaAscensos;

    private int posicionSeleccionada;
    private int ultimaRondaMostrada;

    private JLabel tituloHub;
    private JLabel etiquetaDinero;
    private JLabel etiquetaMeta;
    private JLabel etiquetaPerdidas;
    private JLabel etiquetaCarros;
    private JLabel etiquetaTotal;
    private JLabel etiquetaPedidos;
    private Lista<JButton> botonesPedidos;
    private JLabel etiquetaMensaje;
    private JButton botonContinuar;

    private Lista<JTextArea> areasLineas;
    private Lista<JButton> botonesColocar;

    private JLabel etiquetaCantidadDesechados;
    private JLabel etiquetaUltimoDesechado;
    private JLabel etiquetaPerdidaBasurero;
    private JButton botonDesechar;

    private JLabel tituloCinta;
    private Lista<JButton> botonesMateriales;
    private Lista<JLabel> etiquetasValoresMateriales;

    public VentanaFabrica() {

        juego = new Juego();
        ventanaAscensos = new VentanaAscensos();

        posicionSeleccionada = SIN_SELECCION;
        ultimaRondaMostrada = 0;

        setTitle("CarFactory-Fide");
        setSize(1100, 640);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        crearSeccionHub();
        crearSeccionConstruccion();
        crearSeccionBasurero();
        crearSeccionCinta();

        actualizarVentana();
    }

    private void crearSeccionHub() {

        JPanel panel = crearPanel(10, 10, 1060, 190, COLOR_HUB);

        tituloHub = crearEtiqueta("HUB", 10, 5, 200, 25, panel);
        tituloHub.setFont(FUENTE_TITULO);

        etiquetaDinero = crearEtiqueta("", 220, 5, 160, 25, panel);
        etiquetaMeta = crearEtiqueta("", 385, 5, 160, 25, panel);
        etiquetaPerdidas = crearEtiqueta("", 550, 5, 160, 25, panel);
        etiquetaCarros = crearEtiqueta("", 715, 5, 160, 25, panel);
        etiquetaTotal = crearEtiqueta("", 880, 5, 175, 25, panel);
        etiquetaPedidos = crearEtiqueta("", 10, 33, 1040, 20, panel);
        etiquetaPedidos.setFont(FUENTE_NEGRITA);
        botonesPedidos = new Lista<>();

        for (int i = 0; i < PEDIDOS_VISIBLES; i++) {
            int columna = i % 3;
            int fila = i / 3;

            JButton boton = crearBoton("", 10 + columna * 350, 58 + fila * 30, 340, 26, panel);

            botonesPedidos.agregar(boton);
        }

        etiquetaMensaje = crearEtiqueta("", 10, 152, 800, 30, panel);
        etiquetaMensaje.setFont(FUENTE_NEGRITA);
        botonContinuar = crearBoton("Continuar", 820, 152, 230, 30, panel);
    }

    private void crearSeccionConstruccion() {

        JPanel panel = crearPanel(10, 210, 780, 235, COLOR_CONSTRUCCION);
        JLabel titulo = crearEtiqueta("Construcción - 3 líneas de producción", 10, 5, 500, 25, panel);
        titulo.setFont(FUENTE_TITULO);

        areasLineas = new Lista<>();
        botonesColocar = new Lista<>();

        for (int i = 0; i < CANTIDAD_LINEAS; i++) {
            int x = 10 + i * 257;

            JTextArea area = new JTextArea();
            area.setFont(FUENTE_TEXTO);
            area.setEditable(false);
            area.setBounds(x, 35, 247, 150);
            panel.add(area);

            JButton boton = crearBoton("Colocar material aquí", x, 192, 247, 30, panel);

            areasLineas.agregar(area);
            botonesColocar.agregar(boton);
        }
    }

    private void crearSeccionBasurero() {

        JPanel panel = crearPanel(800, 210, 270, 235, COLOR_BASURERO);
        JLabel titulo = crearEtiqueta("Basurero", 10, 5, 250, 25, panel);
        titulo.setFont(FUENTE_TITULO);

        etiquetaCantidadDesechados = crearEtiqueta("", 10, 40, 250, 22, panel);
        etiquetaUltimoDesechado = crearEtiqueta("", 10, 65, 250, 22, panel);
        etiquetaPerdidaBasurero = crearEtiqueta("", 10, 90, 250, 22, panel);

        crearEtiqueta("Pérdida = valor del material x 0.6", 10, 125, 250, 22, panel);
        botonDesechar = crearBoton("Desechar material", 10, 192, 250, 30, panel);
    }

    private void crearSeccionCinta() {

        JPanel panel = crearPanel(10, 455, 1060, 115, COLOR_CINTA);

        tituloCinta = crearEtiqueta("Cinta transportadora", 10, 5, 1040, 25, panel);
        tituloCinta.setFont(FUENTE_TITULO);
        botonesMateriales = new Lista<>();
        etiquetasValoresMateriales = new Lista<>();

        for (int i = 0; i < ESPACIOS_MAXIMOS; i++) {
            int x = 10 + i * 210;

            JButton boton = crearBoton("", x, 35, 200, 45, panel);
            JLabel etiquetaValor = crearEtiqueta("", x, 82, 200, 20, panel);
            etiquetaValor.setHorizontalAlignment(JLabel.CENTER);

            botonesMateriales.agregar(boton);
            etiquetasValoresMateriales.agregar(etiquetaValor);
        }
    }

    private JPanel crearPanel(int x, int y, int ancho, int alto, Color color) {

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(x, y, ancho, alto);
        panel.setBackground(color);
        add(panel);

        return panel;
    }

    private JLabel crearEtiqueta(String texto, int x, int y, int ancho, int alto, JPanel panel) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(FUENTE_TEXTO);
        etiqueta.setBounds(x, y, ancho, alto);
        panel.add(etiqueta);

        return etiqueta;
    }

    private JButton crearBoton(String texto, int x, int y, int ancho, int alto, JPanel panel) {

        JButton boton = new JButton(texto);
        boton.setFont(FUENTE_TEXTO);
        boton.setBackground(COLOR_BLANCO);
        boton.setFocusPainted(false);
        boton.setBounds(x, y, ancho, alto);
        boton.addActionListener(this);
        panel.add(boton);

        return boton;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object origen = e.getSource();
        if (origen == botonContinuar) {
            continuarJuego();
        }

        if (origen == botonDesechar) {
            desecharMaterialSeleccionado();
        }

        for (int i = 0; i < botonesPedidos.getTamanio(); i++) {
            if (origen == botonesPedidos.obtener(i)) {
                juego.iniciarPedido(i);
            }
        }

        for (int i = 0; i < botonesMateriales.getTamanio(); i++) {
            if (origen == botonesMateriales.obtener(i)) {
                seleccionarMaterial(i);
            }
        }

        for (int i = 0; i < botonesColocar.getTamanio(); i++) {
            if (origen == botonesColocar.obtener(i)) {
                colocarMaterialSeleccionado(i);
            }
        }

        actualizarVentana();
    }

    private void seleccionarMaterial(int posicion) {

        if (posicionSeleccionada == posicion) {
            posicionSeleccionada = SIN_SELECCION;
        } else {
            posicionSeleccionada = posicion;
        }
    }

    private void colocarMaterialSeleccionado(int indiceLinea) {

        if (juego.colocarMaterial(posicionSeleccionada, indiceLinea)) {
            posicionSeleccionada = SIN_SELECCION;
        }
    }

    private void desecharMaterialSeleccionado() {

        if (juego.desecharMaterial(posicionSeleccionada)) {
            posicionSeleccionada = SIN_SELECCION;
        }
    }

    private void continuarJuego() {

        if (juego.estaJuegoCompletado()) {

            juego.reiniciarJuego();
            ultimaRondaMostrada = 0;
            ventanaAscensos.setVisible(false);

        } else if (juego.estaFabricaCompletada()) {
            juego.avanzarFabrica();

        } else if (juego.estaFabricaFallida()) {
            juego.reiniciarFabrica();
        }

        posicionSeleccionada = SIN_SELECCION;
    }

    private void actualizarVentana() {

        actualizarHub();
        actualizarMensaje();
        actualizarConstruccion();
        actualizarBasurero();
        actualizarCinta();
    }

    private void actualizarHub() {

        Fabrica fabrica = juego.getFabricaActual();
        Hub hub = fabrica.getCentroDistribucion();

        tituloHub.setText("HUB - " + fabrica.getNombre());
        etiquetaDinero.setText("Dinero: " + Economia.formatearDinero(juego.getDineroActual()));
        etiquetaMeta.setText("Objetivo: " + Economia.formatearDinero(fabrica.getMeta()));
        etiquetaPerdidas.setText("Pérdidas: " + Economia.formatearDinero(juego.getPerdidasTotales()));
        etiquetaCarros.setText("Autos construidos: " + hub.getCarrosCompletados());
        etiquetaTotal.setText("Total del juego: " + Economia.formatearDinero(juego.getDineroTotalJuego()));
        String textoPedidos = "Pedidos entrantes: " + hub.getCantidadPedidos();

        if (hub.getCantidadPedidos() > PEDIDOS_VISIBLES) {
            textoPedidos += " (se muestran los primeros " + PEDIDOS_VISIBLES + ")";
        }

        etiquetaPedidos.setText(textoPedidos + ". Haga clic en un pedido para enviarlo a una línea libre.");

        for (int i = 0; i < botonesPedidos.getTamanio(); i++) {

            JButton boton = botonesPedidos.obtener(i);
            Orden pedido = hub.getPedido(i);

            if (pedido == null) {
                boton.setVisible(false);
            } else {
                Carro.TipoCarro tipoCarro = pedido.getTipoCarro();

                boton.setText("Pedido #" + pedido.getIdentificador() + " - " + tipoCarro.getNombre() + " - " + Economia.formatearDinero(tipoCarro.getGanancia()));
                boton.setVisible(true);
                boton.setEnabled(!juego.estaFabricaFinalizada());
            }
        }
    }

    private void actualizarMensaje() {

        Fabrica fabrica = juego.getFabricaActual();
        Material seleccionado = fabrica.getCinta().obtenerMaterial(posicionSeleccionada);

        if (juego.estaFabricaCompletada()) {
            juego.registrarAscensoSiCorresponde();

            int rondaActual = juego.getArbolAscensos().getRondasJugadas();
            if (rondaActual > ultimaRondaMostrada) {

                ultimaRondaMostrada = rondaActual;
                ventanaAscensos.mostrar(juego.getArbolAscensos());
            }
        }

        botonContinuar.setVisible(juego.estaFabricaFinalizada());

        if (juego.estaJuegoCompletado()) {
            if (juego.getArbolAscensos().jugadorEsGerenteGeneral()) {
                etiquetaMensaje.setText("¡Felicidades! Cumplió los objetivos " + "de las 3 fábricas y asciende a Gerente General.");

            } else {

                etiquetaMensaje.setText("Cumplió los objetivos de las 3 fábricas, " + "pero no obtuvo el ascenso a Gerente General.");
            }

            botonContinuar.setText("Jugar de nuevo");

        } else if (juego.estaFabricaCompletada()) {

            etiquetaMensaje.setText("¡Objetivo cumplido! " + fabrica.getNombre() + " superada con " + Economia.formatearDinero(juego.getDineroActual()) + ".");
            botonContinuar.setText("Continuar a la Fábrica " + (juego.getNumeroFabricaActual() + 1));

        } else if (juego.estaFabricaFallida()) {

            etiquetaMensaje.setText("Ya no es posible alcanzar el objetivo de " + fabrica.getNombre() + " con los pedidos que quedan.");
            botonContinuar.setText("Reintentar fábrica");

        } else if (seleccionado != null) {

            etiquetaMensaje.setText("Material seleccionado: " + seleccionado.getNombre() + ". Colóquelo en una línea que lo necesite o deséchelo.");

        } else {

            etiquetaMensaje.setText(juego.getMensaje());
        }
    }

    private void actualizarConstruccion() {

        for (int i = 0; i < CANTIDAD_LINEAS; i++) {

            LineaProduccion linea = juego.getFabricaActual().getConstruccion().getLinea(i);

            JTextArea area = areasLineas.obtener(i);
            JButton boton = botonesColocar.obtener(i);
            area.setText(describirLinea(linea));

            boolean puedeColocar = juego.puedeColocarMaterial(posicionSeleccionada, i);
            boton.setEnabled(puedeColocar);

            if (puedeColocar) {
                area.setBackground(COLOR_RESALTADO);
            } else {
                area.setBackground(COLOR_BLANCO);
            }
        }
    }

    private String describirLinea(LineaProduccion linea) {

        String texto = " LÍNEA " + linea.getNumero();
        if (linea.estaLibre()) {
            return texto + " - LIBRE\n\n" + " Elija un pedido del HUB\n" + " para empezar a construir.";
        }

        Carro carro = linea.getCarro();
        texto += " - EN CONSTRUCCIÓN\n";
        texto += " Pedido #" + linea.getOrden().getIdentificador() + ": " + carro.getNombre() + "\n";
        texto += " Ganancia: " + Economia.formatearDinero(carro.getGanancia()) + "\n\n";
        texto += " " + carro.getMotor().getNombre() + obtenerEstado(linea.estaMotorColocado()) + "\n";
        texto += " " + carro.getCarroceria().getNombre() + obtenerEstado(linea.estaCarroceriaColocada()) + "\n";

        if (carro.requiereLlantas()) {
            texto += " " + carro.getLlantas().getNombre() + obtenerEstado(linea.estanLlantasColocadas());
        } else {
            texto += " Llantas: no requiere";
        }

        return texto;
    }

    private String obtenerEstado(boolean colocado) {

        if (colocado) {
            return ": COLOCADO";
        }

        return ": falta";
    }

    private void actualizarBasurero() {

        Fabrica fabrica = juego.getFabricaActual();
        Basurero basurero = fabrica.getBasurero();

        etiquetaCantidadDesechados.setText("Materiales desechados: " + basurero.getCantidadDesechados());

        if (basurero.estaVacio()) {
            etiquetaUltimoDesechado.setText("Último: ninguno");
        } else {
            etiquetaUltimoDesechado.setText("Último: " + basurero.obtenerUltimoDesechado().getNombre());
        }

        etiquetaPerdidaBasurero.setText("Pérdida acumulada: " + Economia.formatearDinero(basurero.getPerdidaTotal()));

        Material seleccionado = fabrica.getCinta().obtenerMaterial(posicionSeleccionada);

        if (seleccionado == null || juego.estaFabricaFinalizada()) {
            botonDesechar.setText("Desechar material");
            botonDesechar.setEnabled(false);
        } else {
            botonDesechar.setText("Desechar (pérdida " + Economia.formatearDinero(seleccionado.calcularPerdidaPorDesecho()) + ")");
            botonDesechar.setEnabled(true);
        }
    }

    private void actualizarCinta() {

        Cinta_transportadora cinta = juego.getFabricaActual().getCinta();
        tituloCinta.setText("Cinta transportadora - " + cinta.getCapacidad() + " espacios (materiales: " + cinta.getCantidadMateriales() + ")");

        for (int i = 0; i < ESPACIOS_MAXIMOS; i++) {

            JButton boton = botonesMateriales.obtener(i);
            JLabel etiquetaValor = etiquetasValoresMateriales.obtener(i);

            boolean existe = i < cinta.getCapacidad();

            boton.setVisible(existe);
            etiquetaValor.setVisible(existe);

            Material material = cinta.obtenerMaterial(i);

            if (material == null) {
                boton.setText("(espacio libre)");
                boton.setEnabled(false);
                etiquetaValor.setText("");
            } else {
                boton.setText(material.getNombre());
                boton.setEnabled(!juego.estaFabricaFinalizada());

                etiquetaValor.setText("Valor: " + Economia.formatearDinero(material.getValor()));
            }

            if (i == posicionSeleccionada) {
                boton.setBackground(COLOR_AMARILLO);
            } else {
                boton.setBackground(COLOR_BLANCO);
            }
        }
    }
}
