package org.lecture.strategy;

import lombok.extern.log4j.Log4j2;

import java.math.BigDecimal;

@Log4j2
public class StandardPriceStrategy implements PriceStrategy {
    @Override
    public BigDecimal calculate(BigDecimal price) {
        log.info("No shipping costs added");
        return price;
    }
}
