package com.kirkis1;

import com.kirkis1.model.Order;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;

/**
 * Проверки шага 1 домашней работы после занятия 8: заказ равен заказу.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 7 из 7». Сам файл менять не нужно.
 */
public class DeliveryChecks8 {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        Order moscow = new Order(2, "Москва");
        Order sameNumber = new Order(2, "Казань");
        Order other = new Order(3, "Москва");

        check("два заказа с номером 2 равны, хотя адреса разные",
                () -> moscow.equals(sameNumber) && sameNumber.equals(moscow));
        check("заказы 2 и 3 не равны, хотя адрес один",
                () -> !moscow.equals(other));
        check("equals(null) отвечает false и не падает",
                () -> !moscow.equals(null));
        check("заказ не равен строке \"2\"",
                () -> !moscow.equals("2"));
        check("у равных заказов одинаковый hashCode",
                () -> moscow.hashCode() == sameNumber.hashCode());
        check("HashSet не берёт второй заказ с номером 2",
                () -> {
                    Set<Order> seen = new HashSet<>();
                    seen.add(moscow);
                    boolean added = seen.add(new Order(2, "Омск"));
                    return !added && seen.size() == 1 && seen.contains(new Order(2, "Томск"));
                });
        check("книга по-прежнему находит заказ и не берёт дубль",
                () -> {
                    OrderBook book = new OrderBook();
                    book.add(moscow);
                    return book.find(2) == moscow && !book.add(new Order(2, "Сочи")) && book.size() == 1;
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
