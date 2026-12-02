package kitchen.app;

import kitchen.model.DaySales;
import kitchen.model.Counter;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales daySales = new DaySales();
        
        Counter[] counters = new Counter[] {
            new DineInCounter(daySales),
            new OnlineCounter(daySales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("---- Day Summary ----");

        for (Counter counter : counters) {
            System.out.println(counter.getName() + ": " + counter.getBills() + " bill(s), " + counter.getRejected() + " rejected, Rs. " + 
counter.getAmount());
        }
        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + (counters[0].getRejected() + counters[1].getRejected()));
        System.out.println("Day total: Rs. " + daySales.getTotalAmount());
    }
}