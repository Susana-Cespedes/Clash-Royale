package asociacion;

public class Jugador {
    private final String PLAYER_NAME;
    private final int PLAYER_TAG;
    private Clan playerClan;

    public Jugador(String PLAYER_NAME, int PLAYER_TAG) {
        this.PLAYER_NAME = PLAYER_NAME;
        this.PLAYER_TAG = PLAYER_TAG;
    }

    public String getPlayerName() {
        return PLAYER_NAME;
    }

}
