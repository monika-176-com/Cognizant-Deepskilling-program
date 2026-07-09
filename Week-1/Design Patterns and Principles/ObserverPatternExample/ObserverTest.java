package ObserverPatternExample;

public class ObserverTest {

    public static void main(String[] args) {

        StockMarket market = new StockMarket();

        Observer mobile = new MobileApp();
        Observer web = new WebApp();

        market.registerObserver(mobile);
        market.registerObserver(web);

        System.out.println("Stock Price Changed:");

        market.setStockPrice("TCS", 3850.75);

        System.out.println();

        market.removeObserver(web);

        System.out.println("After Removing Web Observer:");

        market.setStockPrice("Infosys", 1620.50);
    }
}
