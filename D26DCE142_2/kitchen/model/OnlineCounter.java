package kitchen.model;

public class OnlineCounter extends Counter {
    public OnlineCounter(DaySales daySales) {
        super("Online", new String[]{"Soup", "Pasta", "Burger", "Pizza"}, daySales);
    }

      @Override
    public int extraCharge(String item) {
        return 40;
    }
}