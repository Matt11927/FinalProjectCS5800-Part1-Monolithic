package UnitTesting;

import domain.model.Player;
import infrastructure.InMemoryPlayerRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerRepositoryTest {

    @Test
    void saveAndFindPlayer() {

        InMemoryPlayerRepository repository =
                new InMemoryPlayerRepository();

        Player player = new Player("CatNap");

        repository.savePlayer(player);

        Player foundPlayer =
                repository.findPlayer("CatNap");

        assertNotNull(foundPlayer);

        assertEquals(
                "CatNap",
                foundPlayer.getPlayerName()
        );
    }
}
