package infrastructure;

import domain.model.Player;

public interface PlayerRepository {

    void savePlayer( Player player );

    Player findPlayer( String playerName );
}