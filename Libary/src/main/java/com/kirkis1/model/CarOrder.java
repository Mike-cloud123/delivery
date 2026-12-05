package com.kirkis1.model;

public class CarOrder extends Order {
    private int km;

    public  CarOrder (long id, String address, int km) {
        super(id, address);
        this.km = km;
    }

    public int getKm() {
        return km;
    }

    @Override
    public int price (){
        return 300+25*km;
    }

    @Override
    public String toString() {
        return "CarOrder{" +
                "id=" + id +
                ", address='" + address + '\'' +
                ", status=" + status +
                ", courier='" + courier + '\'' +
                ", km=" + km +
                '}';
    }
}
