package com.kirkis1;

import com.kirkis1.model.CarOrder;
import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.function.BooleanSupplier;

/**
 * Проверки шага 1 домашней работы после занятия 9: заказ на машине и цена.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 9 из 9». Сам файл менять не нужно.
 */
public class DeliveryChecks9 {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        check("заказ на машине — это заказ: номер и адрес отдают методы Order",
                () -> {
                    Order order = new CarOrder(7, "Бердск", 12);
                    return order.getId() == 7 && "Бердск".equals(order.getAddress());
                });
        check("у заказа на машине есть свои километры",
                () -> new CarOrder(7, "Бердск", 12).getKm() == 12);
        check("новый заказ на машине — в статусе NEW и без курьера",
                () -> {
                    CarOrder order = new CarOrder(7, "Бердск", 12);
                    return order.getStatus() == OrderStatus.NEW && order.getCourier() == null;
                });
        check("книга берёт заказ на машине, находит его по номеру и назначает курьера",
                () -> {
                    OrderBook book = new OrderBook();
                    CarOrder car = new CarOrder(7, "Бердск", 12);
                    return book.add(car) && book.find(7) == car && book.assign(7, "Олег")
                            && car.getStatus() == OrderStatus.ASSIGNED && "Олег".equals(car.getCourier());
                });
        check("второй заказ с номером 7 книга не берёт, даже обычный",
                () -> {
                    OrderBook book = new OrderBook();
                    book.add(new CarOrder(7, "Бердск", 12));
                    return !book.add(new Order(7, "Омск")) && book.size() == 1;
                });
        check("обычный заказ стоит 200",
                () -> new Order(1, "Новосибирск").price() == 200);
        check("заказ на машине: 300 и по 25 за километр — 12 км стоят 600, 0 км стоят 300",
                () -> new CarOrder(7, "Бердск", 12).price() == 600 && new CarOrder(8, "Центр", 0).price() == 300);
        check("цена не зависит от типа переменной: в Order лежит заказ на машине — цена 600",
                () -> {
                    Order order = new CarOrder(7, "Бердск", 12);
                    return order.price() == 600;
                });
        check("totalPrice: два обычных и один на машине — 1000, пустая книга — 0",
                () -> {
                    OrderBook book = new OrderBook();
                    book.add(new Order(1, "Новосибирск"));
                    book.add(new Order(2, "Москва"));
                    book.add(new CarOrder(7, "Бердск", 12));
                    return book.totalPrice() == 1000 && new OrderBook().totalPrice() == 0;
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
