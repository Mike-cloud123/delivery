package com.kirkis1;

import com.kirkis1.model.CarOrder;
import com.kirkis1.model.ExpressOrder;
import com.kirkis1.model.Order;

import java.util.function.BooleanSupplier;

/**
 * Проверки шага 2 домашней работы после занятия 9: срочный заказ и деньги в книге.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 6 из 6». Сам файл менять не нужно.
 */
public class DeliveryChecks9Money {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        Order plain = new Order(1, "Новосибирск");
        CarOrder car = new CarOrder(2, "Бердск", 10);
        ExpressOrder express = new ExpressOrder(3, "Омск");
        Order last = new Order(4, "Томск");
        book.add(plain);
        book.add(car);
        book.add(express);
        book.add(last);
        book.assign(1, "Миша");
        book.assign(2, "Миша");
        book.assign(3, "Олег");

        check("срочный заказ — это заказ, стоит на 150 дороже обычного: 350",
                () -> {
                    Order order = new ExpressOrder(9, "Омск");
                    return order.getId() == 9 && order.price() == 350;
                });
        check("totalPrice считает все виды: 200 + 550 + 350 + 200 = 1300",
                () -> book.totalPrice() == 1300);
        check("priceByCourier: у Миши обычный и на машине — 750, у Олега срочный — 350",
                () -> book.priceByCourier("Миша") == 750 && book.priceByCourier("Олег") == 350);
        check("priceByCourier: у курьера без заказов и у null — 0",
                () -> book.priceByCourier("Пётр") == 0 && book.priceByCourier(null) == 0);
        check("mostExpensive: самый дорогой заказ книги — на машине",
                () -> book.mostExpensive() == car);
        check("mostExpensive: при равной цене — тот, что раньше в книге, у пустой книги — null",
                () -> {
                    OrderBook two = new OrderBook();
                    Order first = new Order(5, "Москва");
                    two.add(first);
                    two.add(new Order(6, "Казань"));
                    return two.mostExpensive() == first && new OrderBook().mostExpensive() == null;
                });

        System.out.println("OK " + passed + " из " + total);
    }

    private static void check(String name, BooleanSupplier test) {
        total++;
        try {
            if (test.getAsBoolean()) {
                passed++;
                System.out.println("верно:  " + name);
            } else {
                System.out.println("НЕ ТАК: " + name);
            }
        } catch (RuntimeException error) {
            System.out.println("УПАЛО:  " + name + " — " + error);
        }
    }
}
