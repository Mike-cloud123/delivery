package com.kirkis1;

import com.kirkis1.model.CarOrder;
import com.kirkis1.model.CourierPay;
import com.kirkis1.model.ExpressOrder;
import com.kirkis1.model.Order;
import com.kirkis1.model.Receipt;

import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * Проверки шага 3 домашней работы после занятия 10: чек и ведомость курьера.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 7 из 7». Сам файл менять не нужно.
 */
public class DeliveryChecks10Receipts {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        book.add(new CarOrder(20, "Бердск", 10));
        book.add(new Order(3, "Новосибирск"));
        book.add(new ExpressOrder(7, "Омск"));
        book.assign(20, "Миша");
        book.assign(3, "Миша");
        book.assign(7, "Олег");

        check("receipt: чек заказа на машине — номер 20, Бердск, цена 550",
                () -> new Receipt(20, "Бердск", 550).equals(book.receipt(20)));
        check("receipt: у номера, которого нет в книге, — null",
                () -> book.receipt(999) == null);
        check("два чека одного заказа равны, но это разные объекты",
                () -> book.receipt(3).equals(book.receipt(3)) && book.receipt(3) != book.receipt(3));
        check("receipts: чеки всех заказов в том порядке, в каком их клали в книгу — 20, 3, 7",
                () -> List.of(new Receipt(20, "Бердск", 550), new Receipt(3, "Новосибирск", 200), new Receipt(7, "Омск", 350))
                        .equals(book.receipts()));
        check("receipts: у пустой книги — пустой список, не null",
                () -> {
                    List<Receipt> empty = new OrderBook().receipts();
                    return empty != null && empty.isEmpty();
                });
        check("payOf: у Миши два заказа на 750, у Олега один на 350",
                () -> new CourierPay("Миша", 2, 750).equals(book.payOf("Миша")) && new CourierPay("Олег", 1, 350).equals(book.payOf("Олег")));
        check("payOf: у курьера без заказов — 0 заказов и 0 рублей",
                () -> new CourierPay("Пётр", 0, 0).equals(book.payOf("Пётр")));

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
