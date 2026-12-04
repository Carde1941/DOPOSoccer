package domain;

/**
 * Un jugador manejado por una persona. No decide nada solo: las teclas llegan
 * desde la pantalla.
 */
public class Humano implements Controlador {
    private static final long serialVersionUID = 1L;

    @Override
    public void decidir(Jugador propio, Partido partido, double segundos) {
        // la persona decide con el teclado, no hay nada que calcular.
    }

    @Override
    public boolean usaTeclado() {
        return true;
    }
}
