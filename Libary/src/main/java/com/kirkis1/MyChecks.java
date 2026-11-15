package com.kirkis1;

import com.kirkis1.model.Order;

public class MyChecks {

    public static void main(String[] args) {

        OrderBook empty = new OrderBook();
        System.out.println(empty.remove(1) == false);
        System.out.println(empty.busiestCourier() == null);
        System.out.println("-----");

        OrderBook book2 = new OrderBook();
        book2.create("Москва");
        book2.create("Питер");
        book2.create("Краснодар");

        System.out.println(book2.remove(1) && book2.size() == 2 && book2.find(1) == null);
        System.out.println(book2.remove(3) && book2.size() == 1 && book2.find(3) == null);
        System.out.println(book2.remove(2) && book2.size() == 0 && book2.find(2) == null);
        System.out.println("-----");

        OrderBook book3 = new OrderBook();
        book3.create("Омск");
        book3.create("Кемерово");
        book3.remove(2);
        book3.create("Томск");
        System.out.println(book3.size() == 2 && book3.find(2) == null &&
                book3.find(1) != null && book3.find(3) != null);
        System.out.println("-----");

        OrderBook book4 = new OrderBook();
        book4.create("Владивосток");
        book4.create("Барнаул");
        System.out.println(book4.busiestCourier()==null);
        System.out.println("----1-");

        OrderBook book6 = new OrderBook();
        book6.add(new Order(1,"Москва"));
        book6.add(new Order(2, "Питер"));
        book6.add(new Order(3,"Краснодар"));
        book6.add(new Order(4,"Сочи"));
        book6.assign(1,"Кирилл");
        book6.assign(2,"Кирилл");
        book6.assign(3,"Артем");
        book6.assign(4, "Артем");
        System.out.println("Кирилл".equals(book6.busiestCourier()));

        book4.remove(1);
        System.out.println(book4.remove(1)==false);

        OrderBook book5 = new OrderBook();
        book5.add(new Order(1,"Москва"));
        book5.add(new Order(2, "Питер"));
        book5.add(new Order(3,"Краснодар"));
        book5.assign(1,"Кирилл");
        book5.assign(2,"Кирилл");
        book5.assign(3,"Артем");
        System.out.println(book5.busiestCourier());
        book5.remove(1);
        book5.remove(2);
        System.out.println("Артем".equals(book5.busiestCourier()));

    }
}
