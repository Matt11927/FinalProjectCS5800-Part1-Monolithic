package AcceptanceTesting;

import application.ReportService;
import domain.model.Player;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AC5GenerateReportTest {

    @Test
    void reportContainsPlayerInformation() {

        Player player =
                new Player("Matthew");

        player.addXP(100);
        player.addGold(50);

        ReportService service =
                new ReportService();

        String report =
                service.generatePlayerReport(
                        player
                );

        assertTrue(
                report.contains("Matthew")
        );
    }
}