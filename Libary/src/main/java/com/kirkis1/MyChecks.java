package com.kirkis1;

import com.kirkis1.model.*;

import java.util.HashSet;

import static com.kirkis1.model.OrderStatus.DELIVERED;

public class MyChecks {

    public static void main(String[] args) {

        OrderBook empty = new OrderBook();
        System.out.println(empty.remove(1) == false);
        System.out.println(empty.busiestCourier() == null);
        System.out.println("-----");

        OrderBook book2 = new OrderBook();
        Order moscow = book2.create("Москва");
        Order piter = book2.create("Питер");
        Order krasnodar = book2.create("Краснодар");

        boolean isDelete1Order = book2.remove(moscow.getId());
        Order moscowM = book2.find(moscow.getId());
        System.out.println(isDelete1Order && book2.size() == 2 && moscowM == null);
        boolean isDelete3Order = book2.remove(krasnodar.getId());
        Order krasnodarM = book2.find(krasnodar.getId());
        System.out.println(isDelete3Order && book2.size() == 1 && krasnodarM == null);
        boolean isDelete2Order = book2.remove(piter.getId());
        Order piterM = book2.find(piter.getId());
        System.out.println(isDelete2Order && book2.size() == 0 && piterM == null);
        System.out.println("-----4");

        OrderBook book3 = new OrderBook();
        Order omsk = book3.create("Омск");
        Order kemerovo = book3.create("Кемерово");
        boolean isDelete32Order = book3.remove(kemerovo.getId());
        Order tomsk = book3.create("Томск");
        Order omskM = book3.find(omsk.getId());
        Order tomskM = book3.find(tomsk.getId());
        System.out.println(book3.size() == 2 && isDelete32Order &&
                omskM != null && tomskM != null);
        System.out.println("----12-");

        OrderBook book4 = new OrderBook();
        Order book41 = book4.create("Владивосток");
        book4.create("Барнаул");
        System.out.println(book4.busiestCourier() == null);
        System.out.println("----7-");

        OrderBook book6 = new OrderBook();
        book6.add(new Order(1, "Москва"));
        book6.add(new Order(2, "Питер"));
        book6.add(new Order(3, "Краснодар"));
        book6.add(new Order(4, "Сочи"));
        book6.assign(1, "Кирилл");
        book6.assign(2, "Кирилл");
        book6.assign(3, "Артем");
        book6.assign(4, "Артем");
        System.out.println("Кирилл".equals(book6.busiestCourier()));

        boolean isDelete41Order = book4.remove(book41.getId());
        boolean isDelete42Order = book4.remove(book41.getId());
        System.out.println(isDelete41Order == true);
        System.out.println(isDelete42Order == false);

        boolean isAdd = book4.add(new Order(book41.getId(), "Хабаровск"));
        Order poiskIsAdd = book4.find(book41.getId());
        System.out.println(isAdd && poiskIsAdd != null && "Хабаровск".equals(poiskIsAdd.getAddress()));

        OrderBook book5 = new OrderBook();
        book5.add(new Order(1, "Москва"));
        book5.add(new Order(2, "Питер"));
        book5.add(new Order(3, "Краснодар"));
        book5.assign(1, "Кирилл");
        book5.assign(2, "Кирилл");
        book5.assign(3, "Артем");
        System.out.println("Кирилл".equals(book5.busiestCourier()));
        book5.remove(1);
        book5.remove(2);
        System.out.println("Артем".equals(book5.busiestCourier()));

        OrderBook book7 = new OrderBook();
        Order msk = book7.create("Москва");
        Order pit = book7.create("Питер");
        Order kras = book7.create("Краснодар");
        msk.setStatus(DELIVERED);
        pit.setStatus(DELIVERED);
        int count = book7.removeDelivered();
        System.out.println(count == 2 && book7.size() == 1 && book7.find(msk.getId()) == null &&
                book7.find(pit.getId()) == null);

        OrderBook book8 = new OrderBook();
        Order m = book8.create("Москва");
        Order p = book8.create("Питер");
        Order k = book8.create("Краснодар");
        book8.removeDelivered();
        System.out.println(book8.size() == 3);

        OrderBook book9 = new OrderBook();
        Order m1 = book9.create("Москва");
        Order p1 = book9.create("Питер");
        Order k1 = book9.create("Краснодар");
        book9.removeDelivered();
        System.out.println(book9.size() == 3);
        book9.assign(m1.getId(), "Влад");
        book9.assign(p1.getId(), "Кирилл");
        book9.assign(k1.getId(), "Артем");
        book9.deliver(m1.getId());
        book9.deliver(p1.getId());
        book9.deliver(k1.getId());
        System.out.println(book9.removeDelivered() == 3);
        System.out.println(book9.size() == 0);

        OrderBook book10 = new OrderBook();
        book10.add(new Order(1001, "Москва"));
        book10.add(new Order(5, "Питер"));
        book10.assign(1001, "Петр");
        book10.assign(5, "Сергей");
        System.out.println("Петр".equals(book10.busiestCourier()));

        Order o1 = new Order(2, "Москва");
        Order o2 = new Order(2, "Казань");
        System.out.println(o1.equals(o2));
        System.out.println(o1 != o2);

        HashSet<Order> hashSet = new HashSet<>();
        hashSet.add(o1);
        hashSet.add(o2);
        System.out.println(hashSet.size() == 1);

        OrderBook book11 = new OrderBook();
        Order o11 = book11.create("Москва");
        Order o22 = book11.create("Москва");
        book11.assign(o11.getId(), "Кирилл");
        book11.assign(o22.getId(), "Кирилл");
        System.out.println(book11.couriers().size() == 1 && book11.addresses().size() == 1);

        CarOrder o33 = new CarOrder(11, "Питер", 1);
        book11.add(o33);
        System.out.println(book11.totalPrice() == 725);


        /**
         * В книге обычный заказ и заказ на машине за 10км
         */
        OrderBook book12 = new OrderBook();
        Order book121 = book12.create("Москва");
        book12.assign(book121.getId(), "Артем");
        CarOrder book122 = new CarOrder(1, "Питер", 10);
        book12.add(book122);
        System.out.println(book12.totalPrice() == 750);

        /**
         * find по номеру заказа на машине отдает тот же объект
         */
        System.out.println(book12.find(1) == book122);

        /**
         * В переменную типа Order положи new CarOrder(...)  на 10 км, price() отвечает 550
         */
        OrderBook book13 = new OrderBook();
        Order book131 = new CarOrder(1, "Москва", 10);
        System.out.println(book131.price() == 550);

        /**
         * Положи срочный заказ в книгу и какая цена
         */
        Order book132 = new ExpressOrder(2, "Москва");
        book13.add(book132);
        System.out.println(book13.totalPrice() == 350);

        /**
         * В MyChecks одна проверка: в книге обычный заказ, заказ на машине за 10 километров и
         * срочный. totalPrice() отдаёт 1100, mostExpensive() — заказ на машине.
         */
        OrderBook book14 = new OrderBook();
        Order book141 = book14.create("Москва");
        CarOrder book142 = new CarOrder(7, "Москва", 10);
        ExpressOrder book143 = new ExpressOrder(8, "Москва");
        book14.add(book142);
        book14.add(book143);
        System.out.println(book14.totalPrice() == 1100 && book14.mostExpensive() == book142);

        /**
         * Добавь проверку: в книге срочне заказы 20 и 3, mostExpensive() отдает заказ 20
         */
        OrderBook book15 = new OrderBook();
        Order book151 = new ExpressOrder(20, "Москва");
        Order book152 = new ExpressOrder(3, "Питер");
        book15.add(book151);
        book15.add(book152);
        System.out.println(book15.mostExpensive() == book151);

        /**
         * Первая: Tariff.CAR.price(10) отвечает 550.
         * Вторая: название статуса ASSIGNED — «назначен». Строки сравнивай через equals.
         */
        System.out.println(Tariff.CAR.price(10) == 550);
        String name = OrderStatus.ASSIGNED.getLabel();
        System.out.println(name.equals("назначен"));

        /**
         *Первая: попроси у книги чек одного заказа два раза. Чеки равны через equals, но это разные объекты (!=).
         *Вторая: в книге срочные заказы 20 и 3, оба у Кирилла. payOf("Кирилл") равна new CourierPay("Кирилл", 2, 700).
         */
        OrderBook book16 = new OrderBook();
        Order book161 = new ExpressOrder(20, "Москва");
        Order book162 = new ExpressOrder(3, "Питер");
        book16.add(book161);
        book16.add(book162);
        book16.assign(20, "Кирилл");
        book16.assign(3, "Кирилл");
        System.out.println(book16.receipt(book161.getId()).equals(book16.receipt(20)) && book16.receipt(book161.getId())!=(book16.receipt(20)));
        System.out.println(book16.payOf("Кирилл").equals(new CourierPay("Кирилл", 2, 700)));

        /**
         * Первая: диспетчер назначает заказ 999, и в журнале первым лежит «Отказ: Заказа 999 нет».
         * Вторую придумай сам: любой вызов, после которого ты знаешь последнее сообщение.
         */
        JournalNotifier j1 = new JournalNotifier();
        OrderBook book17 = new OrderBook();
        Dispatcher dis1 = new Dispatcher(book17,j1);
        dis1.assign(999, "Кирилл");
        //System.out.println(j1.getMessages().get(0));
        System.out.println(j1.getMessages().get(0).equals("Отказ: Заказа с 999 нет"));

        Order or1 = new Order(1, "Москва");
        book17.add(or1);
        //book17.assign(1, "Петр");
        dis1.assign(1, "Петр");
        //System.out.println(j1.getMessages().get(1));
        System.out.println(j1.getMessages().get(1).equals("Заказ 1 везет Петр"));



    }
}
