package kitchen.model;

public class DineInCounter extends Counter {
    public DineInCounter(DaySales daySales) {
        super("Dine-in", new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, daySales);
    }

     @Override
    public int extraCharge(String item) {
        return 20;
    }
}