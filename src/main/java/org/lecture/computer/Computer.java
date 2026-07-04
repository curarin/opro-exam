package org.lecture.computer;

import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.lecture.components.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Getter
@Log4j2
public abstract class Computer {

    private final List<Component> componentList;

    public Computer(Component... components) {
        this.componentList = Arrays.asList(components);
    }

    /**
     * Calculates the total price of this computer using all the component prices
     *
     * @return the total price
     */
    public BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Component component : componentList) {
            log.info("For component {} the current price is {}", component.getClass().getSimpleName(), component.getPrice());
            totalPrice = component.getPrice().add(totalPrice);
        }
        log.info("Total price is {}", totalPrice);
        return totalPrice;
    }
}
