package com.computec.computerstore.controller;

import com.computec.computerstore.dao.EquipmentDao;
import java.util.List;
import com.computec.computerstore.model.Desktop;
import com.computec.computerstore.model.Equipment;
import com.computec.computerstore.model.Laptop;

/**
 * Controller class for managing Equipment operations.
 * Delegates CRUD operations to the EquipmentDao.
 */
public class EquipmentController {
    private final EquipmentDao dao = new EquipmentDao();
    
    /**
     * Creates a new desktop.
     * @param d the desktop to create
     */
    public void createDesktop(Desktop d) {
        dao.createDesktop(d);
    }
    
    /**
     * Creates a new laptop.
     * @param l the laptop to create
     */
    public void createLaptop(Laptop l) {
        dao.createLaptop(l);
    }
    
    /**
     * Retrieves an equipment by ID.
     * @param id the equipment's ID
     * @return the equipment with the given ID, or null if not found
     */
    public Equipment read(int id) {
        return dao.readEquipment(id);
    }
    
    /**
     * Updates an existing desktop.
     * @param d the desktop to update
     */
    public void updateDesktop(Desktop d) {
        dao.updateDesktop(d);
    }
    
    /**
     * Updates an existing laptop.
     * @param l the laptop to update
     */
    public void updateLaptop(Laptop l) {
        dao.updateLaptop(l);
    }
    
    /**
     * Deletes an equipment by ID.
     * @param id the ID of the equipment to delete
     */
    public void delete(int id) {
        dao.delete(id);
    }
    
    /**
     * Retrieves all equipment.
     * @return a list of all equipment
     */
    public List<Equipment> listEquipment() {
        return dao.listEquipment();
    }
}
