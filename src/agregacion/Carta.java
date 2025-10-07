package agregacion;

public class Carta {
    private String nombre;
    private int costoElixir;

    public Carta(String nombre, int costoElixir) {
        this.nombre = nombre;
        this.costoElixir = costoElixir;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCostoElixir() {
        return costoElixir;
    }

    @Override
    public String toString() {
        return nombre + " (" + costoElixir + " de Elixir)";
    }


}
