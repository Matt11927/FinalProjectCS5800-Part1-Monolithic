package application;

import domain.model.Player;

public class ReportService {

    public String generatePlayerReport( Player player ) {
        return "Player Name: " + player.getPlayerName()
                + "\n Player Experience: " + player.getXP()
                + "\n Player Gold: " + player.getGold();
    }

}