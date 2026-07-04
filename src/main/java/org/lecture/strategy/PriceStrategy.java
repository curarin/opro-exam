package org.lecture.strategy;

import java.math.BigDecimal;

/**
 * Interface for pricing strategy
 * needs to be implemented by subclasses
 */
public interface PriceStrategy {
    public BigDecimal calculate(BigDecimal price);
}
