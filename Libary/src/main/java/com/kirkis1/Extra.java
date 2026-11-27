package com.kirkis1;

import com.kirkis1.model.Order;

import java.util.Arrays;


public class Extra {
    public static void main (String[] args){
        OrderBook book = new OrderBook();
        book.add(new Order(1, "Новосибирск"));
        book.add(new Order(2, "Москва"));
        book.add(new Order(3, "Томск"));
        book.add(new Order(4, "Омск"));
        book.assign(1, "Миша");
        book.assign(2, "Пётр");
        book.assign(4, "Миша");

        System.out.println(book.byCourier("Миша"));

        System.out.println(book.busiestCourier());

        System.out.println(book.remove(2));
        System.out.println(book.size());
        System.out.println(book.find(2));
        System.out.println(book.find(3));
        System.out.println(book.remove(9));
        System.out.println(book.add(new Order(5, "Казань")));
        System.out.println(book.size());
        System.out.println(book.find(5));

        OrderBook second = new OrderBook();
        Order first = second.create("Барнаул");
        Order next = second.create("Кемерово");
        System.out.println(first.getId());
        System.out.println(next.getId());
        System.out.println(second.size());

        OrderBook third = new OrderBook();
        Order order1 = third.create("Бийск");
        System.out.println(order1.getId());

        OrderBook fourth = new OrderBook();
        Order order11 = fourth.create("Ялта");
        Order order22 = fourth.create("Бийск");
        Order order33 = fourth.create("Анапа");
        fourth.assign(order11.getId(), "Петр");
        fourth.assign(order22.getId(), "Вася");
        fourth.deliver(order11.getId());
        fourth.deliver(order22.getId());
        fourth.removeDelivered();
        System.out.println(fourth);





    }
}
