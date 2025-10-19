package com.computec.computerstore.view;

import com.computec.computerstore.dto.SoldDesktop;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Table model for displaying sold desktop computers.
 * Shows client info, equipment model, and price.
 */
public class SoldDesktopTableModel extends AbstractTableModel {

    private final String[] columns = {"Client Name", "Phone", "Email", "Equipment Model", "Price"};
    private final List<SoldDesktop> desktops = new ArrayList<>();
    
    /**
     * Sets the list of sold desktops to display.
     *
     * @param list the list of SoldDesktop objects
     */
    public void setDesktops(List<SoldDesktop> list) {
        desktops.clear();
        if (list != null) {
            desktops.addAll(list);
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return desktops.size();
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
        SoldDesktop dto = desktops.get(rowIndex);

        return switch (columnIndex) {
            case 0 ->
                dto.getClientFullName();
            case 1 ->
                dto.getPhone();
            case 2 ->
                dto.getEmail();
            case 3 ->
                dto.getEquipmentModel();
            case 4 ->
                dto.getEquipmentPrice();
            default ->
                null;
        };
    }
    
    /**
     * Returns the SoldDesktop at the specified row.
     *
     * @param rowIndex the row index
     * @return the SoldDesktop object
     */
    public SoldDesktop getDesktopAt(int rowIndex) {
        return desktops.get(rowIndex);
    }
}
