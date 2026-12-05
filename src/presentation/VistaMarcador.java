package presentation;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Locale;

import domain.DOPOSoccer;
import domain.DOPOSoccerException;

/**
 * Dibuja la parte de arriba de la pantalla: el personaje, la vida y el poder de cada jugador, y en el
 * centro el marcador.
 */
public class VistaMarcador implements Vista {
    private static final Color CAJA = new Color(20, 10, 40, 215);
    private static final Color VACIO = new Color(60, 45, 90);
    private static final Color VIDA = new Color(80, 220, 110);
    private static final Font NOMBRE = Fuentes.juego(22f);
    private static final Font GOLES = Fuentes.juego(48f);
    private static final Font INFO = Fuentes.juego(18f);
    private static final Font ETIQUETA = Estilo.NORMAL.deriveFont(13f);
    private static final int ANCHO_LADO = 420;
    private static final int ANCHO_CENTRO = 220;
    private static final int MARGEN = 16;
    private static final int ALTO = 114;
    private static final Font ESTADO = Estilo.NORMAL.deriveFont(14f);

    @Override
    public void dibujar(Graphics2D g2, DOPOSoccer juego) {
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int ancho = (int) juego.getAnchoCancha();
        dibujarLado(g2, juego, DOPOSoccer.IZQUIERDO, MARGEN, Estilo.CIAN);
        dibujarLado(g2, juego, DOPOSoccer.DERECHO, ancho - MARGEN - ANCHO_LADO, Estilo.ROSADO);
        dibujarCentro(g2, juego, (ancho - ANCHO_CENTRO) / 2);
    }

    private void dibujarLado(Graphics2D g2, DOPOSoccer juego, int lado, int x, Color color) {
        String personaje = juego.getPersonaje(lado);
        caja(g2, x, MARGEN, ANCHO_LADO, ALTO, color);
        boolean izquierdo = lado == DOPOSoccer.IZQUIERDO;
        g2.setFont(NOMBRE);
        g2.setColor(Estilo.TEXTO);
        String nombre = personaje.toUpperCase(Locale.ROOT);
        int anchoNombre = g2.getFontMetrics().stringWidth(nombre);
        g2.drawString(nombre, izquierdo ? x + 18 : x + ANCHO_LADO - 18 - anchoNombre, MARGEN + 34);
        dibujarEstado(g2, juego, lado, personaje, izquierdo ? x + ANCHO_LADO - 18 : x + 18, izquierdo);

        double vida = juego.getVida(lado) / juego.getVidaMaxima(lado);
        double poder = juego.getProgresoPoder(lado);
        barra(g2, x + 18, MARGEN + 46, ANCHO_LADO - 36, 16, vida, VIDA, "VIDA", izquierdo);
        barra(g2, x + 18, MARGEN + 70, ANCHO_LADO - 36, 12, poder, poder >= 1 ? Estilo.AMARILLO : color, "PODER", izquierdo);
        dibujarProgreso(g2, juego, lado, x, izquierdo);
    }

    private void dibujarProgreso(Graphics2D g2, DOPOSoccer juego, int lado, int x, boolean izquierdo) {
        StringBuilder texto = new StringBuilder();
        try {
            for (String estadistica : juego.getEstadisticas()) {
                texto.append(estadistica).append(" ").append(juego.getNivel(lado, estadistica)).append("   ");
            }
        } catch (DOPOSoccerException e) {
            Log.record(e);
        }
        texto.append(juego.getPuntosAcumulados(lado)).append(" pts");
        g2.setFont(ETIQUETA);
        g2.setColor(Estilo.TEXTO);
        int anchoTexto = g2.getFontMetrics().stringWidth(texto.toString());
        g2.drawString(texto.toString(), izquierdo ? x + 18 : x + ANCHO_LADO - 18 - anchoTexto, MARGEN + 102);
    }

    /** Al otro lado del nombre: aturdido, el efecto que sufre, el aura activa o el poder listo con su tecla. */
    private void dibujarEstado(Graphics2D g2, DOPOSoccer juego, int lado, String personaje, int borde, boolean izquierdo) {
        String texto;
        Color color;
        String efecto = juego.getEfecto(lado);
        if (juego.estaAturdido(lado)) {
            texto = "ATURDIDO";
            color = Estilo.PELIGRO;
        } else if (juego.tieneEfecto(lado)) {
            texto = efecto.toUpperCase(Locale.ROOT);
            color = Estilo.PELIGRO;
        } else if (juego.tieneAura(lado)) {
            texto = "¡" + nombrePoder(juego, personaje).toUpperCase(Locale.ROOT) + "!";
            color = Apariencia.aura(personaje);
        } else if (juego.getProgresoPoder(lado) >= 1) {
            texto = juego.usaTeclado(lado) ? "PODER LISTO (" + teclaPoder(lado) + ")" : "PODER LISTO";
            color = Estilo.AMARILLO;
        } else {
            return;
        }
        g2.setFont(ESTADO);
        int anchoTexto = g2.getFontMetrics().stringWidth(texto);
        g2.setColor(color);
        g2.drawString(texto, izquierdo ? borde - anchoTexto : borde, MARGEN + 32);
    }

    private String nombrePoder(DOPOSoccer juego, String personaje) {
        try {
            return juego.getNombrePoder(personaje);
        } catch (DOPOSoccerException e) {
            Log.record(e);
            return "Poder";
        }
    }

    private String teclaPoder(int lado) {
        return Controles.de(lado).getTeclas().get(Controles.PODER);
    }

    private void dibujarCentro(Graphics2D g2, DOPOSoccer juego, int x) {
        caja(g2, x, MARGEN, ANCHO_CENTRO, ALTO, Estilo.AMARILLO);
        String marcador = juego.getGoles(DOPOSoccer.IZQUIERDO) + " - " + juego.getGoles(DOPOSoccer.DERECHO);
        centrado(g2, marcador, GOLES, Estilo.AMARILLO, x, ANCHO_CENTRO, MARGEN + 56);
        centrado(g2, juego.getInformacion().toUpperCase(Locale.ROOT), INFO, Estilo.TEXTO, x, ANCHO_CENTRO, MARGEN + 84);
    }

    private void barra(Graphics2D g2, int x, int y, int ancho, int alto, double progreso, Color color,
                       String etiqueta, boolean izquierdo) {
        double p = Math.max(0, Math.min(1, progreso));
        int lleno = (int) (ancho * p);
        g2.setColor(VACIO);
        g2.fillRoundRect(x, y, ancho, alto, alto, alto);
        g2.setColor(color);
        g2.fillRoundRect(izquierdo ? x : x + ancho - lleno, y, lleno, alto, alto, alto);
        g2.setColor(Estilo.CONTORNO);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(x, y, ancho, alto, alto, alto);
        g2.setFont(ETIQUETA);
        FontMetrics fm = g2.getFontMetrics();
        int texto = izquierdo ? x + ancho - fm.stringWidth(etiqueta) - 8 : x + 8;
        g2.setColor(Estilo.TEXTO);
        g2.drawString(etiqueta, texto, y + (alto + fm.getAscent()) / 2 - 2);
    }

    private void caja(Graphics2D g2, int x, int y, int ancho, int alto, Color borde) {
        g2.setColor(CAJA);
        g2.fillRoundRect(x, y, ancho, alto, 22, 22);
        g2.setColor(borde);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(x, y, ancho, alto, 22, 22);
    }

    private void centrado(Graphics2D g2, String texto, Font fuente, Color color, int x, int ancho, int y) {
        g2.setFont(fuente);
        int anchoTexto = g2.getFontMetrics().stringWidth(texto);
        g2.setColor(color);
        g2.drawString(texto, x + (ancho - anchoTexto) / 2, y);
    }
}