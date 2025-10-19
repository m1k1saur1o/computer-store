package com.computec.computerstore.controller;

import com.computec.computerstore.dao.SaleDao;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import com.computec.computerstore.model.Sale;
import com.computec.computerstore.dto.SalesSummary;
import com.computec.computerstore.dto.SoldDesktop;
import com.computec.computerstore.dto.SoldLaptop;

/**
 * Controller class for managing Sale operations.
 * Delegates CRUD operations and queries to the SaleDao.
 */
public class SaleController {
    private final SaleDao dao = new SaleDao();
    
    /**
     * Creates a new sale.
     * @param s the sale to create
     */
    public void create(Sale s) {
        dao.create(s);
    }
    
    /**
     * Retrieves a sale by ID.
     * @param id the sale's ID
     * @return the sale with the given ID, or null if not found
     */
    public Sale read(int id) {
        return dao.read(id);
    }
    
    /**
     * Updates an existing sale.
     * @param s the sale to update
     */
    public void update(Sale s) {
        dao.update(s);
    }
    
    /**
     * Deletes a sale by ID.
     * @param id the ID of the sale to delete
     */
    public void delete(int id) {
        dao.delete(id);
    }
    
    /**
     * Retrieves all sold desktops.
     * @return a list of sold desktops
     * @throws SQLException if a database error occurs
     */
    public List<SoldDesktop> getSoldDesktops() throws SQLException {
        return dao.getSoldDesktops();
    }
    
    /**
     * Retrieves all sold laptops.
     * @return a list of sold laptops
     * @throws SQLException if a database error occurs
     */
    public List<SoldLaptop> getSoldLaptops() throws SQLException {
        return dao.getSoldLaptops();
    }
    
    /**
     * Retrieves a summary of sales within a date interval.
     * @param start the start date
     * @param end the end date
     * @return a summary of sales between the dates
     */
    public SalesSummary getSalesByDateInterval(LocalDate start, LocalDate end) {
        return dao.getSalesSummaryByInterval(start, end);
    }
    
    /**
     * Retrieves all sales.
     * @return a list of all sales
     * @throws SQLException if a database error occurs
     */
    public List<Sale> getAllSales() throws SQLException {
        return dao.getAllSales();
    }
}
