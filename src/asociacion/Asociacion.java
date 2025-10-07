package asociacion;

public class Asociacion {
    public static void main(String[] args) {

        Jugador player1 = new Jugador ("Susana",123);
        Jugador player2 = new Jugador ("Juan",456);

        Clan clan1 = new Clan ("Fahrenheit", "Solo por invitacion");

        clan1.agregarJugador(player1);
        clan1.agregarJugador(player2);

        for(Jugador jugador : clan1.getJugadores()){
            System.out.println(jugador.getPlayerName());;
        }

    }
}
