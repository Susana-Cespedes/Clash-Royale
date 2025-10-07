package dependencia;

public class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Método que implementa la relación de DEPENDENCIA.
     * El Jugador depende de la Carta (que se recibe como parámetro)
     * para ejecutar la acción de usarla.
     * La Carta existe fuera y antes de la ejecución de este método.
     */
    public void usarCarta(Carta carta) {
        // La acción del Jugador depende de la existencia de la Carta
        System.out.println("⚔️ Jugador " + this.nombre + " usó la carta " + carta.getNombre() + " en batalla.");
    }
}
