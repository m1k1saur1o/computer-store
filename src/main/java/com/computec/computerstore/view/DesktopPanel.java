package com.computec.computerstore.view;

import com.computec.computerstore.model.Desktop;
import java.math.BigDecimal;

/**
 * A Swing panel that provides a form for viewing and editing Desktop computer details.
 * <p>
 * This panel contains fields for the Desktop's brand, model, description, CPU, storage,
 * RAM, PSU wattage, motherboard form factor, price, and stock quantity. It allows
 * creating a Desktop object from the current field values or populating the fields
 * from an existing Desktop object.
 * </p>
 */
public class DesktopPanel extends javax.swing.JPanel {
    
    /**
     * Constructs a new DesktopPanel with initialized Swing components.
     */
    public DesktopPanel() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        brandLabel = new javax.swing.JLabel();
        modelLabel = new javax.swing.JLabel();
        descriptionLabel = new javax.swing.JLabel();
        cpuLabel = new javax.swing.JLabel();
        storageLabel = new javax.swing.JLabel();
        ramLabel = new javax.swing.JLabel();
        stockLabel = new javax.swing.JLabel();
        priceLabel = new javax.swing.JLabel();
        psuLabel = new javax.swing.JLabel();
        mbLabel = new javax.swing.JLabel();
        brandTF = new javax.swing.JTextField();
        modelTF = new javax.swing.JTextField();
        cpuTF = new javax.swing.JTextField();
        mbTF = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        descriptionTF = new javax.swing.JTextArea();
        storageTF = new javax.swing.JTextField();
        ramTF = new javax.swing.JTextField();
        psuTF = new javax.swing.JTextField();
        priceTF = new javax.swing.JTextField();
        stockTF = new javax.swing.JTextField();

        brandLabel.setText("Brand");

        modelLabel.setText("Model");

        descriptionLabel.setText("Description");

        cpuLabel.setText("Cpu");

        storageLabel.setText("Storage (MB)");

        ramLabel.setText("Ram (GB)");

        stockLabel.setText("Stock");

        priceLabel.setText("Price");

        psuLabel.setText("PSU watts");

        mbLabel.setText("Motherboard From");

        brandTF.setToolTipText("");

        descriptionTF.setColumns(20);
        descriptionTF.setRows(5);
        jScrollPane1.setViewportView(descriptionTF);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(brandLabel)
                            .addComponent(modelLabel)
                            .addComponent(cpuLabel)
                            .addComponent(storageLabel)
                            .addComponent(ramLabel)
                            .addComponent(psuLabel))
                        .addGap(43, 43, 43))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(mbLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(brandTF, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(modelTF)
                            .addComponent(cpuTF)
                            .addComponent(mbTF, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(storageTF)
                            .addComponent(ramTF))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(descriptionLabel))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(51, 51, 51)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(stockLabel)
                                    .addComponent(priceLabel))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(stockTF, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                .addComponent(priceTF, javax.swing.GroupLayout.Alignment.LEADING))))
                    .addComponent(psuTF, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(brandLabel)
                            .addComponent(descriptionLabel)
                            .addComponent(brandTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(modelLabel)
                            .addComponent(modelTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cpuLabel)
                            .addComponent(cpuTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(storageLabel)
                            .addComponent(storageTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ramLabel)
                            .addComponent(ramTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(psuLabel))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(psuTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mbLabel)
                            .addComponent(mbTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(priceLabel)
                            .addComponent(priceTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(stockLabel)
                    .addComponent(stockTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private int parseIntOrZero(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    /**
     * Attempts to parse the given string as an integer.
     * Returns 0 if parsing fails.
     *
     * @param text the string to parse
     * @return the parsed integer, or 0 if parsing fails
     */
    private BigDecimal parseBigDecimalOrZero(String text) {
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }
    
    /**
     * Reads the values from the input fields and returns a Desktop object with the
     * corresponding data.
     * <p>
     * Numeric fields (storage, RAM, PSU, stock) and price are parsed; invalid or empty
     * inputs default to zero.
     * </p>
     *
     * @return a Desktop object containing the data entered in the form fields
     */
    public Desktop getDesktopFromFields() {
        Desktop d = new Desktop();
        d.setBrand(brandTF.getText());
        d.setModel(modelTF.getText());
        d.setDescription(descriptionTF.getText());
        d.setCpu(cpuTF.getText());

        d.setStorageMb(parseIntOrZero(storageTF.getText()));
        d.setRamGb(parseIntOrZero(ramTF.getText()));
        d.setPrice(parseBigDecimalOrZero(priceTF.getText()));
        d.setStockQuantity(parseIntOrZero(stockTF.getText()));
        d.setPsuWatts(parseIntOrZero(psuTF.getText()));
        d.setMotherboardForm(mbTF.getText());

        return d;
    }
    
    /**
     * Populates the input fields with the data from the specified Desktop object.
     * <p>
     * If the Desktop object is {@code null}, the method does nothing. Null values
     * for individual fields are converted to empty strings or zero.
     * </p>
     *
     * @param desktop the Desktop object whose data will be displayed in the fields
     */
    public void populateFields(Desktop desktop) {
        if (desktop == null) {
            return;
        }

        brandTF.setText(desktop.getBrand() != null ? desktop.getBrand() : "");
        modelTF.setText(desktop.getModel() != null ? desktop.getModel() : "");
        descriptionTF.setText(desktop.getDescription() != null ? desktop.getDescription() : "");
        cpuTF.setText(desktop.getCpu() != null ? desktop.getCpu() : "");

        storageTF.setText(String.valueOf(desktop.getStorageMb()));
        ramTF.setText(String.valueOf(desktop.getRamGb()));
        priceTF.setText(desktop.getPrice() != null ? desktop.getPrice().toString() : "0.0");
        stockTF.setText(String.valueOf(desktop.getStockQuantity()));

        psuTF.setText(String.valueOf(desktop.getPsuWatts()));
        mbTF.setText(desktop.getMotherboardForm() != null ? desktop.getMotherboardForm() : "");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel brandLabel;
    private javax.swing.JTextField brandTF;
    private javax.swing.JLabel cpuLabel;
    private javax.swing.JTextField cpuTF;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JTextArea descriptionTF;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel mbLabel;
    private javax.swing.JTextField mbTF;
    private javax.swing.JLabel modelLabel;
    private javax.swing.JTextField modelTF;
    private javax.swing.JLabel priceLabel;
    private javax.swing.JTextField priceTF;
    private javax.swing.JLabel psuLabel;
    private javax.swing.JTextField psuTF;
    private javax.swing.JLabel ramLabel;
    private javax.swing.JTextField ramTF;
    private javax.swing.JLabel stockLabel;
    private javax.swing.JTextField stockTF;
    private javax.swing.JLabel storageLabel;
    private javax.swing.JTextField storageTF;
    // End of variables declaration//GEN-END:variables
}
