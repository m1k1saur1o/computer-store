package com.computec.computerstore.view;

import com.computec.computerstore.dto.SoldLaptop;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Table model for displaying sold laptops.
 * Shows client info, equipment model, and price.
 */
public class SoldLaptopTableModel extends AbstractTableModel {

    private final String[] columns = {"Client", "Phone", "Email", "Model", "Price"};
    private List<SoldLaptop> laptops = new ArrayList<>();
    
    /**
     * Sets the list of sold laptops to display.
     *
     * @param laptopList the list of SoldLaptop objects
     */
    public void setLaptops(List<SoldLaptop> laptopList) {
        this.laptops.clear();
        if (laptopList != null) {
            this.laptops.addAll(laptopList);
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return laptops.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        SoldLaptop laptop = laptops.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> laptop.getClientFullName();
            case 1 -> laptop.getPhone();
            case 2 -> laptop.getEmail();
            case 3 -> laptop.getEquipmentModel();
            case 4 -> laptop.getEquipmentPrice();
            default -> null;
        };
    }
    
    /**
     * Returns the SoldLaptop at the specified row.
     *
     * @param rowIndex the row index
     * @return the SoldLaptop object
     */
    public SoldLaptop getLaptopAt(int rowIndex) {
        return laptops.get(rowIndex);
    }
}

