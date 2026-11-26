package com.kirkis1;

import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.function.BooleanSupplier;

/**
 * Проверки шага 1 домашней работы после занятия 6.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 8 из 8». Сам файл менять не нужно.
 */
public class DeliveryChecks6 {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        for (int i = 1; i <= 150; i++) {
            book.add(new Order(i, "Адрес " + i));
        }

        check("в книгу помещается 150 заказов",
                () -> book.size() == 150);
        check("заказ с номером, который уже есть, книга не берёт",
                () -> !book.add(new Order(7, "Повтор")) && book.size() == 150);
        check("remove убирает заказ 7",
                () -> book.remove(7) && book.find(7) == null && book.size() == 149);
        check("второй раз заказ 7 убрать нельзя",
                () -> !book.remove(7));

        book.assign(1, "Миша");
        book.assign(2, "Пётр");
        book.assign(3, "Миша");
        book.deliver(3);

        check("byCourier отдаёт список из двух заказов Миши: 1 и 3",
                () -> book.byCourier("Миша").size() == 2
                        && book.byCourier("Миша").get(0).getId() == 1
                        && book.byCourier("Миша").get(1).getId() == 3);
        check("у курьера без заказов список пустой",
                () -> book.byCourier("Олег").size() == 0);
        check("byStatus отдаёт список из одного доставленного заказа 3",
                () -> book.byStatus(OrderStatus.DELIVERED).size() == 1
                        && book.byStatus(OrderStatus.DELIVERED).get(0).getId() == 3);

        OrderBook second = new OrderBook();
        Order inSecond = second.create("Барнаул");
        OrderBook third = new OrderBook();
        Order inThird = third.create("Бийск");
        check("счётчик номеров один на все книги",
                () -> inSecond != null && inThird != null
                        && inThird.getId() == inSecond.getId() + 1);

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
