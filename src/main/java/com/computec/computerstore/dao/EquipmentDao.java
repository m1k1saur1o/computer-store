package com.computec.computerstore.dao;

import com.computec.computerstore.database.DBConnection;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.computec.computerstore.model.Desktop;
import com.computec.computerstore.model.Equipment;
import com.computec.computerstore.model.Laptop;

/**
 * Data Access Object (DAO) for Equipment.
 * Handles database operations for Desktop and Laptop using stored procedures.
 */
public class EquipmentDao {
    
    /**
     * Retrieves all equipment from the database.
     * @return list of all equipment
     */
    public List<Equipment> listEquipment() {
        List<Equipment> equipmentList = new ArrayList<>();
        CallableStatement cs = null;
        ResultSet rs = null;

        try {
            cs = DBConnection.get().prepareCall("{CALL get_all_equipment()}");
            rs = cs.executeQuery();

            while (rs.next()) {
                String type = rs.getString("equipment_type");
                Equipment equipment;

                int id = rs.getInt("equip_id");
                String brand = rs.getString("brand");
                String model = rs.getString("model");
                String description = rs.getString("description");
                String cpu = rs.getString("cpu");
                int storage = rs.getInt("storage_mb");
                int ram = rs.getInt("ram_gb");
                BigDecimal price = rs.getBigDecimal("price");
                int stock = rs.getInt("stock_quantity");

                if ("Desktop".equalsIgnoreCase(type)) {
                    Desktop d = new Desktop();
                    d.setPsuWatts(rs.getInt("psu_watts"));
                    d.setMotherboardForm(rs.getString("motherboard_form"));
                    equipment = d;
                } else if ("Laptop".equalsIgnoreCase(type)) {
                    Laptop l = new Laptop();
                    l.setScreenSize(rs.getBigDecimal("screen_size"));
                    l.setTouchScreen(rs.getBoolean("touch_screen"));
                    l.setUsbPort(rs.getInt("usb_port"));
                    equipment = l;
                } else {
                    continue;
                }

                equipment.setEquipId(id);
                equipment.setBrand(brand);
                equipment.setModel(model);
                equipment.setDescription(description);
                equipment.setCpu(cpu);
                equipment.setStorageMb(storage);
                equipment.setRamGb(ram);
                equipment.setPrice(price);
                equipment.setStockQuantity(stock);
                equipmentList.add(equipment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading equipment", e);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return equipmentList;
    }
    
    /**
     * Reads a specific equipment by its ID.
     * @param equipId the equipment ID
     * @return the Equipment object or null if not found
     */
    public Equipment readEquipment(int equipId) {
        CallableStatement cs = null;
        ResultSet rs = null;
        Equipment equipment = null;

        try {
            cs = DBConnection.get().prepareCall("{CALL sp_equipment_read(?)}");
            cs.setInt(1, equipId);

            rs = cs.executeQuery();

            if (rs.next()) {
                Integer psuWatts = rs.getObject("psu_watts", Integer.class);
                BigDecimal screenSize = rs.getBigDecimal("screen_size");

                if (psuWatts != null) {
                    Desktop desktop = new Desktop();
                    desktop.setPsuWatts(psuWatts);
                    desktop.setMotherboardForm(rs.getString("motherboard_form"));
                    equipment = desktop;
                } else if (screenSize != null) {
                    Laptop laptop = new Laptop();
                    laptop.setScreenSize(screenSize);
                    laptop.setTouchScreen(rs.getBoolean("touch_screen"));
                    laptop.setUsbPort(rs.getInt("usb_port"));
                    equipment = laptop;
                } else {
                    equipment = new Equipment() {
                    };
                }

                equipment.setBrand(rs.getString("brand"));
                equipment.setModel(rs.getString("model"));
                equipment.setDescription(rs.getString("description"));
                equipment.setCpu(rs.getString("cpu"));
                equipment.setStorageMb(rs.getInt("storage_mb"));
                equipment.setRamGb(rs.getInt("ram_gb"));
                equipment.setPrice(rs.getBigDecimal("price"));
                equipment.setStockQuantity(rs.getInt("stock_quantity"));
                equipment.setEquipId(rs.getInt("equip_id"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading equipment", e);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return equipment;
    }
    
     /**
     * Creates a new Desktop in the database.
     * @param d the Desktop to create
     */
    public void createDesktop(Desktop d) {
        try (CallableStatement cs = DBConnection
                .get()
                .prepareCall("{CALL sp_desktop_create(?,?,?,?,?,?,?,?,?,?)}")) {
            cs.setString(1, d.getBrand());
            cs.setString(2, d.getModel());
            cs.setString(3, d.getDescription());
            cs.setString(4, d.getCpu());
            cs.setInt(5, d.getStorageMb());
            cs.setInt(6, d.getRamGb());
            cs.setBigDecimal(7, d.getPrice());
            cs.setInt(8, d.getStockQuantity());
            cs.setInt(9, d.getPsuWatts());
            cs.setString(10, d.getMotherboardForm());
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Creates a new Laptop in the database.
     * @param l the Laptop to create
     */
    public void createLaptop(Laptop l) {
        try (CallableStatement cs = DBConnection
                .get()
                .prepareCall("{CALL sp_laptop_create(?,?,?,?,?,?,?,?,?,?,?)}")) {
            cs.setString(1, l.getBrand());
            cs.setString(2, l.getModel());
            cs.setString(3, l.getDescription());
            cs.setString(4, l.getCpu());
            cs.setInt(5, l.getStorageMb());
            cs.setInt(6, l.getRamGb());
            cs.setBigDecimal(7, l.getPrice());
            cs.setInt(8, l.getStockQuantity());
            cs.setBigDecimal(9, l.getScreenSize());
            cs.setBoolean(10, l.isTouchScreen());
            cs.setInt(11, l.getUsbPort());
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Updates an existing Desktop.
     * @param d the Desktop to update
     */
    public void updateDesktop(Desktop d) {
        CallableStatement cs = null;

        try {
            cs = DBConnection
                    .get()
                    .prepareCall("{CALL sp_desktop_update(?,?,?,?,?,?,?,?,?,?,?)}");

            cs.setInt(1, d.getEquipId());
            cs.setString(2, d.getBrand());
            cs.setString(3, d.getModel());
            cs.setString(4, d.getDescription());
            cs.setString(5, d.getCpu());
            cs.setInt(6, d.getStorageMb());
            cs.setInt(7, d.getRamGb());
            cs.setBigDecimal(8, d.getPrice());
            cs.setInt(9, d.getStockQuantity());
            cs.setInt(10, d.getPsuWatts());
            cs.setString(11, d.getMotherboardForm());

            cs.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error updating Desktop Equipment", e);
        } finally {
            try {
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Updates an existing Laptop.
     * @param l the Laptop to update
     */
    public void updateLaptop(Laptop l) {
        CallableStatement cs = null;

        try {
            cs = DBConnection
                    .get()
                    .prepareCall("{CALL sp_laptop_update(?,?,?,?,?,?,?,?,?,?,?,?)}");

            cs.setInt(1, l.getEquipId());
            cs.setString(2, l.getBrand());
            cs.setString(3, l.getModel());
            cs.setString(4, l.getDescription());
            cs.setString(5, l.getCpu());
            cs.setInt(6, l.getStorageMb());
            cs.setInt(7, l.getRamGb());
            cs.setBigDecimal(8, l.getPrice());
            cs.setInt(9, l.getStockQuantity());
            cs.setBigDecimal(10, l.getScreenSize());
            cs.setBoolean(11, l.isTouchScreen());
            cs.setInt(12, l.getUsbPort());
            cs.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error updating Laptop Equipment", e);
        } finally {
            try {
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Deletes an equipment by ID.
     * @param equipId the equipment ID to delete
     */
    public void delete(int equipId) {
        CallableStatement cs = null;

        try {
            cs = DBConnection.get().prepareCall("{CALL sp_equipment_delete(?)}");
            cs.setInt(1, equipId);

            cs.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting Equipment", e);
        } finally {
            try {
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
