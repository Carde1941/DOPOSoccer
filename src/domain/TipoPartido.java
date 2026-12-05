package domain;

import java.io.*;

/**
 * La regla que decide cuándo termina el partido y qué se muestra debajo del
 * marcador.
 */
public abstract class TipoPartido implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Avanza el tiempo del partido. Por defecto el tiempo no importa.
     *
     * @param segundos cuánto tiempo pasó desde la última vez, en segundos
     */
    public void actualizar(double segundos) {
        // por defecto el tiempo no afecta el partido
    }

    /**
     * Avisa que alguien metió un gol, después de sumarlo y de poner el balón para
     * el saque. Por
     * defecto no hace nada; un tipo de partido puede usarlo para cambiar algo, por
     * ejemplo el
     * rival.
     *
     * @param partido  el partido donde pasó el gol
     * @param anotador el jugador que metió el gol
     */
    public void alAnotarGol(Partido partido, Jugador anotador) {
        // gancho: por defecto un gol no cambia nada más
    }

    /**
     * Decide cómo quedó el partido. Por defecto gana quien tenga más goles, y si
     * tienen los mismos
     * es empate. Un tipo de partido con otras reglas puede cambiarlo.
     *
     * @param izquierdo el jugador de la izquierda
     * @param derecho   el jugador de la derecha
     * @return el resultado
     */
    public Resultado decidirResultado(Jugador izquierdo, Jugador derecho) {
        if (izquierdo.getGoles() > derecho.getGoles()) {
            return new Victoria(izquierdo, derecho);
        }
        if (derecho.getGoles() > izquierdo.getGoles()) {
            return new Victoria(derecho, izquierdo);
        }
        return new Empate(izquierdo, derecho);
    }

    /**
     * Dice si el partido ya terminó con este marcador.
     *
     * @param golesIzquierdo los goles del jugador de la izquierda
     * @param golesDerecho   los goles del jugador de la derecha
     * @return true si terminó
     */
    public abstract boolean haTerminado(int golesIzquierdo, int golesDerecho);

    /**
     * El texto que va debajo del marcador.
     *
     * @param golesIzquierdo los goles del jugador de la izquierda
     * @param golesDerecho   los goles del jugador de la derecha
     * @return el texto
     */
    public abstract String getInformacion(int golesIzquierdo, int golesDerecho);
}
