package com.kirkis1;

import com.kirkis1.model.CarOrder;
import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;
import com.kirkis1.model.Receipt;

import java.util.function.BooleanSupplier;

/**
 * Проверки шагов 1 и 2 домашней работы после занятия 11: книга отказывает словами, конструктор не пускает плохое.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 10 из 10». Сам файл менять не нужно.
 */
public class DeliveryChecks11 {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        Order first = new Order(20, "Бердск");
        Order second = new Order(3, "Новосибирск");
        book.add(first);
        book.add(second);
        book.assign(20, "Миша");

        check("get: заказ 3 есть в книге, get отдаёт его самого",
                () -> book.get(3) == second);
        check("get: заказа 999 нет — IllegalArgumentException, в сообщении номер 999",
                () -> refused(() -> book.get(999), IllegalArgumentException.class, "999"));
        check("find: заказа 999 нет — по-прежнему null, без исключения",
                () -> book.find(999) == null);
        check("assign: заказа 999 нет — IllegalArgumentException",
                () -> refused(() -> book.assign(999, "Олег"), IllegalArgumentException.class, "999"));
        check("assign: заказ 20 уже у Миши — IllegalStateException, в сообщении «назначен», курьер прежний",
                () -> refused(() -> book.assign(20, "Олег"), IllegalStateException.class, "назначен") && "Миша".equals(first.getCourier()));
        check("deliver: заказ 3 ещё никому не дали — IllegalStateException, в сообщении «новый», статус прежний",
                () -> refused(() -> book.deliver(3), IllegalStateException.class, "новый") && second.getStatus() == OrderStatus.NEW);
        check("deliver: заказ 20 доставлен, второй раз — IllegalStateException, в сообщении «доставлен»",
                () -> book.deliver(20) && first.getStatus() == OrderStatus.DELIVERED
                        && refused(() -> book.deliver(20), IllegalStateException.class, "доставлен"));
        check("Order: адрес null, пустой или из пробелов — IllegalArgumentException",
                () -> refused(() -> new Order(5, null), IllegalArgumentException.class, "")
                        && refused(() -> new Order(5, ""), IllegalArgumentException.class, "")
                        && refused(() -> new Order(5, "   "), IllegalArgumentException.class, ""));
        check("CarOrder: пустой адрес не пускает конструктор родителя",
                () -> refused(() -> new CarOrder(6, "", 10), IllegalArgumentException.class, ""));
        check("Receipt: цена -1 — IllegalArgumentException, цена 0 подходит",
                () -> refused(() -> new Receipt(1, "Обь", -1), IllegalArgumentException.class, "")
                        && new Receipt(1, "Обь", 0).price() == 0);

        System.out.println("OK " + passed + " из " + total);
    }

    /** true, если действие бросило исключение ровно этого вида и в сообщении есть нужное слово. */
    private static boolean refused(Runnable action, Class<?> type, String word) {
        try {
            action.run();
            return false;
        } catch (RuntimeException error) {
            return error.getClass() == type && error.getMessage() != null && error.getMessage().contains(word);
        }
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
