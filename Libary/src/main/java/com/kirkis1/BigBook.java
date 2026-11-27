package com.kirkis1;

// Занятие 7, часть 02: большая книга. Кладёт 100 000 заказов и говорит, сколько это заняло.
// Файл лежит в «Материалах занятия», ученик кладёт его рядом с Main и запускает.
public class BigBook {

    public static void main(String[] args) {
        OrderBook book = new OrderBook();
        long start = System.currentTimeMillis();
        for (int i = 1; i <= 100000; i++) {
            book.create("Адрес " + i);
        }
        long middle = System.currentTimeMillis();
        System.out.println("Заказов в книге: " + book.size() + ", положили за " + (middle - start) + " мс");

        for (int i = 1; i <= 100000; i++) {
            book.find(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("Нашли каждый по номеру за " + (end - middle) + " мс");
        System.out.println("Заказ 100000: " + book.find(100000).getAddress());
    }
}
