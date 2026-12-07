package UnitTesting;
import domain.model.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    void playerGainsXp() {
        Player player = new Player( "CatNap" );

        player.addXP( 100 );

        assertEquals( 100 , player.getXP() );
    }

    @Test
    void playerGainsGold() {
        Player player = new Player( "CatNap" );

        player.addGold( 50.0 );

        assertEquals( 50.0 , player.getGold() );
    }
}