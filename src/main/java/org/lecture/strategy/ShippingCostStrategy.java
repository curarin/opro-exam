package org.lecture.strategy;

import lombok.extern.log4j.Log4j2;

import java.math.BigDecimal;

/**
 * Adds 15% of Shipping Costs to current price
 */
@Log4j2
public class ShippingCostStrategy implements PriceStrategy {
    @Override
    public BigDecimal calculate(BigDecimal price) {
        BigDecimal shippingCosts = price.divide(BigDecimal.valueOf(100)).multiply(BigDecimal.valueOf(15));
        log.info("Shipping costs is {}", shippingCosts);
        return price.add(shippingCosts);
    }
}
