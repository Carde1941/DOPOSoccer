package domain;
import java.io.Serializable;

/**
 * Lo que puede llevar encima el balón: un tiro de poder de verdad o nada. El balón siempre tiene uno,
 * así nunca hay que preguntar si es null.
 */
public interface Poder extends Serializable{
    
    /**
     * Descuenta el tiempo que le queda.

     *
     * @param segundos cuánto tiempo pasó desde la última vez, en segundos
     */
    void actualizar(double segundos);

    /**
     * Dice si el poder ya se acabó.
     *
     * @return true si se acabó
     */
    boolean haTerminado();

    /**
     * Dice si el poder lo lanzó ese jugador.
     *
     * @param jugador el jugador
     * @return true si es suyo
     */
    boolean esDe(Jugador jugador);

    /**
     * Dice si es un poder de verdad, que golpea y se dibuja.
     *
     * @return true si el balón lleva un tiro de poder
     */
    boolean estaActivo();

    /**
     * Cuánto le afecta la gravedad al balón mientras dura.
     *
     * @return 1 si cae normal, 0 si va recto
     */
    double getFactorGravedad();

    /**
     * Le hace al jugador golpeado el daño y le deja el efecto.
     *
     * @param afectado el jugador que golpeó el balón
     * @param partido el partido donde pasa
     */
    void golpear(Jugador afectado, Partido partido);

    /**
     * El nombre del personaje que lanzó el poder.
     *
     * @return el nombre, o una cadena vacía si no hay poder
     */
    String getNombreLanzador();
}