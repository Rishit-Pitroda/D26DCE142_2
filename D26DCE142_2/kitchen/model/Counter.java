package kitchen.model;

public abstract class Counter implements Runnable {
    private String name;
    private String[] items;
    private DaySales daySales;
    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales daySales) {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
    }

    public abstract int extraCharge(String item);

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge(item);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                int billNumber = daySales.issueBill(price);
                bills++;
                amount += price;
                System.out.println("B" + String.format("%02d", billNumber) + " " + name + " " + item + " Rs. " + price);
            } catch (ItemUnavailableException e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}