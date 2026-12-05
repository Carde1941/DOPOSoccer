package domain;

import java.util.Random;

/**
 * Máquina que juega al azar: cada cierto tiempo hace cualquier cosa sin mirar
 * el partido.
 */
public class Torpe extends Maquina {
    private static final long serialVersionUID = 1L;
    private static final double SEGUNDOS_POR_DECISION = 0.4;
    private static final int ACCIONES = 6;
    private final Random azar;

    /** Crea la máquina con azar de verdad. */
    public Torpe() {
        this(new Random());
    }

    /**
     * Crea la máquina con un azar escogido. Sirve en las pruebas para saber qué va
     * a hacer.
     *
     * @param azar de dónde saca los números al azar
     */
    public Torpe(Random azar) {
        this.azar = azar;
    }

    @Override
    public void jugar(Jugador propio, Partido partido) {
        switch (azar.nextInt(ACCIONES)) {
            case 0 -> propio.moverIzquierda();
            case 1 -> propio.moverDerecha();
            case 2 -> propio.detenerse();
            case 3 -> propio.saltar();
            case 4 -> propio.activarPoder();
            default -> propio.patear();
        }
    }

    @Override
    protected double getSegundosPorDecision(){
        return SEGUNDOS_POR_DECISION;
    }

}
