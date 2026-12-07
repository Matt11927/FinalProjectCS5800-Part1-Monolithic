package application;

import domain.model.Player;

public class ReportService {

    public String generatePlayerReport(
            Player player) {

        return "Player: " +
                player.getPlayerName() +
                ", XP: " +
                player.getXP() +
                ", Gold: " +
                player.getGold();
    }
}