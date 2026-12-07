package UnitTesting;

import domain.model.Player;
import infrastructure.PlayerMemoryRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerRepositoryTest {

    @Test
    void saveAndFindPlayer() {

        PlayerMemoryRepository repository = new PlayerMemoryRepository();

        Player player = new Player( "CatNap" );

        repository.savePlayer( player );

        Player foundPlayer = repository.findPlayer( "CatNap" );

        assertNotNull( foundPlayer );

        assertEquals( "CatNap", foundPlayer.getPlayerName() );
    }
}
