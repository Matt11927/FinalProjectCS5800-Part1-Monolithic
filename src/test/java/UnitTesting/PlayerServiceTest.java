package UnitTesting;

import application.PlayerService;
import domain.model.Player;
import infrastructure.InMemoryPlayerRepository;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerServiceTest {

    @Test
    void createAndRetrievePlayer() {

        PlayerService service =
                new PlayerService(
                        new InMemoryPlayerRepository()
                );

        service.createPlayer("Matthew");

        Player player =
                service.getPlayer("Matthew");

        assertNotNull(player);

        assertEquals(
                "Matthew",
                player.getPlayerName()
        );
    }
}