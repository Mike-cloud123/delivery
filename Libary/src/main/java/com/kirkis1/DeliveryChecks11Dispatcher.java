package com.kirkis1;

import com.kirkis1.model.Notifier;
import com.kirkis1.model.Order;
import com.kirkis1.model.OrderStatus;

import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * Проверки шага 3 домашней работы после занятия 11: журнал и диспетчер.
 * Положи файл рядом с Main, в пакет com.kirkis1, и запусти зелёным треугольником.
 * В конце должна быть строка «OK 7 из 7». Сам файл менять не нужно.
 */
public class DeliveryChecks11Dispatcher {
    private static int passed;
    private static int total;

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        Order first = new Order(20, "Бердск");
        book.add(first);
        book.add(new Order(3, "Новосибирск"));

        check("JournalNotifier: новый журнал пустой, потом помнит сообщения по порядку",
                () -> {
                    JournalNotifier journal = new JournalNotifier();
                    boolean empty = journal.getMessages().isEmpty();
                    Notifier notifier = journal;
                    notifier.send("первое");
                    notifier.send("второе");
                    return empty && List.of("первое", "второе").equals(journal.getMessages());
                });
        check("JournalNotifier: getMessages отдаёт копию, снаружи журнал не стереть",
                () -> {
                    JournalNotifier journal = new JournalNotifier();
                    journal.send("первое");
                    journal.getMessages().clear();
                    return journal.getMessages().size() == 1;
                });

        JournalNotifier journal = new JournalNotifier();
        Dispatcher dispatcher = new Dispatcher(book, journal);

        check("assign: заказ 20 получил Мишу, в журнале «Заказ 20 везёт Миша»",
                () -> {
                    dispatcher.assign(20, "Миша");
                    return "Миша".equals(first.getCourier()) && "Заказ 20 везёт Миша".equals(last(journal));
                });
        check("assign: заказа 999 нет — программа жива, в журнале «Отказ: …» с номером 999",
                () -> {
                    dispatcher.assign(999, "Олег");
                    return last(journal).startsWith("Отказ: ") && last(journal).contains("999");
                });
        check("deliver: заказ 3 ещё новый — в журнале «Отказ: …»",
                () -> {
                    dispatcher.deliver(3);
                    return last(journal).startsWith("Отказ: ") && last(journal).contains("новый");
                });
        check("deliver: заказ 20 доставлен, в журнале «Заказ 20 доставлен»",
                () -> {
                    dispatcher.deliver(20);
                    return first.getStatus() == OrderStatus.DELIVERED && "Заказ 20 доставлен".equals(last(journal));
                });
        check("в журнале ровно четыре сообщения: по одному на каждый вызов",
                () -> journal.getMessages().size() == 4);

        System.out.println("OK " + passed + " из " + total);
    }

    private static String last(JournalNotifier journal) {
        List<String> messages = journal.getMessages();
        if (messages.isEmpty()) {
            return "";
        }
        return messages.get(messages.size() - 1);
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
