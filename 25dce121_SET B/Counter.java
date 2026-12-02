package kitchen.model;



public abstract class Counter implements Runnable {

    String name;
    String[] items;
    DaySales sales;

    int bills = 0, rejected = 0, amount = 0;

    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    public abstract int extraCharge();

    public void run() {

        for (String item : items) {

            try {
                int price = Menu.price(item) + extraCharge();

                Thread.sleep(50);

                int no = sales.issueBill(price);

                bills++;
                amount += price;

                System.out.printf("B%02d %s %s Rs. %d%n",
                                  no, name, item, price);

            } catch (ItemUnavailableException e) {

                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());

            } catch (InterruptedException e) {
                return;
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