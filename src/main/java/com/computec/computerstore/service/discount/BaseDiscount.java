package com.computec.computerstore.service.discount;

import java.math.BigDecimal;

/**
 * A base discount implementation that does not modify the price.
 */
public class BaseDiscount implements Discount {
    
    /**
     * Applies the discount to the given price.
     * For BaseDiscount, the price remains unchanged.
     *
     * @param price the original price
     * @return the original price without any discount applied
     */
    @Override
    public BigDecimal apply(BigDecimal price) {
        return price;
    }
}
