package agregacion;
import java.util.ArrayList;
import java.util.List;


public class Mazo {
    private String nombre;
    private List<Carta> cartas;

    public Mazo(String nombre) {
        this.nombre = nombre;
        this.cartas = new ArrayList<>();
    }

    // Método para agregar una carta existente al mazo (agregación)
    public void agregarCarta(Carta carta) {
        if (cartas.size() < 8) { // Límite de cartas en un mazo de Clash Royale
            cartas.add(carta);
            System.out.println("Se agregó " + carta.getNombre() + " al mazo '" + this.nombre + "'.");
        } else {
            System.out.println("El mazo '" + this.nombre + "' ya está lleno.");
        }
    }

    // Método para mostrar las cartas del mazo
    public void mostrarMazo() {
        System.out.println("--- Mazo: " + this.nombre + " ---");
        for (Carta carta : cartas) {
            System.out.println("- " + carta);
        }
        System.out.println("--------------------");
    }

    // Método para simular la destrucción del mazo
    public void destruirMazo() {
        this.cartas = null; // Se eliminan las referencias, pero los objetos Carta persisten
        System.out.println("El mazo '" + this.nombre + "' ha sido destruido.");
    }
}
