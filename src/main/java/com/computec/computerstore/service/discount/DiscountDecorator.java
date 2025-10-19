package com.computec.computerstore.service.discount;

import java.math.BigDecimal;

/**
 * Abstract decorator class for implementing the decorator pattern with discounts.
 * Wraps another Discount object and allows extending its behavior.
 */
public abstract class DiscountDecorator implements Discount {
    
    /** The wrapped discount to decorate/extend. */
    protected final Discount discount;
    
    /**
     * Creates a new DiscountDecorator wrapping the given discount.
     *
     * @param discount the Discount instance to decorate
     */
    public DiscountDecorator(Discount discount) {
        this.discount = discount;
    }
    
    /**
     * Applies the discount to the given price.
     * Concrete decorators must implement this to modify the price.
     *
     * @param price the original price
     * @return the price after applying the decorator discount
     */
    @Override
    public abstract BigDecimal apply(BigDecimal price);
}
