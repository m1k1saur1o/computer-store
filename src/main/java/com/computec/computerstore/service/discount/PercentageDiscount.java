package com.computec.computerstore.service.discount;

import java.math.BigDecimal;

/**
 * Applies a percentage discount to a price.
 * Extends the DiscountDecorator to allow stacking with other discounts.
 */
public class PercentageDiscount extends DiscountDecorator {
    
    /** The percentage to reduce from the price (e.g., 10 for 10%). */
    private final BigDecimal percent; 
    
    /**
     * Creates a new PercentageDiscount decorator.
     *
     * @param discount the base discount to decorate
     * @param percent the percentage to subtract from the price
     */
    public PercentageDiscount(Discount discount, BigDecimal percent) {
        super(discount);
        this.percent = percent;
    }
    
    /**
     * Applies the percentage discount after applying the wrapped discount.
     *
     * @param price the original price
     * @return the price after applying the base and percentage discount
     */
    @Override
    public BigDecimal apply(BigDecimal price) {
        BigDecimal basePrice = discount.apply(price);
        BigDecimal discountAmount = basePrice.multiply(percent).divide(new BigDecimal("100"));
        return basePrice.subtract(discountAmount);
    }
}
