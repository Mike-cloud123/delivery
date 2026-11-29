package com.kirkis1;

import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.Map;
import java.util.function.BooleanSupplier;

/**
 * Проверки шага 3 домашней работы после занятия 7: сводки через карту.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 7 из 7». Сам файл менять не нужно.
 */
public class DeliveryChecks7Reports {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        book.add(new Order(1001, "Москва"));
        book.add(new Order(1002, "Питер"));
        book.add(new Order(1003, "Краснодар"));
        book.add(new Order(1004, "Сочи"));
        book.add(new Order(1005, "Омск"));
        book.assign(1001, "Миша");
        book.assign(1002, "Петя");
        book.assign(1003, "Миша");
        book.deliver(1001);
        book.deliver(1003);

        check("ordersPerCourier: у Миши 2 заказа, у Пети 1, заказы без курьера не считаются",
                () -> {
                    Map<String, Integer> counts = book.ordersPerCourier();
                    return counts.size() == 2 && counts.get("Миша") == 2 && counts.get("Петя") == 1
                            && !counts.containsKey(null);
                });
        check("ordersPerCourier пустой книги — пустая карта, а не null",
                () -> new OrderBook().ordersPerCourier() != null && new OrderBook().ordersPerCourier().size() == 0);
        check("busiestCourier — Миша",
                () -> "Миша".equals(book.busiestCourier()));

        OrderBook tie = new OrderBook();
        tie.add(new Order(1, "Москва"));
        tie.add(new Order(2, "Питер"));
        tie.add(new Order(3, "Краснодар"));
        tie.add(new Order(4, "Сочи"));
        tie.assign(1, "Петя");
        tie.assign(2, "Миша");
        tie.assign(3, "Петя");
        tie.assign(4, "Миша");
        check("при равенстве busiestCourier отдаёт того, чей заказ раньше в книге: Петя",
                () -> "Петя".equals(tie.busiestCourier()));
        check("busiestCourier книги без курьеров — null",
                () -> new OrderBook().busiestCourier() == null);

        check("statusReport: новых 2, назначенных 1, доставленных 2",
                () -> {
                    Map<OrderStatus, Integer> report = book.statusReport();
                    return report.size() == 3 && report.get(OrderStatus.NEW) == 2
                            && report.get(OrderStatus.ASSIGNED) == 1 && report.get(OrderStatus.DELIVERED) == 2;
                });
        book.removeDelivered();
        check("после removeDelivered в statusReport нет статуса DELIVERED",
                () -> !book.statusReport().containsKey(OrderStatus.DELIVERED)
                        && book.statusReport().get(OrderStatus.NEW) == 2);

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
