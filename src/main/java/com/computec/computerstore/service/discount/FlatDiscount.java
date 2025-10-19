package com.computec.computerstore.service.discount;

import java.math.BigDecimal;

/**
 * Applies a flat (fixed amount) discount to a price.
 * Extends the DiscountDecorator to allow stacking with other discounts.
 */
public class FlatDiscount extends DiscountDecorator {
    
    /** The fixed amount to subtract from the price. */
    private final BigDecimal amount;
    
    /**
     * Creates a new FlatDiscount decorator.
     *
     * @param discount the base discount to decorate
     * @param amount the fixed amount to subtract
     */
    public FlatDiscount(Discount discount, BigDecimal amount) {
        super(discount);
        this.amount = amount;
    }
    
    /**
     * Applies the flat discount after applying the wrapped discount.
     *
     * @param price the original price
     * @return the price after applying the base and flat discount, not less than zero
     */
    @Override
    public BigDecimal apply(BigDecimal price) {
        BigDecimal basePrice = discount.apply(price);
        return basePrice.subtract(amount).max(BigDecimal.ZERO);
    }
}
