package kitchen.model;

public abstract class Counter implements Runnable {

    private String name;
    private String items[];
    private DaySales sales;

    private int totalBills = 0;
    private int itemsRejected = 0;
    private int amount = 0;


    Counter(String name, String[] items, DaySales sales){
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    abstract int extraCharge();

    public void run(){

        for(int i = 0 ; i < items.length ; i++){

            String item = items[i];

            try{
                
            int price = Menu.price(item) + extraCharge();

            Thread.sleep(50);

            int billNo = sales.issueBill(price);

            totalBills++;

            amount += price;

            System.out.println(String.format("B%02d", billNo) + " " + name +" " + item + " Rs. " + price );

            }catch(ItemUnavailableException e){

                itemsRejected++;

                System.out.println(getName() + " rejected: " + e.getMessage());
            }
            catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }

    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return totalBills;
    }

    public int getRejected() {
        return itemsRejected;
    }

    public int getAmount() {
        return amount;
    }

    
}
