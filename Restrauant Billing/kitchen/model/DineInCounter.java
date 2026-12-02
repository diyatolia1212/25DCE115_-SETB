package kitchen.model;

import kitchen.model.Counter;

public class DineInCounter extends Counter {

    public DineInCounter(String[] items, DaySales sales) {
        super(name: "Dine-in", items,sales);
    }
    @Override 
    public int extraCharge() {
        return 20;
    }
}










    

   
