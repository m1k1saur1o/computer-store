package com.computec.computerstore.view;

import com.computec.computerstore.model.Laptop;
import java.math.BigDecimal;

/**
 * Panel for entering and displaying Laptop information. Provides methods to
 * populate fields from a Laptop object and retrieve a Laptop object from the
 * entered data.
 */
public class LaptopPanel extends javax.swing.JPanel {

    /**
     * Constructs a new LaptopPanel and initializes the UI components.
     */
    public LaptopPanel() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        brandLabel = new javax.swing.JLabel();
        modelLabel = new javax.swing.JLabel();
        cpuLabel = new javax.swing.JLabel();
        storagelabel = new javax.swing.JLabel();
        ramLabel = new javax.swing.JLabel();
        screenLabel = new javax.swing.JLabel();
        usbLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        descriptionLabel = new javax.swing.JLabel();
        priceLabel = new javax.swing.JLabel();
        stockLabel = new javax.swing.JLabel();
        brandTF = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        descriptionTF = new javax.swing.JTextArea();
        modelTF = new javax.swing.JTextField();
        cpuTF = new javax.swing.JTextField();
        touchCB = new javax.swing.JCheckBox();
        storageTF = new javax.swing.JTextField();
        ramTF = new javax.swing.JTextField();
        screenTF = new javax.swing.JTextField();
        usbTF = new javax.swing.JTextField();
        priceTF = new javax.swing.JTextField();
        stockTF = new javax.swing.JTextField();

        brandLabel.setText("Brand");

        modelLabel.setText("Model");

        cpuLabel.setText("Cpu");

        storagelabel.setText("Storage (MB)");

        ramLabel.setText("Ram (GB)");

        screenLabel.setText("Screen Size (in)");

        usbLabel.setText("Usb Ports");

        jLabel1.setText("Touch Screen");

        descriptionLabel.setText("Description");

        priceLabel.setText("Price");

        stockLabel.setText("Stock");

        descriptionTF.setColumns(20);
        descriptionTF.setRows(5);
        jScrollPane1.setViewportView(descriptionTF);

        screenTF.setToolTipText("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(touchCB))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(brandLabel)
                            .addComponent(modelLabel)
                            .addComponent(cpuLabel))
                        .addGap(44, 44, 44)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(brandTF)
                            .addComponent(modelTF)
                            .addComponent(cpuTF, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(storagelabel)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(ramLabel)
                                        .addGap(25, 25, 25)))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(screenLabel)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(usbLabel)
                                .addGap(35, 35, 35)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(storageTF)
                            .addComponent(ramTF)
                            .addComponent(screenTF)
                            .addComponent(usbTF, javax.swing.GroupLayout.DEFAULT_SIZE, 203, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(priceLabel)
                            .addComponent(stockLabel))
                        .addGap(37, 37, 37)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(stockTF, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(priceTF, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(descriptionLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(brandLabel)
                            .addComponent(brandTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(descriptionLabel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(modelLabel)
                            .addComponent(modelTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cpuLabel)
                            .addComponent(cpuTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(storagelabel)
                            .addComponent(storageTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ramLabel)
                            .addComponent(ramTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(screenLabel)
                            .addComponent(screenTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(usbLabel)
                            .addComponent(usbTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(priceLabel)
                            .addComponent(priceTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(3, 3, 3)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(stockLabel)
                            .addComponent(stockTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(touchCB))))
                .addContainerGap(18, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Reads the current input fields and returns a Laptop object. Numeric
     * fields are safely parsed, defaulting to zero on invalid input.
     *
     * @return a Laptop object populated with current field values
     */
    public Laptop getLaptopFromFields() {
        Laptop l = new Laptop();
        l.setBrand(brandTF.getText());
        l.setModel(modelTF.getText());
        l.setDescription(descriptionTF.getText());
        l.setCpu(cpuTF.getText());

        l.setStorageMb(parseIntOrZero(storageTF.getText()));
        l.setRamGb(parseIntOrZero(ramTF.getText()));
        l.setPrice(parseBigDecimalOrZero(priceTF.getText()));
        l.setStockQuantity(parseIntOrZero(stockTF.getText()));
        l.setScreenSize(parseBigDecimalOrZero(screenTF.getText()));
        l.setTouchScreen(touchCB.isSelected());
        l.setUsbPort(parseIntOrZero(usbTF.getText()));

        return l;
    }

    /**
     * Parses a string into an integer. Returns 0 if parsing fails.
     *
     * @param text the string to parse
     * @return the parsed integer, or 0 if invalid
     */
    private int parseIntOrZero(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Parses a string into a BigDecimal. Returns BigDecimal.ZERO if parsing
     * fails.
     *
     * @param text the string to parse
     * @return the parsed BigDecimal, or 0 if invalid
     */
    private BigDecimal parseBigDecimalOrZero(String text) {
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }

    /**
     * Populates the input fields with values from the given Laptop. Handles
     * null values safely.
     *
     * @param laptop the Laptop object to populate fields from
     */
    public void populateFields(Laptop laptop) {
        if (laptop == null) {
            return;
        }

        brandTF.setText(laptop.getBrand() != null ? laptop.getBrand() : "");
        modelTF.setText(laptop.getModel() != null ? laptop.getModel() : "");
        descriptionTF.setText(laptop.getDescription() != null ? laptop.getDescription() : "");
        cpuTF.setText(laptop.getCpu() != null ? laptop.getCpu() : "");

        storageTF.setText(String.valueOf(laptop.getStorageMb()));
        ramTF.setText(String.valueOf(laptop.getRamGb()));
        priceTF.setText(laptop.getPrice() != null ? laptop.getPrice().toString() : "0.0");
        stockTF.setText(String.valueOf(laptop.getStockQuantity()));

        screenTF.setText(laptop.getScreenSize() != null ? laptop.getScreenSize().toString() : "0.0");
        touchCB.setSelected(laptop.isTouchScreen());
        usbTF.setText(String.valueOf(laptop.getUsbPort()));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel brandLabel;
    private javax.swing.JTextField brandTF;
    private javax.swing.JLabel cpuLabel;
    private javax.swing.JTextField cpuTF;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JTextArea descriptionTF;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel modelLabel;
    private javax.swing.JTextField modelTF;
    private javax.swing.JLabel priceLabel;
    private javax.swing.JTextField priceTF;
    private javax.swing.JLabel ramLabel;
    private javax.swing.JTextField ramTF;
    private javax.swing.JLabel screenLabel;
    private javax.swing.JTextField screenTF;
    private javax.swing.JLabel stockLabel;
    private javax.swing.JTextField stockTF;
    private javax.swing.JTextField storageTF;
    private javax.swing.JLabel storagelabel;
    private javax.swing.JCheckBox touchCB;
    private javax.swing.JLabel usbLabel;
    private javax.swing.JTextField usbTF;
    // End of variables declaration//GEN-END:variables
}
