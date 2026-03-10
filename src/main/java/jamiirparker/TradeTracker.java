package jamiirparker;

public class TradeTracker {
    private String tickerSymbol;
    private int quantity;
    private double purchasePrice;
    private String brokerName;
    private boolean isActive;

    // Requirement: Constructor taking all fields
    public TradeTracker(String tickerSymbol, int quantity, double purchasePrice, String brokerName, boolean isActive) {
        // Requirement: Validation using IllegalArgumentException
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        if (purchasePrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        this.tickerSymbol = tickerSymbol;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.brokerName = brokerName;
        this.isActive = isActive;
    }

    // Requirement: Getters and Setters for all fields
    public String getTickerSymbol() { return tickerSymbol; }
    public void setTickerSymbol(String tickerSymbol) { this.tickerSymbol = tickerSymbol; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }

    public String getBrokerName() { return brokerName; }
    public void setBrokerName(String brokerName) { this.brokerName = brokerName; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    // Requirement: Custom Method 1 - Calculate Total Cost
    public double getTotalInvestmentValue() {
        return this.quantity * this.purchasePrice;
    }

    // Requirement: Custom Method 2 - Calculate Profit/Loss vs Current Price
    public double calculatePotentialProfit(double currentPrice) {
        if (currentPrice < 0) {
            throw new IllegalArgumentException("Current price cannot be negative.");
        }
        return (currentPrice - this.purchasePrice) * this.quantity;
    }
}

