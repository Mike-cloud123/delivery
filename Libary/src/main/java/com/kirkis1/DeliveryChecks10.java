package com.kirkis1;

import com.kirkis1.model.CarOrder;
import com.kirkis1.model.ExpressOrder;
import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;
import com.kirkis1.model.Tariff;

import java.util.function.BooleanSupplier;

/**
 * Проверки шагов 1 и 2 домашней работы после занятия 10: правки по ревью и тариф.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 8 из 8». Сам файл менять не нужно.
 */
public class DeliveryChecks10 {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        check("mostExpensive: срочные заказы 20 и 3 стоят поровну, раньше в книге заказ 20",
                () -> {
                    OrderBook book = new OrderBook();
                    Order first = new ExpressOrder(20, "Москва");
                    book.add(first);
                    book.add(new ExpressOrder(3, "Казань"));
                    return book.mostExpensive() == first;
                });
        check("toString срочного заказа кончается словом «срочный»",
                () -> new ExpressOrder(9, "Омск").toString().endsWith(" срочный"));
        check("тариф FOOT: подача 200, за километр 0",
                () -> Tariff.FOOT.getBase() == 200 && Tariff.FOOT.getPerKm() == 0);
        check("тариф CAR: подача 300, за километр 25",
                () -> Tariff.CAR.getBase() == 300 && Tariff.CAR.getPerKm() == 25);
        check("тариф считает сам: CAR на 12 километров — 600, на 0 — 300, FOOT на 12 — 200",
                () -> Tariff.CAR.price(12) == 600 && Tariff.CAR.price(0) == 300 && Tariff.FOOT.price(12) == 200);
        check("надбавка срочного заказа лежит в Tariff.EXPRESS_EXTRA и равна 150",
                () -> Tariff.EXPRESS_EXTRA == 150);
        check("цены заказов прежние: обычный 200, на машине за 10 километров 550, срочный 350, книга — 1100",
                () -> {
                    OrderBook book = new OrderBook();
                    Order plain = new Order(1, "Новосибирск");
                    Order car = new CarOrder(2, "Бердск", 10);
                    Order express = new ExpressOrder(3, "Омск");
                    book.add(plain);
                    book.add(car);
                    book.add(express);
                    return plain.price() == 200 && car.price() == 550 && express.price() == 350 && book.totalPrice() == 1100;
                });
        check("у статуса есть название: NEW — «новый», ASSIGNED — «назначен», DELIVERED — «доставлен»",
                () -> "новый".equals(OrderStatus.NEW.getLabel()) && "назначен".equals(OrderStatus.ASSIGNED.getLabel())
                        && "доставлен".equals(OrderStatus.DELIVERED.getLabel()));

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
