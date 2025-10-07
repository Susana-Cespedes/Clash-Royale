package dependencia;

public class Dependencia {
    public static void main(String[] args) {
        // 1. Crear las instancias de las clases

        // Se crea el Jugador
        Jugador pepe = new Jugador("Pepe");

        // Se crean las Cartas (existen independientemente del Jugador)
        Carta montapuercos = new Carta("Montapuercos");
        Carta flechas = new Carta("Flechas");

        System.out.println("🎮 La partida ha comenzado.");

        // 2. USO: El Jugador depende de una Carta para realizar la jugada.

        // El Jugador 'pepe' usa la Carta 'montapuercos'
        pepe.usarCarta(montapuercos);

        // Más tarde, el mismo Jugador usa otra Carta
        pepe.usarCarta(flechas);

        // Un Jugador puede usar cualquier Carta que se le pase,
        // demostrando la naturaleza temporal y de parámetro de la dependencia.

        System.out.println("✨ Fin de la demostración.");

    }
}
