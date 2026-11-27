package com.kirkis1;

import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.*;

public class OrderBook {
    private List<Order> orders;
    private static long nextId = 1;
    private Map <Long, Order> byId;

    public OrderBook() {
        orders = new ArrayList<>();
        byId=new HashMap<>();
    }

    public boolean add(Order newOrder) {
        if (byId.containsKey(newOrder.getId())){
            return false;
        }
        this.orders.add(newOrder);
        this.byId.put(newOrder.getId(), newOrder);
        return true;
        /*if (find(newOrder.getId()) != null) {
            return false;
        }
        this.orders.add(newOrder);
        return true;*/
    }

    public int size() {
        return orders.size();
    }

    public Order find(long id) {
        return this.byId.get(id);
    }

    public boolean assign(long id, String courier) {
        Order order = find(id);
        if (order == null) {
            return false;
        }
        if (order.getStatus() != OrderStatus.NEW) {
            return false;
        }
        order.setCourier(courier);
        order.setStatus(OrderStatus.ASSIGNED);
        return true;

    }

    public boolean deliver(long id) {
        Order order = find(id);
        if (order == null) {
            return false;
        }
        if (order.getStatus() != OrderStatus.ASSIGNED) {
            return false;
        }
        order.setStatus(OrderStatus.DELIVERED);
        return true;
    }

    public int countByStatus(OrderStatus status) {
        return byStatus(status).size();
    }

    public List<Order> byStatus(OrderStatus status) {
        List<Order> ordersStatus = new ArrayList<>();
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getStatus() == status) {
                ordersStatus.add(orders.get(i));
            }
        }
        return ordersStatus;
    }

    public int countByCourier(String courier) {
        return byCourier(courier).size();
    }

    public List<Order> byCourier(String courier) {
        List<Order> orderCourier = new ArrayList<>();
        for (int i = 0; i < orders.size(); i++) {
            if (courier != null && courier.equals(orders.get(i).getCourier())) {
                orderCourier.add(orders.get(i));
            }
        }
        return orderCourier;
    }

    public String busiestCourier() {
        int max = 0;
        String max1 = null;
        for (int i = 0; i < orders.size(); i++) {
            if (countByCourier(orders.get(i).getCourier()) > max) {
                max = countByCourier(orders.get(i).getCourier());
                max1 = orders.get(i).getCourier();
            }
        }
        return max1;
    }

    public boolean remove(long id) {
        //this.byId.remove(id);


        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId() == id) {
                orders.remove(i);
                this.byId.remove(id);
                return true;
            }
        }
        return false;
    }


    public Order create(String address) {
        Order order = new Order(nextId, address);
        if (add(order)) {
            nextId++;
            return order;
        }
        return null;
    }

    public int removeDelivered (){
        int count = 0;
        Iterator <Order> it = orders.iterator();
        while (it.hasNext()){
            if (it.next().getStatus()==OrderStatus.DELIVERED){
                it.remove();
                count++;
            }
        }
        return count;

    }

    @Override
    public String toString() {
        return "OrderBook{" +
                "orders=" + orders +
                '}';
    }
}
