package presentation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import domain.DOPOSoccer;
import domain.DOPOSoccerException;

/**
 * La pantalla "Arma el picadito": cada jugador escoge su personaje y en el centro se escogen las
 * reglas del partido.
 */
public class PantallaPicadito extends PanelConFondo {
    private static final String JUGADOR_VS_JUGADOR = "Jugador vs Jugador";
    private static final String JUGADOR_VS_MAQUINA = "Jugador vs Máquina";
    private static final int CANTIDAD_INICIAL = 2;
    private static final List<String> MODALIDADES = List.of(JUGADOR_VS_JUGADOR, JUGADOR_VS_MAQUINA);
    private static final List<Lado> LADOS = List.of(new Lado(DOPOSoccer.DERECHO, "Derecha"),
        new Lado(DOPOSoccer.IZQUIERDO, "Izquierda"));
    private static final List<Resolucion> RESOLUCIONES = List.of(new Resolucion(800, 450),
        new Resolucion(1024, 576), new Resolucion(1280, 720));

    private DOPOSoccerGUI ventana;
    private TarjetaJugador jugador1;
    private TarjetaJugador jugador2;
    private Selector<String> modalidad;
    private Selector<String> maquina;
    private JLabel etiquetaMaquina;
    private Selector<Lado> ladoMaquina;
    private JLabel etiquetaLado;
    private Selector<String> tipo;
    private Selector<Cantidad> cantidad;
    private Selector<Resolucion> resolucion;
    private JLabel aviso;

    /**
     * Crea la pantalla.
     *
     * @param ventana la ventana principal del juego
     */
    public PantallaPicadito(DOPOSoccerGUI ventana) {
        super("DSFondo.png", true);
        this.ventana = ventana;
        setLayout(new BorderLayout(0, 6));
        setBorder(BorderFactory.createEmptyBorder(10, 16, 16, 16));
        add(new Titulo("Arma el picadito"), BorderLayout.NORTH);

        JPanel columnas = new JPanel(new GridBagLayout());
        columnas.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weighty = 1;
        c.insets = new Insets(0, 6, 0, 6);
        jugador1 = new TarjetaJugador("Jugador 1", 0, Estilo.CIAN, true, ventana, DOPOSoccer.IZQUIERDO);
        jugador2 = new TarjetaJugador("Jugador 2", 1, Estilo.ROSADO, false, ventana, DOPOSoccer.DERECHO);
        c.weightx = 1;
        columnas.add(jugador1, c);
        c.weightx = 1.25;
        columnas.add(prepararReglas(), c);
        c.weightx = 1;
        columnas.add(jugador2, c);
        add(columnas, BorderLayout.CENTER);
    }

    private JPanel prepararReglas() {
        PanelNeon reglas = new PanelNeon(Estilo.AMARILLO);
        reglas.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(1, 0, 0, 0);

        modalidad = new Selector<>(MODALIDADES);
        maquina = new Selector<>(ventana.getJuego().getMaquinas());
        ladoMaquina = new Selector<>(LADOS);
        tipo = new Selector<>(ventana.getJuego().getTiposPartido());
        cantidad = new Selector<>(cantidadesDe(tipo.getValor()));
        resolucion = new Selector<>(RESOLUCIONES);
        seleccionarCantidadInicial();
        resolucion.seleccionar(RESOLUCIONES.get(2));
        modalidad.alCambiar(this::revisarModalidad);
        tipo.alCambiar(() -> cantidad.setOpciones(cantidadesDe(tipo.getValor())));

        agregar(reglas, c, "Modalidad", modalidad);
        etiquetaMaquina = agregar(reglas, c, "Máquina", maquina);
        etiquetaLado = agregar(reglas, c, "Lado de la máquina", ladoMaquina);
        agregar(reglas, c, "Tipo de partido", tipo);
        agregar(reglas, c, "¿Cuánto dura?", cantidad);
        agregar(reglas, c, "Resolución", resolucion);

        aviso = new JLabel(" ", SwingConstants.CENTER);
        aviso.setFont(Estilo.NORMAL.deriveFont(12f));
        aviso.setForeground(new Color(255, 140, 140));
        reglas.add(aviso, c);

        BotonJuego aLaCancha = new BotonJuego("¡A la cancha!", Estilo.AMARILLO);
        aLaCancha.setPreferredSize(new Dimension(240, 50));
        aLaCancha.addActionListener(e -> jugar());
        c.fill = GridBagConstraints.NONE;
        reglas.add(aLaCancha, c);

        BotonJuego volver = new BotonJuego("Volver", Estilo.CIAN);
        volver.setPreferredSize(new Dimension(130, 34));
        volver.setFont(Estilo.BOTON.deriveFont(14f));
        volver.addActionListener(e -> ventana.mostrar(DOPOSoccerGUI.MENU));
        reglas.add(volver, c);
        revisarModalidad();
        return reglas;
    }

    private JLabel agregar(JPanel panel, GridBagConstraints c, String nombre, Selector<?> selector) {
        JLabel etiqueta = new JLabel(nombre.toUpperCase(Locale.ROOT), SwingConstants.CENTER);
        etiqueta.setFont(Estilo.NORMAL.deriveFont(12f));
        etiqueta.setForeground(Estilo.CIAN);
        panel.add(etiqueta, c);
        panel.add(selector, c);
        return etiqueta;
    }

    private void revisarModalidad() {
        boolean contraMaquina = esContraMaquina();
        etiquetaMaquina.setVisible(contraMaquina);
        maquina.setVisible(contraMaquina);
        etiquetaLado.setVisible(contraMaquina);
        ladoMaquina.setVisible(contraMaquina);
        revalidate();
        repaint();
    }

    private boolean esContraMaquina() {
        return JUGADOR_VS_MAQUINA.equals(modalidad.getValor());
    }

    private void seleccionarCantidadInicial() {
        for (Cantidad opcion : cantidadesDe(tipo.getValor())) {
            if (opcion.valor() == CANTIDAD_INICIAL) {
                cantidad.seleccionar(opcion);
            }
        }
    }

    private List<Cantidad> cantidadesDe(String tipoPartido) {
        List<Cantidad> cantidades = new ArrayList<>();
        try {
            for (int valor : ventana.getJuego().getCantidades(tipoPartido)) {
                cantidades.add(new Cantidad(valor, ventana.getJuego().describirCantidad(tipoPartido, valor)));
            }
        } catch (DOPOSoccerException e) {
            Log.record(e);
        }
        return cantidades;
    }

    private void jugar() {
        ConfiguracionPartido configuracion = ventana.getConfiguracion();
        configuracion.conPersonajes(jugador1.getPersonaje(), jugador2.getPersonaje()).conResolucion(resolucion.getValor().ancho(), resolucion.getValor().alto());
        configuracion.conTipo(tipo.getValor(), cantidad.getValor().valor());
        if (esContraMaquina()) {
            configuracion.conMaquina(ladoMaquina.getValor().valor(), maquina.getValor());
        } else {
            configuracion.sinMaquina();
        }
        try {
            ventana.iniciarPartido();
        } catch (DOPOSoccerException e) {
            aviso.setText(e.getMessage());
            Log.record(e);
        }
    }

    /** Una cantidad con el texto que se muestra, por ejemplo "2 minutos". */
    private record Cantidad(int valor, String texto) {
        @Override
        public String toString() {
            return texto;
        }
    }

    /** El lado de la cancha donde juega la máquina. */
    private record Lado(int valor, String nombre) {
        @Override
        public String toString() {
            return nombre;
        }
    }

    private record Resolucion(int ancho, int alto) {
        @Override
        public String toString() {
            return ancho + " x " + alto;
        }
    }
}