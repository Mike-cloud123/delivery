package com.kirkis1;

import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.*;

public class OrderBook {
    private List<Order> orders;
    private static long nextId = 1;
    private Map<Long, Order> byId;

    public OrderBook() {
        orders = new ArrayList<>();
        byId = new HashMap<>();
    }

    public boolean add(Order newOrder) {
        if (byId.containsKey(newOrder.getId())) {
            return false;
        }
        this.orders.add(newOrder);
        this.byId.put(newOrder.getId(), newOrder);
        return true;
    }

    public int size() {
        //return orders.size();
        return byId.size();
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
        /*for (int i = 0; i < byId.values(); i++) {
            if (orders.get(i).getStatus() == status) {
                ordersStatus.add(orders.get(i));
            }
        }*/
        for (Order order : orders) {
            if (order.getStatus() == status) {
                ordersStatus.add(order);
            }
        }
        return ordersStatus;
    }

    public int countByCourier(String courier) {
        return byCourier(courier).size();
    }

    public List<Order> byCourier(String courier) {
        List<Order> orderCourier = new ArrayList<>();
        /*for (int i = 0; i < orders.size(); i++) {
            if (courier != null && courier.equals(orders.get(i).getCourier())) {
                orderCourier.add(orders.get(i));
            }
        }*/
        for (Order order : orders) {
            if (courier != null && courier.equals(order.getCourier())) {
                orderCourier.add(order);
            }
        }
        return orderCourier;
    }

    public String busiestCourier() {
        int max = 0;
        String max1 = null;
        /*for (int i = 0; i < orders.size(); i++) {
            if (countByCourier(orders.get(i).getCourier()) > max) {
                max = countByCourier(orders.get(i).getCourier());
                max1 = orders.get(i).getCourier();
            }
        }*/
        /*for (Order order : orders) {
            if (countByCourier(order.getCourier())>max){
                max = countByCourier(order.getCourier());
                max1=order.getCourier();
            }
        }*/
        Map<String, Integer> map = ordersPerCourier();
        for (Order order : orders) {
            String name = order.getCourier();
            if (name != null && map.get(name) > max) {
                max = map.get(name);
                max1 = name;
            }
        }
        return max1;

    }

    public boolean remove(long id) {
        Order removed = this.byId.remove(id);
        if (removed == null) {
            return false;
        }
        this.orders.remove(removed);
        return true;
        /*for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId() == id) {
                orders.remove(i);
                this.byId.remove(id);
                return true;
            }
        }
        return false;*/
    }


    public Order create(String address) {
        Order order = new Order(nextId, address);
        if (add(order)) {
            nextId++;
            return order;
        }
        return null;
    }

    public int removeDelivered() {
        List<Order> list = byStatus(OrderStatus.DELIVERED);
        int count = 0;
        for (Order li : list) {
            remove(li.getId());
            count++;
        }
        return count;

        /*int count = 0;
        Iterator <Order> it = orders.iterator();
        while (it.hasNext()){
            if (it.next().getStatus()==OrderStatus.DELIVERED){
                it.remove();
                count++;
            }
        }
        return count;*/
    }

    public Map<String, Integer> ordersPerCourier() {
        Map<String, Integer> ordersPerCourier = new HashMap<>();
        for (int i = 0; i < orders.size(); i++) {
            String courier = orders.get(i).getCourier();
            if (courier != null) {
                int count = ordersPerCourier.getOrDefault(courier, 0);
                ordersPerCourier.put(courier, count + 1);
            }
        }
        return ordersPerCourier;
    }

    public Map<OrderStatus, Integer> statusReport() {
        Map<OrderStatus, Integer> statusReport = new HashMap<>();
        for (int i = 0; i < orders.size(); i++) {
            OrderStatus status = orders.get(i).getStatus();
            if (status != null) {
                int count = statusReport.getOrDefault(status, 0);
                statusReport.put(status, count + 1);
            }
        }
        return statusReport;
    }

    @Override
    public String toString() {
        return "OrderBook{" +
                "orders=" + byId.values() +
                '}';
    }

    public Set<String> couriers() {
        Set<String> couriers = new HashSet<>();
        for (Order order : orders) {
            if (order.getCourier() != null) {
                couriers.add(order.getCourier());
            }
        }
        return couriers;
    }

    public Set<String> couriersWith(OrderStatus status) {
        Set<String> couriersStatus = new HashSet<>();
        for (Order order : orders) {
            if (order.getStatus() == status && order.getCourier() != null) {
                couriersStatus.add(order.getCourier());
            }
        }
        return couriersStatus;
    }

    public Set<String> addresses() {
        Set<String> adress = new HashSet<>();
        for (Order order : orders) {
            if (order.getAddress() != null) {
                adress.add(order.getAddress());
            }
        }
        return adress;
    }

    public int totalPrice() {
        int sum = 0;
        for (Order order : orders) {
            sum += order.price();
        }
        return sum;
    }

    public int priceByCourier(String courier) {
        List<Order> li = byCourier(courier);
        int sum=0;
        for (Order order : li) {
            sum+=order.price();
        }
        return sum;
    }

    public Order mostExpensive(){
        int max=0;
        Order max1=null;
        for (Order value : byId.values()) {
            if (value.price()>max){
                max=value.price();
                max1=value;
            }
        }
        return max1;
    }

}
