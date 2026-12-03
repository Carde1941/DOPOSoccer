package domain;

/**
 * Un partido que alguien ganó. El ganador se lleva más puntos que el perdedor.
 */
public class Victoria extends Resultado {
    private final Jugador ganador;
    private final Jugador perdedor;

    /**
     * Crea la victoria.
     *
     * @param ganador  el jugador que ganó
     * @param perdedor el jugador que perdió
     */
    public Victoria(Jugador ganador, Jugador perdedor) {
        this.ganador = ganador;
        this.perdedor = perdedor;
    }

    /**
     * Dice si ese jugador es el ganador.
     *
     * @param jugador el jugador
     * @return true si ganó
     */
    @Override
    public boolean gano(Jugador jugador) {
        return jugador == ganador;
    }

    /** Le da al ganador los puntos de ganar y al perdedor los de participar. */
    @Override
    public void repartirPuntos() {
        ganador.sumarPuntos(PUNTOS_GANADOR);
        perdedor.sumarPuntos(PUNTOS_PARTICIPACION);
    }
}