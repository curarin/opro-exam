package org.lecture;

import lombok.Getter;
import lombok.Setter;
import org.lecture.computer.Computer;
import org.lecture.strategy.PriceStrategy;
import org.lecture.strategy.StandardPriceStrategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class Order {
    List<Computer> computers = new ArrayList<Computer>();
    @Setter
    private PriceStrategy priceStrategy = new StandardPriceStrategy();

    /**
     * Adds a computer to the order
     * @param computer the computer to add
     */
    public void addComputer(Computer computer) {
        computers.add(computer);
    }

    /**
     * Calculates the final price of the Order
     * @param currentPrice current price - raw good value basically
     * @return price after the pricing strategy was applied
     */
    public BigDecimal calculateFinalPrice(BigDecimal currentPrice) {
        return priceStrategy.calculate(currentPrice);
    }

}
