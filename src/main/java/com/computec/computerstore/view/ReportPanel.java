package com.computec.computerstore.view;

import com.computec.computerstore.dto.SalesSummary;
import com.computec.computerstore.dto.SoldDesktop;
import com.computec.computerstore.dto.SoldLaptop;
import com.computec.computerstore.manager.StoreManager;
import java.util.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SwingWorker;

/**
 * Displays various sales reports including sold desktops, sold laptops, and
 * sales summaries within a specified date range.
 */
public class ReportPanel extends javax.swing.JPanel {

    private final StoreManager manager;
    private final SoldDesktopTableModel desktopTableModel;
    private final SoldLaptopTableModel laptopTableModel;
    private final SalesSummaryTableModel salesSummaryModel;

    /**
     * Constructs a new ReportPanel linked to the given StoreManager.
     *
     * @param manager the store manager used for retrieving report data
     */
    public ReportPanel(StoreManager manager) {
        initComponents();
        this.manager = manager;
        this.desktopTableModel = new SoldDesktopTableModel();
        this.laptopTableModel = new SoldLaptopTableModel();
        this.salesSummaryModel = new SalesSummaryTableModel();
        JSpinner.DateEditor startEditor = new JSpinner.DateEditor(startDateSpinner, "yyyy-MM-dd");
        startDateSpinner.setEditor(startEditor);

        JSpinner.DateEditor endEditor = new JSpinner.DateEditor(endDateSpinner, "yyyy-MM-dd");
        endDateSpinner.setEditor(endEditor);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPanel = new javax.swing.JScrollPane();
        reportTable = new javax.swing.JTable();
        desktopBtn = new javax.swing.JButton();
        laptopBtn = new javax.swing.JButton();
        intervalBtn = new javax.swing.JButton();
        startDateSpinner = new javax.swing.JSpinner();
        endDateSpinner = new javax.swing.JSpinner();
        startLabel = new javax.swing.JLabel();
        endLabel = new javax.swing.JLabel();

        scrollPanel.setViewportView(reportTable);

        desktopBtn.setText("Sold Desktops");
        desktopBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                desktopBtnActionPerformed(evt);
            }
        });

        laptopBtn.setText("Sold Laptops");
        laptopBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                laptopBtnActionPerformed(evt);
            }
        });

        intervalBtn.setText("Sales by Interval");
        intervalBtn.setActionCommand("Sales by Interval");
        intervalBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                intervalBtnActionPerformed(evt);
            }
        });

        startDateSpinner.setModel(new javax.swing.SpinnerDateModel());

        endDateSpinner.setModel(new javax.swing.SpinnerDateModel());

        startLabel.setText("Start Date");

        endLabel.setText("End Date");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPanel)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(desktopBtn)
                        .addGap(18, 18, 18)
                        .addComponent(laptopBtn)
                        .addGap(153, 153, 153)
                        .addComponent(intervalBtn)
                        .addGap(18, 18, 18)
                        .addComponent(startLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(startDateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(endLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(endDateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 107, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(desktopBtn)
                    .addComponent(laptopBtn)
                    .addComponent(intervalBtn)
                    .addComponent(startDateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(endDateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(startLabel)
                    .addComponent(endLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Loads and displays the list of sold desktops in the table.
     *
     * @param evt the action event triggered by the "Sold Desktops" button
     */
    private void desktopBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_desktopBtnActionPerformed
        reportTable.setEnabled(false);

        SwingWorker<List<SoldDesktop>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<SoldDesktop> doInBackground() throws Exception {
                return manager.getSoldDesktops();
            }

            @Override
            protected void done() {
                try {
                    List<SoldDesktop> list = get();
                    desktopTableModel.setDesktops(list);
                    reportTable.setModel(desktopTableModel);
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            ReportPanel.this,
                            "Error loading sold desktops: " + ex.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } finally {
                    reportTable.setEnabled(true);
                }
            }
        };

        worker.execute();
    }//GEN-LAST:event_desktopBtnActionPerformed

    /**
     * Loads and displays the list of sold laptops in the table.
     *
     * @param evt the action event triggered by the "Sold Laptops" button
     */
    private void laptopBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_laptopBtnActionPerformed
        reportTable.setEnabled(false);

        SwingWorker<List<SoldLaptop>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<SoldLaptop> doInBackground() throws Exception {
                return manager.getSoldLaptops();
            }

            @Override
            protected void done() {
                try {
                    List<SoldLaptop> list = get();
                    laptopTableModel.setLaptops(list);
                    reportTable.setModel(laptopTableModel);
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            ReportPanel.this,
                            "Error loading sold laptops: " + ex.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } finally {
                    reportTable.setEnabled(true);
                }
            }
        };

        worker.execute();
    }//GEN-LAST:event_laptopBtnActionPerformed

    /**
     * Displays a sales summary for a specified date interval after validating
     * input dates.
     *
     * @param evt the action event triggered by the "Sales by Interval" button
     */
    private void intervalBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_intervalBtnActionPerformed
        Date startDate = (java.util.Date) startDateSpinner.getValue();
        Date endDate = (java.util.Date) endDateSpinner.getValue();

        LocalDate startLocalDate = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endLocalDate = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        if (startLocalDate.isAfter(endLocalDate)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Start date must be before or equal to end date.",
                    "Invalid Date Range",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        reportTable.setEnabled(false);

        SwingWorker<SalesSummary, Void> worker = new SwingWorker<>() {
            @Override
            protected SalesSummary doInBackground() throws Exception {
                return manager.getSalesSummaryByDate(startLocalDate, endLocalDate);
            }

            @Override
            protected void done() {
                try {
                    SalesSummary summary = get();
                    salesSummaryModel.setSummary(summary);
                    reportTable.setModel(salesSummaryModel);
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            ReportPanel.this,
                            "Error loading sales summary: " + ex.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } finally {
                    reportTable.setEnabled(true);
                }
            }
        };

        worker.execute();
    }//GEN-LAST:event_intervalBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton desktopBtn;
    private javax.swing.JSpinner endDateSpinner;
    private javax.swing.JLabel endLabel;
    private javax.swing.JButton intervalBtn;
    private javax.swing.JButton laptopBtn;
    private javax.swing.JTable reportTable;
    private javax.swing.JScrollPane scrollPanel;
    private javax.swing.JSpinner startDateSpinner;
    private javax.swing.JLabel startLabel;
    // End of variables declaration//GEN-END:variables
}
