package composicion;

// No tiene sentido que exista sin una Arena
public class Torre {
    private String nombre;
    private int vida;
    private String tipo; // Rey o Corona

    // Constructor para inicializar la torre
    public Torre(String tipo, int vida) {
        this.tipo = tipo;
        // Asignamos un nombre basado en el tipo
        this.nombre = (tipo.equals("Rey") ? "Torre del Rey" : "Torre de Corona");
        this.vida = vida;
        System.out.println("✅ Torre creada: " + this.nombre + " (" + this.tipo + ")");
    }

    // Método simple para mostrar el estado de la torre
    public void mostrarEstado() {
        System.out.println("   - " + nombre + " [" + tipo + "]: " + vida + " PV.");
    }

    // Opcional: Para verificar que la torre existe
    @Override
    public String toString() {
        return nombre;
    }
}
