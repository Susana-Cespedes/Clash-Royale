package agregacion;

public class Agregacion {
    public static void main(String[] args) {
        // 1. Crear algunas cartas de forma independiente
        Carta montapuercos = new Carta("Montapuercos", 4);
        Carta flechas = new Carta("Flechas", 3);
        Carta esqueletos = new Carta("Esqueletos", 1);
        Carta caballero = new Carta("Caballero", 3);
        Carta mosquetera = new Carta("Mosquetera", 4);

        System.out.println("Cartas disponibles creadas de forma independiente:");
        System.out.println("- " + montapuercos);
        System.out.println("- " + flechas);
        System.out.println();

        // 2. Crear un mazo y agregarle cartas
        Mazo mazoAgresivo = new Mazo("Mazo Agresivo");
        mazoAgresivo.agregarCarta(montapuercos);
        mazoAgresivo.agregarCarta(flechas);
        mazoAgresivo.agregarCarta(caballero);
        mazoAgresivo.agregarCarta(mosquetera);
        System.out.println();
        mazoAgresivo.mostrarMazo();
        System.out.println();

        // 3. Crear otro mazo y reutilizar las mismas cartas (agregación)
        Mazo mazoDefensivo = new Mazo("Mazo Defensivo");
        mazoDefensivo.agregarCarta(esqueletos);
        mazoDefensivo.agregarCarta(flechas); // La carta 'Flechas' se comparte
        System.out.println();
        mazoDefensivo.mostrarMazo();
        System.out.println();

        // 4. Destruir el mazo agresivo
        mazoAgresivo.destruirMazo();
        System.out.println();

        // 5. Verificar que las cartas originales siguen existiendo
        System.out.println("Verificando que la carta 'Flechas' todavía existe:");
        System.out.println("- " + flechas.getNombre() + " con costo " + flechas.getCostoElixir() + " de elixir.");
        System.out.println();

        System.out.println("Verificando que el mazo defensivo aún tiene sus cartas:");
        mazoDefensivo.mostrarMazo();
    }

}

