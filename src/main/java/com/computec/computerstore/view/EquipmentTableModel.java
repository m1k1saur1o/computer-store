package com.computec.computerstore.view;

import com.computec.computerstore.model.Equipment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Table model for displaying equipment data in a JTable.
 * <p>
 * Supports displaying properties of both Desktop and Laptop equipment in a table format.
 */
public class EquipmentTableModel extends AbstractTableModel {
    
    /** Column names displayed in the table. */
    private final String[] columns = {"Brand", "Model", "Description", "CPU", "RAM", "Storage", "Price", "Stock"};
    /** Stores equipment data mapped by their unique ID for easy retrieval. */
    private LinkedHashMap<Integer, Equipment> equipmentMap = new LinkedHashMap<>();
    
    /**
     * Sets the equipment list for the table and refreshes it.
     *
     * @param equipmentList list of Equipment objects to display
     */
    public void setEquipment(List<Equipment> equipmentList) {
        equipmentMap.clear();
        for (Equipment e : equipmentList) {
            equipmentMap.put(e.getEquipId(), e);
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return equipmentMap.size();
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
        List<Equipment> list = new ArrayList<>(equipmentMap.values());
        Equipment e = list.get(rowIndex);

        return switch (columnIndex) {
            case 0 ->
                e.getBrand();
            case 1 ->
                e.getModel();
            case 2 ->
                e.getDescription();
            case 3 ->
                e.getCpu();
            case 4 ->
                e.getRamGb();
            case 5 ->
                e.getStorageMb();
            case 6 ->
                e.getPrice();
            case 7 ->
                e.getStockQuantity();
            default ->
                null;
        };
    }
    
    /**
     * Returns the Equipment object at the specified row.
     *
     * @param rowIndex row index in the table
     * @return Equipment at the specified row
     */
    public Equipment getEquipmentAt(int rowIndex) {
        return new ArrayList<>(equipmentMap.values()).get(rowIndex);
    }
    
    /**
     * Returns the ID of the equipment at the specified row.
     *
     * @param rowIndex row index in the table
     * @return equipment ID
     */
    public int getEquipmentIdAt(int rowIndex) {
        return getEquipmentAt(rowIndex).getEquipId();
    }
}
