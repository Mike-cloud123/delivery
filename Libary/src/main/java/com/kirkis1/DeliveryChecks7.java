package com.kirkis1;

import com.kirkis1.model.Order;

import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * Проверки шага 1 домашней работы после занятия 7.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 10 из 10». Сам файл менять не нужно.
 */
public class DeliveryChecks7 {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        long start = System.currentTimeMillis();
        Order first = book.create("Первый");
        for (int i = 0; i < 99998; i++) {
            book.create("Адрес " + i);
        }
        Order last = book.create("Последний");
        long spent = System.currentTimeMillis() - start;
        System.out.println("100 000 заказов книга положила за " + spent + " мс");

        check("100 000 заказов книга кладёт меньше чем за секунду",
                () -> spent < 1000);
        check("в книге 100 000 заказов",
                () -> book.size() == 100000);
        check("find находит последний заказ по номеру",
                () -> book.find(last.getId()) == last);
        check("заказ с номером, который уже есть, книга не берёт",
                () -> !book.add(new Order(first.getId(), "Повтор")) && book.size() == 100000);
        check("remove убирает заказ, и find его больше не находит",
                () -> book.remove(first.getId()) && book.find(first.getId()) == null && book.size() == 99999);
        check("второй раз убрать тот же заказ нельзя",
                () -> !book.remove(first.getId()));
        check("убранный номер можно положить заново",
                () -> book.add(new Order(first.getId(), "Снова"))
                        && book.find(first.getId()).getAddress().equals("Снова"));

        OrderBook small = new OrderBook();
        small.add(new Order(1001, "Москва"));
        small.add(new Order(5, "Питер"));
        small.add(new Order(300, "Краснодар"));
        small.add(new Order(42, "Сочи"));
        small.assign(1001, "Миша");
        small.assign(5, "Миша");
        small.assign(300, "Миша");
        small.deliver(1001);
        small.deliver(5);

        check("byCourier отдаёт заказы в том порядке, в каком их клали в книгу: 1001, 5, 300",
                () -> sameIds(small.byCourier("Миша"), 1001, 5, 300));
        check("removeDelivered убирает два доставленных подряд, и find их больше не находит",
                () -> small.removeDelivered() == 2 && small.find(1001) == null && small.find(5) == null
                        && small.size() == 2);

        OrderBook second = new OrderBook();
        Order inSecond = second.create("Барнаул");
        OrderBook third = new OrderBook();
        Order inThird = third.create("Бийск");
        check("счётчик номеров один на все книги",
                () -> inSecond != null && inThird != null
                        && inThird.getId() == inSecond.getId() + 1);

        System.out.println("OK " + passed + " из " + total);
    }

    private static boolean sameIds(List<Order> orders, long... ids) {
        if (orders.size() != ids.length) {
            return false;
        }
        for (int i = 0; i < ids.length; i++) {
            if (orders.get(i).getId() != ids[i]) {
                return false;
            }
        }
        return true;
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
