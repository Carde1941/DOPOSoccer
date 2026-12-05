package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReemplazoTest {
    private static final double MARGEN = 0.0001;
    private static final double PASO = 0.01;

    private Jugador izquierdo;
    private Jugador derecho;
    private Jugador retador;

    @BeforeEach
    public void prepararJugadores() {
        izquierdo = new Jugador(new Estadisticas());
        derecho = new Jugador(new Estadisticas());
        retador = new Jugador(new Estadisticas());
    }

    private void golEnArcoDerecho(Partido partido) {
        partido.getBalon().reiniciar(partido.getCancha().getAncho() - 60, 500);
        partido.actualizar(PASO);
    }

    /**
     * Tipo de partido de prueba: cada gol del izquierdo cambia al rival por el
     * retador.
     */
    private class CambiaRivalAlAnotar extends TipoPartido {
        private static final long serialVersionUID = 1L;
        private Jugador ultimoAnotador;

        @Override
        public void alAnotarGol(Partido partido, Jugador anotador) {
            ultimoAnotador = anotador;
            partido.reemplazar(partido.rivalDe(anotador), retador);
        }

        @Override
        public boolean haTerminado(int golesIzquierdo, int golesDerecho) {
            return false;
        }

        @Override
        public String getInformacion(int golesIzquierdo, int golesDerecho) {
            return "";
        }
    }

    @Test
    public void deberiaPonerAlEntranteEnElLugarDelSaliente() throws DOPOSoccerException {
        Partido partido = new Partido(izquierdo, derecho, new PorGoles(3));
        double xDerecho = derecho.getX();
        partido.reemplazar(derecho, retador);
        assertSame(retador, partido.getJugadorDerecho());
        assertSame(retador, partido.rivalDe(izquierdo));
        assertEquals(xDerecho, retador.getX(), MARGEN);
    }

    @Test
    public void deberiaHacerElSaqueAlReemplazar() throws DOPOSoccerException {
        Partido partido = new Partido(izquierdo, derecho, new PorGoles(3));
        partido.getBalon().reiniciar(100, 100);
        partido.reemplazar(izquierdo, retador);
        assertSame(retador, partido.getJugadorIzquierdo());
        assertEquals(partido.getCancha().getAncho() / 2, partido.getBalon().getX(), MARGEN);
    }

    @Test
    public void noDeberiaReemplazarAQuienNoEstaEnElPartido() throws DOPOSoccerException {
        Partido partido = new Partido(izquierdo, derecho, new PorGoles(3));
        assertThrows(IllegalArgumentException.class, () -> partido.reemplazar(retador, izquierdo));
    }

    @Test
    public void deberiaAvisarleAlTipoDePartidoQuienAnoto() {
        CambiaRivalAlAnotar tipo = new CambiaRivalAlAnotar();
        Partido partido = new Partido(izquierdo, derecho, tipo);
        golEnArcoDerecho(partido);
        assertSame(izquierdo, tipo.ultimoAnotador);
        assertEquals(1, izquierdo.getGoles());
    }

    @Test
    public void elTipoDePartidoDeberiaPoderCambiarAlRivalTrasUnGol() {
        Partido partido = new Partido(izquierdo, derecho, new CambiaRivalAlAnotar());
        golEnArcoDerecho(partido);
        assertSame(retador, partido.getJugadorDerecho());
        assertEquals(0, retador.getGoles());
    }
}