package com.computec.computerstore.service.discount;

import java.math.BigDecimal;

/**
 * Represents a discount that can be applied to a price.
 */
public interface Discount {
    /**
     * Applies this discount to the given price.
     *
     * @param price the original price
     * @return the price after applying the discount
     */
    BigDecimal apply(BigDecimal price);
}
