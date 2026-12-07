package UnitTesting;

import application.GameManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class GameManagerTest {

    @Test
    void onlyOneInstanceExists() {

        GameManager manager1 =
                GameManager.getInstance();

        GameManager manager2 =
                GameManager.getInstance();

        assertSame(manager1, manager2);
    }

}
