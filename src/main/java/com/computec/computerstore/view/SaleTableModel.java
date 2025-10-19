package com.computec.computerstore.view;

import com.computec.computerstore.model.Sale;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Table model for displaying sales in a JTable.
 * Stores sales in insertion order and provides access by row index.
 */
public class SaleTableModel extends AbstractTableModel {

    private final String[] columns = {"Sale ID", "Client ID" , "Product ID", "Sale Date", "Total Amount"};
    private LinkedHashMap<Integer, Sale> saleMap = new LinkedHashMap<>();
    
    /**
     * Sets the sales data for the table.
     *
     * @param saleList list of sales to display
     */
    public void setSales(List<Sale> saleList) {
        saleMap.clear();
        for (Sale s : saleList) {
            saleMap.put(s.getId(), s);
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return saleMap.size();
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
        List<Sale> list = new ArrayList<>(saleMap.values());
        Sale s = list.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> s.getId();
            case 1 -> s.getClientId();
            case 2 -> s.getProductId();
            case 3 -> s.getSaleDate();
            case 4 -> s.getTotalAmount();
            default -> null;
        };
    }
    
    /**
     * Returns the sale at the given row.
     *
     * @param rowIndex row index
     * @return the Sale object
     */
    public Sale getSaleAt(int rowIndex) {
        return new ArrayList<>(saleMap.values()).get(rowIndex);
    }
    
    /**
     * Returns the sale ID at the given row.
     *
     * @param rowIndex row index
     * @return the sale ID
     */
    public int getSaleIdAt(int rowIndex) {
        return getSaleAt(rowIndex).getId();
    }
}
