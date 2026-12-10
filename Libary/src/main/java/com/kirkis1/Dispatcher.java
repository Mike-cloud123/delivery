package com.kirkis1;

import com.kirkis1.model.Notifier;

public class Dispatcher {
    private OrderBook orderBook;
    private Notifier notifier;

    public Dispatcher(OrderBook orderBook, Notifier notifier) {
        this.orderBook = orderBook;
        this.notifier = notifier;
    }

    public void assign(long id, String courier) {
        try {
            orderBook.assign(id, courier);
            notifier.send("Заказ " + id + " везёт " + courier);
        } catch (IllegalArgumentException | IllegalStateException ar) {
            notifier.send("Отказ: " + ar.getMessage());
        }
    }

    public void deliver(long id) {
        try {
            orderBook.deliver(id);
            notifier.send("Заказ " + id + " доставлен"); /*orderBook.find(id).getStatus().getLabel())*/
        } catch (IllegalArgumentException | IllegalStateException st) {
            notifier.send("Отказ: " + st.getMessage());
        }
    }
}
