package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SinPoderTest {
    private Jugador jugador;

    @BeforeEach
    public void prepararJugador() {
        jugador = new Jugador(new Estadisticas());
        jugador.colocar(300, 530);
    }

    @Test
    public void unBalonNuevoNoDeberiaTenerPoder() {
        Balon balon = new Balon(100, 100);
        assertFalse(balon.tienePoder());
        assertFalse(balon.getPoder().esDe(jugador));
    }

    @Test
    public void sinPoderNoDeberiaSerDeNadieNiCambiarLaGravedad() {
        SinPoder sinPoder = new SinPoder();
        sinPoder.actualizar(10);
        assertFalse(sinPoder.esDe(jugador));
        assertFalse(sinPoder.estaActivo());
        assertFalse(sinPoder.haTerminado());
        assertEquals(1, sinPoder.getFactorGravedad());
    }

    @Test
    public void sinPoderNoDeberiaHacerleDanoAlGolpear() {
        double vida = jugador.getVida();
        new SinPoder().golpear(jugador, null);
        assertEquals(vida, jugador.getVida());
    }

    @Test
    public void unJugadorNuevoNoDeberiaTenerEfectoActivo() {
        assertFalse(jugador.getEfecto().estaActivo());
    }

    @Test
    public void unEfectoRecibidoDeberiaEstarActivo() {
        assertTrue(new Electrocutado().estaActivo());
    }

    @Test
    public void elBalonDeberiaQuedarSinPoderAlQuitarlo() {
        Balon balon = new Balon(100, 100);
        balon.cargarPoder(new TiroPoder(jugador, 10, new SinEfecto(), 1));
        assertTrue(balon.tienePoder());
        balon.quitarPoder();
        assertFalse(balon.tienePoder());
        assertFalse(balon.getPoder().esDe(jugador));
    }
}