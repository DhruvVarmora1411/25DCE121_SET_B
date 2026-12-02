package kitchen.app;

import kitchen.model.*;


public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        DaySales s = new DaySales();

        String[] a = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] b = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] c = {
            new DineInCounter(a, s),
            new OnlineCounter(b, s)
        };

        Thread t1 = new Thread(c[0], c[0].getName());
        Thread t2 = new Thread(c[1], c[1].getName());

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        int rejected = 0;

        System.out.println("---- Day summary ----");

        for (Counter x : c) {

            System.out.println(x.getName() + ": "
                + x.getBills() + " bill(s), "
                + x.getRejected() + " rejected, Rs. "
                + x.getAmount());

            rejected += x.getRejected();
        }

        System.out.println("Total bills: " + s.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + s.getTotal());
    }
}