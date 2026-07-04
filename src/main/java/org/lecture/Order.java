package org.lecture;

import lombok.Getter;
import org.lecture.computer.Computer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class Order {
    List<Computer> computers = new ArrayList<Computer>();

    /**
     * Adds a computer to the order
     * @param computer the computer to add
     */
    public void addComputer(Computer computer) {
        computers.add(computer);
    }

}
