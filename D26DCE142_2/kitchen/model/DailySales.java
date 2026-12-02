package kitchen.model;

public class DaySales {
    private int billCount = 0;
    private int totalAmount = 0;

    public synchronized int issueBill(int amount) {
        billCount++;
        totalAmount += amount;
        return billCount;
    }

    public synchronized int getBillCount() {
        return billCount;
    }

    public synchronized int getTotalAmount() {
        return totalAmount;
    }
}