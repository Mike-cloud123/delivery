package com.kirkis1.model;

import com.kirkis1.OrderBook;
import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.Set;
import java.util.function.BooleanSupplier;

/**
 * Проверки шага 2 домашней работы после занятия 8: множества в книге.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 6 из 6». Сам файл менять не нужно.
 */
public class DeliveryChecks8Sets {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        book.add(new Order(1001, "Москва"));
        book.add(new Order(1002, "Питер"));
        book.add(new Order(1003, "Москва"));
        book.add(new Order(1004, "Сочи"));
        book.add(new Order(1005, "Омск"));
        book.assign(1001, "Миша");
        book.assign(1002, "Петя");
        book.assign(1003, "Миша");
        book.deliver(1001);

        check("couriers: Миша и Петя, каждый один раз, заказы без курьера не в счёт",
                () -> {
                    Set<String> couriers = book.couriers();
                    return couriers.size() == 2 && couriers.contains("Миша") && couriers.contains("Петя")
                            && !couriers.contains(null);
                });
        check("couriers пустой книги — пустое множество, а не null",
                () -> new OrderBook().couriers() != null && new OrderBook().couriers().isEmpty());
        check("couriersWith(ASSIGNED): в пути Миша и Петя",
                () -> {
                    Set<String> onTheWay = book.couriersWith(OrderStatus.ASSIGNED);
                    return onTheWay.size() == 2 && onTheWay.contains("Миша") && onTheWay.contains("Петя");
                });
        check("couriersWith(DELIVERED): доставил только Миша",
                () -> {
                    Set<String> delivered = book.couriersWith(OrderStatus.DELIVERED);
                    return delivered.size() == 1 && delivered.contains("Миша");
                });
        check("couriersWith(NEW): у новых заказов курьера нет — пусто",
                () -> book.couriersWith(OrderStatus.NEW).isEmpty());
        check("addresses: Москва один раз, всего четыре адреса",
                () -> {
                    Set<String> addresses = book.addresses();
                    return addresses.size() == 4 && addresses.contains("Москва") && addresses.contains("Омск");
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
