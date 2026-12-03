package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ResultadoTest {
    private Jugador izquierdo;
    private Jugador derecho;

    @BeforeEach
    public void prepararJugadores() {
        izquierdo = new Jugador(new Estadisticas());
        derecho = new Jugador(new Estadisticas());
    }

    @Test
    public void laVictoriaDeberiaDarleMasPuntosAlGanador() {
        Resultado victoria = new Victoria(izquierdo, derecho);
        victoria.repartirPuntos();
        assertTrue(victoria.gano(izquierdo));
        assertFalse(victoria.gano(derecho));
        assertEquals(100, izquierdo.getPuntos());
        assertEquals(25, derecho.getPuntos());
    }

    @Test
    public void enUnEmpateNadieDeberiaGanarYAmbosSumanLoMismo() {
        Resultado empate = new Empate(izquierdo, derecho);
        empate.repartirPuntos();
        assertFalse(empate.gano(izquierdo));
        assertFalse(empate.gano(derecho));
        assertEquals(25, izquierdo.getPuntos());
        assertEquals(25, derecho.getPuntos());
    }

    @Test
    public void porDefectoDeberiaGanarQuienTieneMasGoles() throws DOPOSoccerException {
        derecho.anotarGol();
        Resultado resultado = new PorGoles(3).decidirResultado(izquierdo, derecho);
        assertTrue(resultado.gano(derecho));
        assertFalse(resultado.gano(izquierdo));
    }

    @Test
    public void porDefectoDeberiaSerEmpateConLosMismosGoles() throws DOPOSoccerException {
        izquierdo.anotarGol();
        derecho.anotarGol();
        assertInstanceOf(Empate.class, new PorGoles(3).decidirResultado(izquierdo, derecho));
    }

    @Test
    public void elPartidoDeberiaRepartirLosPuntosDeSuResultadoAlTerminar() throws DOPOSoccerException {
        izquierdo.anotarGol();
        Partido partido = new Partido(izquierdo, derecho, new PorGoles(3));
        partido.terminar();
        assertEquals(100, izquierdo.getPuntos());
        assertEquals(25, derecho.getPuntos());
    }
}