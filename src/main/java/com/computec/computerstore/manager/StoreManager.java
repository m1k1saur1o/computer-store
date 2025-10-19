package com.computec.computerstore.manager;

import com.computec.computerstore.controller.ClientController;
import com.computec.computerstore.controller.EquipmentController;
import com.computec.computerstore.controller.SaleController;
import com.computec.computerstore.model.Client;
import com.computec.computerstore.model.Desktop;
import com.computec.computerstore.model.Equipment;
import com.computec.computerstore.model.Laptop;
import com.computec.computerstore.model.Sale;
import com.computec.computerstore.dto.SalesSummary;
import com.computec.computerstore.dto.SoldDesktop;
import com.computec.computerstore.dto.SoldLaptop;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Central manager that coordinates operations on clients, equipment, and sales.
 * Delegates CRUD operations to the corresponding controllers.
 */
public class StoreManager {

    private final ClientController clientController = new ClientController();
    private final EquipmentController equipmentController = new EquipmentController();
    private final SaleController saleController = new SaleController();
    
    /** Adds a new client. */
    public void addClient(Client client) {
        clientController.create(client);
    }
    
    /**
     * Retrieves a client by their RUT.
     * @param rut client's RUT
     * @return the client, or null if not found
     */
    public Client getClientByRut(String rut) {
        return clientController.readByRut(rut);
    }
    
    /** Updates an existing client. */
    public void updateClient(Client client) {
        clientController.update(client);
    }
    
    /** Deletes a client by ID. */
    public void deleteClient(int id) {
        clientController.delete(id);
    }
    
    /**
     * Retrieves a client by ID.
     * @param id client ID
     * @return the client, or null if not found
     */
    public Client getClient(int id) {
        return clientController.read(id);
    }
    
    /** Returns all clients. */
    public List<Client> getAllClients() {
        return clientController.listClients();
    }
    
    /** Adds a new desktop. */
    public void addDesktop(Desktop desktop) {
        equipmentController.createDesktop(desktop);
    }
    
    /** Adds a new laptop. */
    public void addLaptop(Laptop laptop) {
        equipmentController.createLaptop(laptop);
    }
    
    /** Updates an existing desktop. */
    public void updateDesktop(Desktop desktop) {
        equipmentController.updateDesktop(desktop);
    }
    
    /** Updates an existing laptop. */
    public void updateLaptop(Laptop laptop) {
        equipmentController.updateLaptop(laptop);
    }
    
    /**
     * Deletes equipment by ID.
     * @param id equipment ID
     */
    public void deleteEquipment(int id) {
        equipmentController.delete(id);
    }
    
    /**
     * Retrieves equipment by ID.
     * @param id equipment ID
     * @return the equipment, or null if not found
     */
    public Equipment getEquipment(int id) {
        return equipmentController.read(id);
    }
    
    /** Returns all equipment. */
    public  List<Equipment> getAllEquipment() {
        return equipmentController.listEquipment();
    }
    
    /** Adds a new sale. */
    public void addSale(Sale sale) {
        saleController.create(sale);
    }
    
    /** Updates an existing sale. */
    public void updateSale(Sale sale) {
        saleController.update(sale);
    }
    
    /**
     * Deletes a sale by ID.
     * @param id sale ID
     */
    public void deleteSale(int id) {
        saleController.delete(id);
    }
    
    /**
     * Retrieves a sale by ID.
     * @param id sale ID
     * @return the sale, or null if not found
     */
    public Sale getSale(int id) {
        return saleController.read(id);
    }
    
    /**
     * Returns all sales.
     * @return list of all sales
     * @throws SQLException if a database access error occurs
     */
    public List<Sale> getAllSales() throws SQLException {
        return saleController.getAllSales();
    }   
    
    /**
     * Returns all sold desktops with client details.
     * @return list of sold desktops
     * @throws SQLException if a database access error occurs
     */
    public List<SoldDesktop> getSoldDesktops() throws SQLException {
        return saleController.getSoldDesktops();
    }
    
    /**
     * Returns all sold laptops with client details.
     * @return list of sold laptops
     * @throws SQLException if a database access error occurs
     */
    public List<SoldLaptop> getSoldLaptops() throws SQLException {
        return saleController.getSoldLaptops();
    }
    
    /**
     * Returns a summary of sales within a date range.
     * @param start start date (inclusive)
     * @param end end date (inclusive)
     * @return sales summary
     */
    public SalesSummary getSalesSummaryByDate(LocalDate start, LocalDate end) {
        return saleController.getSalesByDateInterval(start, end);
    }
}
