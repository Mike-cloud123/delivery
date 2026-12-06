package com.kirkis1.model;

public class ExpressOrder extends Order {
    public ExpressOrder(long id, String address){
        super(id,address);
    }
    @Override
    public int price(){
        return super.price()+150;
    }

    @Override
    public String toString() {
        return super.toString()+" срочный";
    }
}
