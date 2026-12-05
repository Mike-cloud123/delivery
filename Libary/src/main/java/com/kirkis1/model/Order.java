package com.kirkis1.model;

import java.util.Objects;

public class Order {
    protected long id;
    protected String address;
    protected OrderStatus status;
    protected String courier;

    public Order (long id, String address){
        this.id = id;
        this.address = address;
        this.status = OrderStatus.NEW;
    }

    public void setStatus (OrderStatus newStatus){
        this.status=newStatus;
    }

    public void setCourier (String newCourier){
        this.courier= newCourier;
    }

    public long getId (){
        return id;
    }

    public String getAddress (){
        return address;
    }

    public OrderStatus getStatus (){
        return status;
    }

    public String getCourier (){
        return courier;
    }

    public int price (){
        return 200;
    }

    /*@Override
    public boolean equals(Object obj){
        if(this==obj){
            return true;
        }
        if(obj==null || getClass()!=obj.getClass()){
            return false;
        }
        Order order=(Order) obj;
        return id == order.getId();
    }*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()){
            return false;
        }
        Order order = (Order) o;
        return id == order.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }



    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", address='" + address + '\'' +
                ", status=" + status +
                ", courier='" + courier + '\'' +
                '}';
    }

}

