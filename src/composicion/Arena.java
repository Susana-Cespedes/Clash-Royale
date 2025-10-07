package composicion;
import java.util.ArrayList;
import java.util.List;
// Contiene y es responsable del ciclo de vida de las Torres
public class Arena {
    private String nombre;
    // La lista de Torres se declara como un campo,
    // lo que representa que las Torres son una parte *esencial* de la Arena.
    private List<Torre> torres;

    // Constructor de la Arena.
    // Aquí es donde se crean las instancias de Torre (Composición).
    public Arena(String nombre) {
        this.nombre = nombre;
        System.out.println("\n🎉 Se inicia la Arena: " + this.nombre + ".");

        // INICIALIZACIÓN DE LAS PARTES (Composición)
        // Las Torres se crean *dentro* del constructor de la Arena.
        this.torres = new ArrayList<>();
        // 1 Torre del Rey central
        torres.add(new Torre("Rey", 5000));
        // 2 Torres de Corona laterales
        torres.add(new Torre("Corona", 3000));
        torres.add(new Torre("Corona", 3000));

        System.out.println("➡️ La Arena ahora tiene " + torres.size() + " Torres activas.");
    }

    // Método para simular el juego y mostrar las torres
    public void jugarBatalla() {
        System.out.println("\n⚔️ La batalla está activa en " + nombre + "!");
        System.out.println("Estado actual de las Torres:");
        for (Torre torre : torres) {
            torre.mostrarEstado();
        }
    }

    // Destructor (simulado): Muestra el concepto de que al desaparecer la Arena,
    // las Torres también dejan de ser accesibles/desaparecen.
    // En Java, esto se maneja automáticamente por el Garbage Collector (GC),
    // pero conceptualmente, la destrucción de la Arena implica la de las Torres.
    public void destruirArena() {
        // En una implementación real, no harías esto, el GC se encarga.
        // Pero conceptualmente, rompemos la referencia.
        this.torres = null;
        System.out.println("\n💥 La Arena '" + this.nombre + "' ha sido destruida.");
        System.out.println("❌ Sus Torres ya no existen/no tienen sentido fuera de ella.");
    }

    // El método finalize() está obsoleto y no se recomienda, pero se usaba para
    // simular la liberación de recursos antes de que el GC las recogiera.
    // El método destruirArena() es una mejor demostración conceptual.
}
