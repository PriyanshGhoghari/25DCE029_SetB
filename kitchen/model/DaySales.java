package kitchen.model;

public class DaySales {
    
    private int BillCount = 0;
    private int DayAmount = 0;


    synchronized int issueBill(int amount){
        this.BillCount++;

        this.DayAmount += amount;


        return BillCount;
    }
    
    synchronized public int getBillCount(){
        return BillCount;
    }

    synchronized public int getTotal(){
        return DayAmount;
    }

}
