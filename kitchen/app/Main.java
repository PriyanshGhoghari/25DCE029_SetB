package kitchen.app;

import kitchen.model.*;

public class Main {
    
    public static void main(String[] args) {
        
        DaySales Shared = new DaySales();

        String[] DineItems = {"Pizza","Soup","Sushi","Pasta"};
        String[] OnlineItems = {"Soup","Pasta","Burger","Pizza"};

        DiveInCounter Dine = new DiveInCounter("Dine-in",DineItems,Shared);
        OnlineCounter Online = new OnlineCounter("Online",OnlineItems,Shared);

        Thread t1 = new Thread(Dine);
        Thread t2 = new Thread(Online);

        t1.start();
        t2.start();

        try{
        t1.join();
        t2.join();
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }

        System.out.println("---- Day Summary ----");

        System.out.println(Dine.getName() + ": " + Dine.getBills() + " bill(s), " + Dine.getRejected() + " rejected, " + "Rs. " + Dine.getAmount());
        System.out.println(Online.getName() + ": " + Online.getBills() + " bill(s), " + Online.getRejected() + " rejected, " + "Rs. " + Online.getAmount());

        System.out.println("Total Bills: " + Shared.getBillCount());
        System.out.println("Rejected: " + (Dine.getRejected() + Online.getRejected()));
        System.out.println("Day Total: Rs. " + Shared.getTotal());
    }
}
