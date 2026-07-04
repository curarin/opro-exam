package org.lecture;

import lombok.extern.log4j.Log4j2;
import org.lecture.components.Component;
import org.lecture.computer.Computer;
import org.lecture.computer.ComputerType;
import org.lecture.dto.ComputerDataDTO;
import org.lecture.factory.GamingPCFactory;
import org.lecture.factory.HomeServerFactory;
import org.lecture.factory.OfficePCFactory;
import org.lecture.factory.StreamingPCFactory;
import org.lecture.strategy.ShippingCostStrategy;
import org.lecture.strategy.StandardPriceStrategy;

import java.math.BigDecimal;
import java.util.Map;

@Log4j2
public class ComputerOrderService {

    public void run() {
        log.trace("run");
        // Both orders are processed one after another.
        processOrder("order.csv");
        processOrder("order2.csv");
    }

    /**
     * processes the order
     *
     * @param fileName filename as string
     */
    private void processOrder(String fileName) {
        log.trace("processOrder");
        Map<ComputerType, Integer> orderItems = FileReader.readFile(fileName);
        orderItems.forEach((key, val) -> System.out.printf("%s: %d\n", key, val));
        Order orderedComputers = createOrder(orderItems);
        calculateAndPrintTotalValue(orderedComputers);
        calculateAndPrintTotalWattConsumption(orderedComputers);
    }

    /**
     *
     * @return the created computers
     */
    private Order createOrder(Map<ComputerType, Integer> computerOrder) {
        log.trace("createOrder");
        Order orderedComputers = new Order();
        GamingPCFactory gamingPCFactory = new GamingPCFactory();
        OfficePCFactory officePCFactory = new OfficePCFactory();
        StreamingPCFactory streamingPCFactory = new StreamingPCFactory();
        HomeServerFactory homeServerFactory = new HomeServerFactory();

        for (Map.Entry<ComputerType, Integer> entry : computerOrder.entrySet()) {
            if (entry.getKey().equals(ComputerType.GAMINGPC)) {
                int quantity = entry.getValue();
                log.info("Creating {} gaming PCs", quantity);
                for (int i = 0; i < quantity; i++) {
                    orderedComputers.addComputer(gamingPCFactory.buildComputer());
                }
            } else if (entry.getKey().equals(ComputerType.OFFICEPC)) {
                int quantity = entry.getValue();
                log.info("Creating {} office PCs", quantity);
                for (int i = 0; i < quantity; i++) {
                    orderedComputers.addComputer(officePCFactory.buildComputer());
                }
            } else if (entry.getKey().equals(ComputerType.STREAMINGPC)) {
                int quantity = entry.getValue();
                log.info("Creating {} streaming PCs", quantity);
                for (int i = 0; i < quantity; i++) {
                    orderedComputers.addComputer(streamingPCFactory.buildComputer());
                }
            } else if (entry.getKey().equals(ComputerType.HOMESERVER)) {
                int quantity = entry.getValue();
                log.info("Creating {} home server PCs", quantity);
                for (int i = 0; i < quantity; i++) {
                    orderedComputers.addComputer(homeServerFactory.buildComputer());
                }
            }
        }
        return orderedComputers;
    }

    /**
     * Calculates the total order value and prints it to the console with 2 decimal places.
     * If the goods value is below EUR 5000.00, shipping costs of 15% of the goods value are added.
     *
     * @param orderedComputers the order
     */
    private void calculateAndPrintTotalValue(Order orderedComputers) {
        log.trace("calculateAndPrintTotalValue");
        BigDecimal currentPrice = processComponents(orderedComputers).price();
        log.info("Current price: {}", currentPrice);
        BigDecimal finalPrice = BigDecimal.ZERO;
        if (currentPrice.compareTo(new BigDecimal("5000")) < 0) {
            orderedComputers.setPriceStrategy(new ShippingCostStrategy());
        } else {
            orderedComputers.setPriceStrategy(new StandardPriceStrategy());
        }
        finalPrice = orderedComputers.calculateFinalPrice(currentPrice);
        System.out.println("Total Price in EUR: " + finalPrice);
    }

    /**
     * Calculates the total watt comsumption and prints it to console
     *
     * @param orderedComputers the order
     */
    private void calculateAndPrintTotalWattConsumption(Order orderedComputers) {
        log.trace("calculateAndPrintTotalWattConsumption");
        System.out.println("Total Power Consumption in kW: " + processComponents(orderedComputers).watt());
    }

    /**
     * Processes the Components and calculates metrics - pushes to DTO
     *
     * @param orderedComputers order
     * @return DTO
     */
    private ComputerDataDTO processComponents(Order orderedComputers) {
        log.trace("processComponents");
        BigDecimal totalValue = BigDecimal.ZERO;
        BigDecimal totalWattConsumption = BigDecimal.ZERO;

        for (Computer computer : orderedComputers.getComputers()) {
            for (Component component : computer.getComponentList()) {
                int powerInWatt = component.getPowerInWatt();
                totalValue = component.getPrice().add(totalValue);
                log.info("Component {} has EUR value of {}", component.getClass().getSimpleName(), component.getPrice());
                log.info("Component {} has {} power in watt", component.getClass().getSimpleName(), powerInWatt);
                totalWattConsumption = totalWattConsumption.add(BigDecimal.valueOf(powerInWatt));
            }
        }
        BigDecimal totalKwConsumption = totalWattConsumption.divide(BigDecimal.valueOf(1000));

        log.info("Total kW consumption: {}", totalKwConsumption);
        log.info("Total value: {}", totalValue);

        return new ComputerDataDTO(totalValue, totalKwConsumption);
    }
}
