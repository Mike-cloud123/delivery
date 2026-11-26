package com.kirkis1;

import com.kirkis1.model.Order;

public class MyChecks {

    public static void main(String[] args) {

        OrderBook empty = new OrderBook();
        System.out.println(empty.remove(1) == false);
        System.out.println(empty.busiestCourier() == null);
        System.out.println("-----");

        OrderBook book2 = new OrderBook();
        Order moscow =  book2.create("Москва");
        Order piter = book2.create("Питер");
        Order krasnodar = book2.create("Краснодар");

        boolean isDelete1Order= book2.remove(moscow.getId());
        Order moscowM = book2.find(moscow.getId());
        System.out.println(isDelete1Order && book2.size() == 2 && moscowM == null);
        boolean isDelete3Order=book2.remove(krasnodar.getId());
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
        Order omskM=book3.find(omsk.getId());
        Order tomskM=book3.find(tomsk.getId());
        System.out.println(book3.size() == 2 && isDelete32Order &&
                omskM != null && tomskM != null);
        System.out.println("----12-");

        OrderBook book4 = new OrderBook();
        Order book41 = book4.create("Владивосток");
        book4.create("Барнаул");
        System.out.println(book4.busiestCourier()==null);
        System.out.println("----7-");

        OrderBook book6 = new OrderBook();
        book6.add(new Order(1,"Москва"));
        book6.add(new Order(2, "Питер"));
        book6.add(new Order(3,"Краснодар"));
        book6.add(new Order(4,"Сочи"));
        book6.assign(1,"Кирилл");
        book6.assign(2,"Кирилл");
        book6.assign(3,"Артем");
        book6.assign(4, "Артем");
        System.out.println("Кирилл".equals(book6.busiestCourier()));

        boolean isDelete41Order = book4.remove(book41.getId());
        boolean isDelete42Order = book4.remove(book41.getId());
        System.out.println(isDelete41Order==true);
        System.out.println(isDelete42Order==false);

        OrderBook book5 = new OrderBook();
        book5.add(new Order(1,"Москва"));
        book5.add(new Order(2, "Питер"));
        book5.add(new Order(3,"Краснодар"));
        book5.assign(1,"Кирилл");
        book5.assign(2,"Кирилл");
        book5.assign(3,"Артем");
        System.out.println(book5.busiestCourier());
        book5.remove(1);
        book5.remove(2);
        System.out.println("Артем".equals(book5.busiestCourier()));

    }
}
