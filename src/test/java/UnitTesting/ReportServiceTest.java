package UnitTesting;

import application.ReportService;
import domain.model.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReportServiceTest {

    @Test
    void generatesPlayerReport() {

        Player player =
                new Player("CatNap");

        player.addXP(100);
        player.addGold(50);

        ReportService service =
                new ReportService();

        String report =
                service.generatePlayerReport(
                        player
                );

        assertTrue(
                report.contains("CatNap")
        );
    }

}
