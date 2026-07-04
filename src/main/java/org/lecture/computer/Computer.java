package org.lecture.computer;

import lombok.Getter;
import org.lecture.components.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Getter
public abstract class Computer {

    private final List<Component> componentList;

    public Computer(Component... components) {
        this.componentList = Arrays.asList(components);
    }

    /**
     * TODO
     * Calculates the total price of this computer using all the component prices
     *
     * @return the total price
     */
    public BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        //TODO calculate price of computer
        return totalPrice;
    }
}
