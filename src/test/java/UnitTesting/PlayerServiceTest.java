package UnitTesting;

import application.PlayerService;
import domain.model.Player;
import infrastructure.PlayerMemoryRepository;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerServiceTest {

    @Test
    void createAndRetrievePlayer() {

        PlayerService service = new PlayerService( new PlayerMemoryRepository() );

        service.createPlayer( "CatNap" );

        Player player = service.getPlayer("CatNap");

        assertNotNull( player );

        assertEquals( "CatNap", player.getPlayerName() );
    }
}