package org.lecture;

import org.lecture.computer.ComputerType;

import java.util.Map;

public class ComputerOrderService {

    public void run() {
        // Both orders are processed one after another.
        processOrder("order.csv");
        processOrder("order2.csv");
    }

    private void processOrder(String fileName) {
        Map<ComputerType, Integer> orderItems = FileReader.readFile(fileName);
        orderItems.forEach((key, val) -> System.out.printf("%s: %d\n", key, val));
        Order orderedComputers = createOrder(orderItems);
        calculateAndPrintTotalValue(orderedComputers);
        //TODO calculate and print total power consumption in kW with 3 decimal places
    }

    /**
     * TODO: Creates the Order with all ordered items using the pattern
     *
     * @return the created computers
     */
    private Order createOrder(Map<ComputerType, Integer> computerOrder) {
        //TODO initialise order
        Order orderedComputers = null;
        //TODO create here
        return orderedComputers;
    }

    /**
     * TODO
     * Calculates the total order value and prints it to the console with 2 decimal places.
     * If the goods value is below EUR 5000.00, shipping costs of 15% of the goods value are added.
     * @param orderedComputers the order
     */
    private void calculateAndPrintTotalValue(Order orderedComputers) {
        //TODO print with 2 decimal places, add 15% shipping if value < 5000
    }
}
