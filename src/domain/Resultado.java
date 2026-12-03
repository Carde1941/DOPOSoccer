package domain;

/**
 * Cómo terminó un partido: quién ganó y cuántos puntos se lleva cada uno. Cada
 * resultado sabe
 * repartir sus puntos, así nadie tiene que preguntar si hubo ganador.
 */
public abstract class Resultado {
    /** Los puntos que se lleva quien gana. */
    protected static final int PUNTOS_GANADOR = 100;
    /** Los puntos que se lleva quien juega y no gana. */
    protected static final int PUNTOS_PARTICIPACION = 25;

    /**
     * Dice si ese jugador ganó.
     *
     * @param jugador el jugador
     * @return true si ganó
     */
    public abstract boolean gano(Jugador jugador);

    /** Les suma a los jugadores los puntos que les tocan. */
    public abstract void repartirPuntos();
}