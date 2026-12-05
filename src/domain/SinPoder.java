package domain;

/**
 * El balón sin tiro de poder. Hace de poder vacío: no es de nadie, no golpea,
 * no cambia la gravedad y
 * nunca se acaba. Es el objeto nulo de {@link Poder}.
 */
public class SinPoder implements Poder {
    private static final long serialVersionUID = 1L;

    /** No hace nada: no tiene tiempo que descontar. */
    @Override
    public void actualizar(double segundos) {
        // objeto nulo: no tiene tiempo que descontar
    }

    /**
     * Nunca termina, porque no hay nada que se acabe.
     *
     * @return false
     */
    @Override
    public boolean haTerminado() {
        return false;
    }

    /**
     * No es de nadie.
     *
     * @param jugador el jugador
     * @return false
     */
    @Override
    public boolean esDe(Jugador jugador) {
        return false;
    }

    /**
     * No es un poder de verdad.
     *
     * @return false
     */
    @Override
    public boolean estaActivo() {
        return false;
    }

    /**
     * El balón cae normal.
     *
     * @return 1
     */
    @Override
    public double getFactorGravedad() {
        return 1;
    }

    /** No le hace nada al jugador. */
    @Override
    public void golpear(Jugador afectado, Partido partido) {
        // objeto nulo: sin poder no hay daño ni efecto.
    }

    /**
     * No lo lanzó nadie.
     *
     * @return una cadena vacía
     */
    @Override
    public String getNombreLanzador() {
        return "";
    }
}