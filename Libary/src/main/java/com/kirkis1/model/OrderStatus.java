package com.kirkis1.model;

public enum OrderStatus {
    NEW("новый"),
    ASSIGNED("назначен"),
    DELIVERED("доставлен");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

}
