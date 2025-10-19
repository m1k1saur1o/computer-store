package com.computec.computerstore.dto;

import java.math.BigDecimal;

/**
 * Represents a summary of sales over a period.
 * Contains total sales, total revenue, and counts of desktops and laptops sold.
 */

public class SalesSummary {
    private int totalSales;
    private BigDecimal totalRevenue;
    private int totalDesktops;
    private int totalLaptops;
    
    /**
     * Creates a new SalesSummary instance.
     * @param totalSales total number of sales
     * @param totalRevenue total revenue from sales
     * @param totalDesktops total number of desktops sold
     * @param totalLaptops total number of laptops sold
     */
    public SalesSummary(int totalSales, BigDecimal totalRevenue, int totalDesktops, int totalLaptops) {
        this.totalSales = totalSales;
        this.totalRevenue = totalRevenue;
        this.totalDesktops = totalDesktops;
        this.totalLaptops = totalLaptops;
    }
    
    /**
     * Returns the total number of sales.
     * @return total sales count
     */
    public int getTotalSales() {
        return totalSales;
    }
    
    /**
     * Returns the total revenue from sales.
     * @return total revenue
     */
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    /**
     * Returns the total number of desktops sold.
     * @return total desktops sold
     */
    public int getTotalDesktops() {
        return totalDesktops;
    }
    
    /**
     * Returns the total number of laptops sold.
     * @return total laptops sold
     */
    public int getTotalLaptops() {
        return totalLaptops;
    }

    @Override
    public String toString() {
        return "SalesSummary{" +
                "totalSales=" + totalSales +
                ", totalRevenue=" + totalRevenue +
                ", totalDesktops=" + totalDesktops +
                ", totalLaptops=" + totalLaptops +
                '}';
    }
}