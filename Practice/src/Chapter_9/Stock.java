package Chapter_9;

public class Stock {
    public static void main(String[] args) {
        Stock object = new Stock("ORCL", "Oracle Corporation");
        object.previousClosingPrice = 34.5;
        object.currentPrice = 34.35;
        System.out.println(object.getChangePercent());
    }
    String symbol;
    String name;
    double previousClosingPrice;
    double currentPrice;
    Stock(String stockSymbol, String stockName){
        symbol = stockSymbol;
        name = stockName;
    }
    double getChangePercent(){
        return (((currentPrice - previousClosingPrice)/previousClosingPrice)*100);
    }
}
