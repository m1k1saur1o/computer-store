package com.computec.computerstore.view;

import com.computec.computerstore.dto.SalesSummary;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Table model for displaying a summary of sales.
 * Shows total sales, revenue, desktops, and laptops.
 */
public class SalesSummaryTableModel extends AbstractTableModel {

    private final String[] columns = {"Total Sales", "Total Revenue", "Total Desktops", "Total Laptops"};
    private final List<SalesSummary> summaries = new ArrayList<>();
    
    /**
     * Sets the sales summary for the table.
     *
     * @param summary the summary to display
     */
    public void setSummary(SalesSummary summary) {
        summaries.clear();
        if (summary != null) {
            summaries.add(summary);
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return summaries.size();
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
        SalesSummary summary = summaries.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> summary.getTotalSales();
            case 1 -> summary.getTotalRevenue();
            case 2 -> summary.getTotalDesktops();
            case 3 -> summary.getTotalLaptops();
            default -> null;
        };
    }
    
    /**
     * Returns the current sales summary, or null if none.
     *
     * @return the SalesSummary object or null
     */
    public SalesSummary getSummary() {
        return summaries.isEmpty() ? null : summaries.get(0);
    }
}

