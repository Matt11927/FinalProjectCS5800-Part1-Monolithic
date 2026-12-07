package application;

import domain.model.Player;
import infrastructure.PlayerRepository;

public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public void createPlayer(String playerName) {

        Player player = new Player(playerName);

        playerRepository.savePlayer(player);
    }

    public Player getPlayer(String playerName) {

        return playerRepository.findPlayer(
                playerName
        );
    }
}