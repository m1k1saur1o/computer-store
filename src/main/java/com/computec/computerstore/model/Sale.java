package com.computec.computerstore.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents a sale transaction, including product, client, date, total amount, and applied discount details.
 */
public class Sale {

    private int id;
    private int productId;
    private int clientId;
    private LocalDateTime saleDate;
    private BigDecimal totalAmount;
    private DiscountEnum discountType;
    private BigDecimal discountAmount;
    
    /**
     * Creates a {@code Sale} instance with all fields, including ID and sale date.
     *
     * @param id unique identifier of the sale
     * @param clientId ID of the client who made the purchase
     * @param productId ID of the sold product
     * @param saleDate date and time when the sale occurred
     * @param totalAmount total amount of the sale
     * @param discountType type of discount applied
     * @param discountAmount amount or percentage of discount applied
     */
    public Sale(
            int id,
            int clientId,
            int productId,
            LocalDateTime saleDate,
            BigDecimal totalAmount,
            DiscountEnum discountType,
            BigDecimal discountAmount
    ) {
        this.id = id;
        this.clientId = clientId;
        this.productId = productId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.discountType = discountType;
        this.discountAmount = discountAmount;
    }
    
    /**
     * Creates a {@code Sale} instance without an ID or sale date.
     * Typically used before inserting a new sale into the database.
     *
     * @param clientId ID of the client who made the purchase
     * @param productId ID of the sold product
     * @param totalAmount total amount of the sale
     * @param discountType type of discount applied
     * @param discountAmount amount or percentage of discount applied
     */
    public Sale(
            int clientId,
            int productId,
            BigDecimal totalAmount,
            DiscountEnum discountType,
            BigDecimal discountAmount
    ) {
        this.clientId = clientId;
        this.productId = productId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.discountType = discountType;
        this.discountAmount = discountAmount;
    }
    
    /** @return the sale ID */
    public int getId() {
        return id;
    }
    
    /** @return the product ID related to this sale */
    public int getProductId() {
        return productId;
    }
    
    /** @param productId sets the product ID */
    public void setProductId(int productId) {
        this.productId = productId;
    }
    
    /** @return the client ID related to this sale */
    public int getClientId() {
        return clientId;
    }
    
    /** @param clientId sets the client ID */
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }
    
    /** @return the date and time of the sale */
    public LocalDateTime getSaleDate() {
        return saleDate;
    }
    
    /** @param saleDate sets the sale date and time */
    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }
    
    /** @return the total amount of the sale */
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    /** @param totalAmount sets the total amount of the sale */
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    /** @return the type of discount applied */
    public DiscountEnum getDiscountType() {
        return discountType;
    }
    
    /** @param discountType sets the discount type */
    public void setDiscountType(DiscountEnum discountType) {
        this.discountType = discountType;
    }
    
    /** @return the discount amount or percentage applied */
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }
    
    /** @param discountAmount sets the discount amount or percentage */
    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }
}
