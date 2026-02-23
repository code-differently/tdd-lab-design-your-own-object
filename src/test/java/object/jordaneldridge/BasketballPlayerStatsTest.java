package object.jordaneldridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BasketballPlayerStatsTest {

    @Test
    void constructor_createsObjectWithValidValues() {
        // Arrange & Act
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Lockdown Legends", 10, 5, 3
        );

        // Assert
        assertEquals(23, player.getPlayerId());
        assertEquals("Jordan", player.getFirstName());
        assertEquals("Eldridge", player.getLastName());
        assertEquals("Lockdown Legends", player.getTeam());
        assertEquals(10, player.getPoints());
        assertEquals(5, player.getRebounds());
        assertEquals(3, player.getAssists());
    }

    @Test
    void constructor_throwsWhenStatsAreNegative() {
        // Arrange + Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new BasketballPlayerStats(1, "A", "B", "Team", -1, 0, 0)
        );
    }

    @Test
    void setPoints_updatesPoints() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                1, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        player.setPoints(25);

        // Assert
        assertEquals(25, player.getPoints());
    }

    @Test
    void setPoints_throwsWhenNegative() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                1, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> player.setPoints(-5));
    }

    @Test
    void setRebounds_updatesRebounds() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                1, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        player.setRebounds(12);

        // Assert
        assertEquals(12, player.getRebounds());
    }

    @Test
    void setRebounds_throwsWhenNegative() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                1, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> player.setRebounds(-1));
    }

    @Test
    void setAssists_updatesAssists() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                1, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        player.setAssists(7);

        // Assert
        assertEquals(7, player.getAssists());
    }

    @Test
    void setAssists_throwsWhenNegative() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                1, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> player.setAssists(-2));
    }

    @Test
    void recordGame_increasesTotalsCorrectly() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 10, 5, 3
        );

        // Act
        player.recordGame(12, 7, 4);

        // Assert
        assertEquals(22, player.getPoints());
        assertEquals(12, player.getRebounds());
        assertEquals(7, player.getAssists());
    }

    @Test
    void recordGame_withZeros_doesNotChangeTotals() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 10, 5, 3
        );

        // Act
        player.recordGame(0, 0, 0);

        // Assert
        assertEquals(10, player.getPoints());
        assertEquals(5, player.getRebounds());
        assertEquals(3, player.getAssists());
    }

    @Test
    void recordGame_throwsWhenAnyInputIsNegative() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 10, 5, 3
        );

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> player.recordGame(-1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> player.recordGame(0, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> player.recordGame(0, 0, -1));
    }

    // ----------------------------
    // NEW: calculatePointsPerGame()
    // ----------------------------

    @Test
    void calculatePointsPerGame_returnsCorrectDouble() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        player.recordGame(10, 1, 1);
        player.recordGame(20, 2, 2);
        player.recordGame(30, 3, 3);

        double ppg = player.calculatePointsPerGame();

        // Assert
        assertEquals(20.0, ppg);
    }

    @Test
    void calculatePointsPerGame_oneGame_returnsThatGamesPoints() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        player.recordGame(18, 2, 1);

        // Assert
        assertEquals(18.0, player.calculatePointsPerGame());
    }

    @Test
    void calculatePointsPerGame_throwsWhenNoGamesRecorded() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act + Assert
        assertThrows(IllegalStateException.class, player::calculatePointsPerGame);
    }



    @Test
    void getGameBreakdown_returnsNoGamesRecordedMessage_whenEmpty() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        String breakdown = player.getGameBreakdown();

        // Assert
        assertEquals("No games recorded.", breakdown);
    }

    @Test
    void getGameBreakdown_listsEachGameInOrder() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Team", 0, 0, 0
        );

        // Act
        player.recordGame(20, 5, 3);
        player.recordGame(15, 7, 4);

        String breakdown = player.getGameBreakdown();

        // Assert
        assertTrue(breakdown.contains("Game 1: 20 PTS, 5 REB, 3 AST"));
        assertTrue(breakdown.contains("Game 2: 15 PTS, 7 REB, 4 AST"));
    }

    @Test
    void getSummary_returnsFormattedString() {
        // Arrange
        BasketballPlayerStats player = new BasketballPlayerStats(
                23, "Jordan", "Eldridge", "Lockdown Legends", 22, 7, 5
        );

        // Act
        String summary = player.getSummary();

        // Assert
        assertEquals(
                "Jordan Eldridge (Lockdown Legends): 22 PTS, 7 REB, 5 AST",
                summary
        );
    }
}