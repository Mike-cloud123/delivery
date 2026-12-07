package com.kirkis1.model;

public enum Tariff {
    FOOT(200, 0),
    CAR(300, 25);

    public static final int EXPRESS_EXTRA = 150;

    private final int base;
    private final int perKm;

    Tariff(int base, int km) {
        this.base = base;
        this.perKm = km;
    }

    public int getBase() {
        return base;
    }

    public int getPerKm() {
        return perKm;
    }

    public int price(int km) {
        return base + km * perKm;
    }




}
