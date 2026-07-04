package org.lecture.dto;

import java.math.BigDecimal;

/**
 * Used to pass data between layers
 * @param price
 * @param watt
 */
public record ComputerDataDTO(BigDecimal price, BigDecimal watt) {
}
