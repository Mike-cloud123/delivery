package com.kirkis1;

import com.kirkis1.model.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {

         Notifier consoleNotifier = new ConsoleNotifier();


        for (Tariff order : Tariff.values()) {
            System.out.println(order.getBase() + " " + order.getPerKm());
        }
        System.out.println(Tariff.CAR.getBase());
        System.out.println(Tariff.CAR.getPerKm());

        OrderBook book1 = new OrderBook();
        Order or1 = new Order(1, "Москва");
        Order or2 = new CarOrder(2, "Питер", 10);
        Order or3 = new ExpressOrder(3, "Хабаровск");
        book1.add(or1);
        book1.add(or2);
        book1.add(or3);
        System.out.println(or1.price() + " " + or2.price() + " " + or3.price());

        book1.assign(1, "Миша");

        try {
            book1.assign(1, "Петя");
        } catch (IllegalStateException state) {
            consoleNotifier.send("Отказ " + state.getMessage());
        }

        try {
            book1.assign(7, "Петя");
        } catch (IllegalArgumentException argument) {
            consoleNotifier.send("Отказ " + argument.getMessage());
        }



    }
}
