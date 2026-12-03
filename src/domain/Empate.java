package domain;

/**
 * Un partido sin ganador. Es el objeto nulo de {@link Resultado}: nadie ganó y
 * los dos se llevan los
 * puntos de participar.
 */
public class Empate extends Resultado {
    private final Jugador uno;
    private final Jugador otro;

    /**
     * Crea el empate.
     *
     * @param uno  uno de los jugadores
     * @param otro el otro jugador
     */
    public Empate(Jugador uno, Jugador otro) {
        this.uno = uno;
        this.otro = otro;
    }

    /**
     * En un empate nadie gana.
     *
     * @param jugador el jugador
     * @return false
     */
    @Override
    public boolean gano(Jugador jugador) {
        return false;
    }

    /** Les da a los dos los puntos de participar. */
    @Override
    public void repartirPuntos() {
        uno.sumarPuntos(PUNTOS_PARTICIPACION);
        otro.sumarPuntos(PUNTOS_PARTICIPACION);
    }
}