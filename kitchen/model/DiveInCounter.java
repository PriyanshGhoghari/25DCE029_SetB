package kitchen.model;

public class DiveInCounter extends Counter{
    
    public DiveInCounter(String name, String[] items, DaySales sales){
        super("Dine-in",items,sales);
        
    }

    int extraCharge(){
        return 20;
    }
}   
