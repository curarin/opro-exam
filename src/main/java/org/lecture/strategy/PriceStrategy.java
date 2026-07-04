package org.lecture.strategy;

import java.math.BigDecimal;

public interface PriceStrategy {
    public BigDecimal calculate(BigDecimal price);
}
