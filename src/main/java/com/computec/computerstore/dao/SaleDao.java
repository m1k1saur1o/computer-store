package com.computec.computerstore.dao;

import com.computec.computerstore.database.DBConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.computec.computerstore.model.Sale;
import com.computec.computerstore.dto.SalesSummary;
import com.computec.computerstore.dto.SoldDesktop;
import com.computec.computerstore.dto.SoldLaptop;
import com.computec.computerstore.model.DiscountEnum;

/**
 * Data Access Object (DAO) for Sale operations.
 * Handles CRUD and sales reporting using stored procedures.
 */
public class SaleDao {
    
    /**
     * Creates a new sale in the database.
     * @param s the Sale to create
     */
    public void create(Sale s) {
        try (CallableStatement cs = DBConnection
                .get()
                .prepareCall("{CALL sp_sale_create(?,?,?,?,?)}")) {
            cs.setInt(1, s.getClientId());
            cs.setInt(2, s.getProductId());
            cs.setBigDecimal(3, s.getTotalAmount());
            cs.setString(4, s.getDiscountType().name());
            cs.setBigDecimal(5, s.getDiscountAmount());
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Reads a specific sale by its ID.
     * @param saleId the sale ID
     * @return the Sale object or null if not found
     */
    public Sale read(int saleId) {
        CallableStatement cs = null;
        ResultSet rs = null;
        Sale sale = null;

        try {
            cs = DBConnection.get().prepareCall("{CALL sp_sale_read(?)}");
            cs.setInt(1, saleId);

            rs = cs.executeQuery();

            if (rs.next()) {
                sale = new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("client_id"),
                        rs.getInt("product_id"),
                        rs.getTimestamp("sale_date").toLocalDateTime(),
                        rs.getBigDecimal("total_amount"),
                        DiscountEnum.valueOf(rs.getString("discount_type")),
                        rs.getBigDecimal("discount_amount")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading sale", e);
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

        return sale;
    }
    
    /**
     * Updates an existing sale.
     * @param s the Sale to update
     */
    public void update(Sale s) {
        try (CallableStatement cs = DBConnection.get().prepareCall("{CALL sp_sale_update(?,?,?,?,?,?)}")) {
            cs.setInt(1, s.getId());
            cs.setInt(2, s.getClientId());
            cs.setInt(3, s.getProductId());
            cs.setBigDecimal(4, s.getTotalAmount());
            cs.setString(5, s.getDiscountType().name());
            cs.setBigDecimal(6, s.getDiscountAmount());
            cs.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error updating sale", e);
        }
    }
    
    /**
     * Deletes a sale by ID.
     * @param saleId the sale ID to delete
     */
    public void delete(int saleId) {
        CallableStatement cs = null;
        try {
            cs = DBConnection.get().prepareCall("{CALL sp_sale_delete(?)}");
            cs.setInt(1, saleId);
            cs.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error deleting sale", e);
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
     * Retrieves all sales from the database.
     * @return list of all Sale objects
     * @throws SQLException if a database error occurs
     */
    public List<Sale> getAllSales() throws SQLException {
        List<Sale> sales = new ArrayList<>();

        String query = "{CALL sp_sales_read_all()}";
        try (CallableStatement stmt = DBConnection.get().prepareCall(query); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Sale sale = new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("client_id"),
                        rs.getInt("product_id"),
                        rs.getTimestamp("sale_date").toLocalDateTime(),
                        rs.getBigDecimal("total_amount"),
                        DiscountEnum.valueOf(rs.getString("discount_type")),
                        rs.getBigDecimal("discount_amount")
                );
                sales.add(sale);
            }
        }
        return sales;
    }
    
    /**
     * Retrieves sold laptops with client info.
     * @return list of SoldLaptop DTOs
     */
    public List<SoldLaptop> getSoldLaptops() {
        List<SoldLaptop> soldLaptops = new ArrayList<>();
        CallableStatement cs = null;
        ResultSet rs = null;
        try {
            cs = DBConnection.get().prepareCall("{CALL sp_sold_laptops()}");
            rs = cs.executeQuery();
            while (rs.next()) {
                SoldLaptop dto = new SoldLaptop();
                dto.setClientFullName(rs.getString("client_full_name"));
                dto.setPhone(rs.getString("phone"));
                dto.setEmail(rs.getString("email"));
                dto.setEquipmentModel(rs.getString("equipment_model"));
                dto.setEquipmentPrice(rs.getBigDecimal("equipment_price"));
                soldLaptops.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error retrieving sold laptops", e);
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
        return soldLaptops;
    }
    
    /**
     * Retrieves sold desktops with client info.
     * @return list of SoldDesktop DTOs
     */
    public List<SoldDesktop> getSoldDesktops() {
        List<SoldDesktop> soldDesktops = new ArrayList<>();
        CallableStatement cs = null;
        ResultSet rs = null;
        try {
            cs = DBConnection.get().prepareCall("{CALL sp_sold_desktops()}");
            rs = cs.executeQuery();
            while (rs.next()) {
                SoldDesktop dto = new SoldDesktop();
                dto.setClientFullName(rs.getString("client_full_name"));
                dto.setPhone(rs.getString("phone"));
                dto.setEmail(rs.getString("email"));
                dto.setEquipmentModel(rs.getString("equipment_model"));
                dto.setEquipmentPrice(rs.getBigDecimal("equipment_price"));
                soldDesktops.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error retrieving sold desktops", e);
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
        return soldDesktops;
    }
    
    /**
     * Gets a sales summary within a date interval.
     * @param startDate start date (inclusive)
     * @param endDate end date (inclusive)
     * @return SalesSummary object or null if none
     */
    public SalesSummary getSalesSummaryByInterval(LocalDate startDate, LocalDate endDate) {
        Connection conn = DBConnection.get();
        CallableStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = conn.prepareCall("{ CALL sp_sales_summary_by_interval(?, ?) }");
            stmt.setDate(1, Date.valueOf(startDate));
            stmt.setDate(2, Date.valueOf(endDate));
            rs = stmt.executeQuery();

            if (rs.next()) {
                return new SalesSummary(
                        rs.getInt("total_sales"),
                        rs.getBigDecimal("total_revenue"),
                        rs.getInt("total_desktops"),
                        rs.getInt("total_laptops")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
