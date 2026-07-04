package org.lecture.components;

import java.math.BigDecimal;

public abstract class Component {
    protected final int powerInWatt;
    protected final BigDecimal price;

    public int getPowerInWatt() {
        return powerInWatt;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Component(int powerInWatt, BigDecimal price) {
        this.powerInWatt = powerInWatt;
        this.price = price;
    }
}
