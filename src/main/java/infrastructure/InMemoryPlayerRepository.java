package infrastructure;

import domain.model.Player;

import java.util.HashMap;
import java.util.Map;

public class InMemoryPlayerRepository
        implements PlayerRepository {

    private final Map<String, Player> players =
            new HashMap<>();

    @Override
    public void savePlayer(Player player) {
        players.put(
                player.getPlayerName(),
                player
        );
    }

    @Override
    public Player findPlayer(String playerName) {
        return players.get(playerName);
    }
}
