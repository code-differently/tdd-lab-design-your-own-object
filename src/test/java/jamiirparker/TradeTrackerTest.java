package jamiirparker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeTrackerTest {

    @Test
    void constructor_HappyPath_SetsAllFields() {
        // Arrange & Act
        TradeTracker trade = new TradeTracker("AAPL", 10, 150.0, "E-Trade", true);

        // Assert
        assertEquals("AAPL", trade.getTickerSymbol());
        assertEquals(10, trade.getQuantity());
        assertTrue(trade.isActive());
    }

    @Test
    void constructor_InvalidQuantity_ThrowsException() {
        // Arrange, Act & Assert (Requirement: assertThrows)
        assertThrows(IllegalArgumentException.class, () -> {
            new TradeTracker("AAPL", 0, 150.0, "E-Trade", true);
        });
    }

    @Test
    void gettersAndSetters_WorkCorrectly() {
        // Arrange
        TradeTracker trade = new TradeTracker("TSLA", 5, 100.0, "Robinhood", true);

        // Act
        trade.setTickerSymbol("MSFT");
        trade.setQuantity(20);

        // Assert
        assertEquals("MSFT", trade.getTickerSymbol());
        assertEquals(20, trade.getQuantity());
    }

    @Test
    void getTotalInvestmentValue_ReturnsCorrectProduct() {
        // Arrange
        TradeTracker trade = new TradeTracker("BTC", 2, 50000.0, "Coinbase", true);

        // Act
        double total = trade.getTotalInvestmentValue();

        // Assert
        assertEquals(100000.0, total);
    }

    @Test
    void calculatePotentialProfit_ReturnsCorrectDifference() {
        // Arrange
        TradeTracker trade = new TradeTracker("ETH", 10, 2000.0, "Kraken", true);

        // Act
        double profit = trade.calculatePotentialProfit(2500.0); // $500 profit per unit * 10

        // Assert
        assertEquals(5000.0, profit);
    }
    @Test
        void calculatePurchasePrice(){
        TradeTracker trade = new TradeTracker("ETH", 10, 2000.0, "Kraken", true);

        assertEquals(2000.0,        trade.getPurchasePrice());





    }  @Test
    void calculatesetPrice(){
        TradeTracker trade = new TradeTracker("ETH", 10, 2000.0, "Kraken", true);
        trade.setPurchasePrice(50);
        assertEquals(50,        trade.getPurchasePrice());





    }
    @Test
    void calculateBrokerName(){
        TradeTracker trade = new TradeTracker("ETH", 10, 2000.0, "Kraken", true);
        trade.setBrokerName("Bill");
        assertEquals("Bill",        trade.getBrokerName());





    }

    @Test
    void calculatesetactive(){
        TradeTracker trade = new TradeTracker("ETH", 10, 2000.0, "Kraken", true);
        trade.setActive(true);
        assertEquals(true,        trade.isActive());





    }


    }

