package composicion;

public class Composicion {
    public static void main(String[] args) {
        // 1. CREACIÓN: Se crea la Arena, y automáticamente se crean sus Torres.
        Arena picoHelado = new Arena("Pico Helado");

        // 2. USO: Se usa la Arena y sus partes internas (Torres).
        picoHelado.jugarBatalla();

        // 3. DESTRUCCIÓN: Al "destruir" la Arena, sus Torres también "desaparecen".
        // La variable 'picoHelado' ya no apunta al objeto Arena.
        picoHelado.destruirArena();

        // picoHelado = null; // Esto haría que el objeto Arena sea elegible para el GC.

        // Si intentáramos acceder a una torre después de la destrucción,
        // obtendríamos un error (NullPointerException si se intenta jugarBatalla
        // después de llamar a destruirArena).

    }
}
