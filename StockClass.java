class Stock {
	
    // Data fields
    private String symbol;
    private String name;
    private double previousClosingPrice;
    private double currentPrice;
	
    // Constructor
    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }
 
    // Setters
    public void setPreviousClosingPrice(double price) {
        this.previousClosingPrice = price;
    }
    public void setCurrentPrice(double price) {
        this.currentPrice = price;
    }
	
    // Getters
    public String getSymbol() {
        return symbol;
    }
    public String getName() {
        return name;
    }
    public double getPreviousClosingPrice() {
        return previousClosingPrice;
    }
    public double getCurrentPrice() {
        return currentPrice;
    }

    // Method to calculate percentage change
    public double getChangePercent() {
        if (previousClosingPrice == 0) {
            return 0; // Avoid division by zero
        }
        return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
    }
}
 
class Main {
     public static void main(String[] args) 
     {
      Stock stock = new Stock("ORCL", "Oracle Corporation");
        stock.setPreviousClosingPrice(34.5);
        stock.setCurrentPrice(34.35);
        System.out.println("Stock: " + stock.getSymbol() + " - " + stock.getName());
        System.out.println("Previous Closing Price: $" + stock.getPreviousClosingPrice());
        System.out.println("Current Price: $" + stock.getCurrentPrice());
        System.out.printf("Change Percent: %.2f%%\n", stock.getChangePercent());
    }
}