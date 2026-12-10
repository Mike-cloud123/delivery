package com.kirkis1.model;

public record Receipt(long id, String address, int price ) {
    public Receipt {
        if (price<0){
            throw new IllegalArgumentException("Отрицательная цена не подходит");
        }
    }
}
