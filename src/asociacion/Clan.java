package asociacion;

import java.util.ArrayList;

public class Clan {
    private String clanName;
    private String tipoClan;
    private ArrayList<Jugador> jugadores;

    public Clan(String clanName, String tipoClan) {
        this.clanName = clanName;
        this.tipoClan = tipoClan;
        this.jugadores = new ArrayList<>();
    }

    public void agregarJugador(Jugador jugador){
        this.jugadores.add(jugador);
    }
    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }
}
