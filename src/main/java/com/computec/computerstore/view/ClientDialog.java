package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.model.Client;
import com.computec.computerstore.util.validator.ClientValidator;
import javax.swing.JOptionPane;

/**
 * Dialog for adding, editing, or deleting clients.
 * Supports input validation and communicates with the StoreManager.
 */
public class ClientDialog extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ClientDialog.class.getName());
    private final Client client;
    private final StoreManager manager;
    
    /**
     * Constructor for creating a new client.
     * Hides delete and edit buttons.
     */
    public ClientDialog(java.awt.Frame parent, boolean modal, StoreManager manager) {
        super(parent, modal);
        initComponents();
        this.manager = manager;
        this.client = null;

        deleteBtn.setVisible(false);
        editBtn.setVisible(false);
    }
    
    /**
     * Constructor for editing an existing client.
     * Hides add button and populates fields with client data.
     */
    public ClientDialog(java.awt.Frame parent, boolean modal, StoreManager manager, Client client) {
        super(parent, modal);
        initComponents();
        this.manager = manager;
        this.client = client;
        addBtn.setVisible(false);
        rutTF.setText(client.getRut());
        nameTF.setText(client.getName());
        lastNameTF.setText(client.getLastName());
        emailTF.setText(client.getEmail());
        phoneTF.setText(client.getPhone());
        cityTF.setText(client.getCity());
        addressTF.setText(client.getAddress());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        rutLabel = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        lastNameLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        phoneLabel = new javax.swing.JLabel();
        cityLabel = new javax.swing.JLabel();
        addressLabel = new javax.swing.JLabel();
        rutTF = new javax.swing.JTextField();
        nameTF = new javax.swing.JTextField();
        lastNameTF = new javax.swing.JTextField();
        emailTF = new javax.swing.JTextField();
        phoneTF = new javax.swing.JTextField();
        cityTF = new javax.swing.JTextField();
        addressTF = new javax.swing.JTextField();
        addBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        rutLabel.setText("Rut");

        nameLabel.setText("Name");

        lastNameLabel.setText("Last name");

        emailLabel.setText("Email");

        phoneLabel.setText("Phone");

        cityLabel.setText("City");

        addressLabel.setText("Address");

        addBtn.setText("Add");
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });

        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        editBtn.setText("Edit");
        editBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lastNameLabel))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(rutLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(rutTF, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                                .addComponent(emailLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                                .addComponent(emailTF, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(phoneLabel)
                                    .addComponent(cityLabel)
                                    .addComponent(addressLabel))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                                        .addGap(1, 1, 1)
                                        .addComponent(phoneTF))
                                    .addComponent(cityTF, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(addressTF, javax.swing.GroupLayout.Alignment.TRAILING))))
                        .addGap(66, 66, 66)
                        .addComponent(nameLabel)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(nameTF, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                            .addComponent(lastNameTF))
                        .addGap(53, 53, 53))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                        .addComponent(editBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(deleteBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(addBtn)
                        .addGap(45, 45, 45))))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rutLabel)
                    .addComponent(nameLabel)
                    .addComponent(rutTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nameTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lastNameLabel)
                    .addComponent(lastNameTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(emailLabel)
                    .addComponent(emailTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(phoneLabel)
                    .addComponent(phoneTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cityLabel)
                    .addComponent(cityTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addressLabel)
                    .addComponent(addressTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addBtn)
                    .addComponent(deleteBtn)
                    .addComponent(editBtn))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    /**
     * Handles the "Add" button action.
     * Validates input, creates a new Client, and adds it through the StoreManager.
     */
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        String rut = rutTF.getText().trim();
        String name = nameTF.getText().trim();
        String lastName = lastNameTF.getText().trim();
        String email = emailTF.getText().trim();
        String phone = phoneTF.getText().trim();
        String city = cityTF.getText().trim();
        String address = addressTF.getText().trim();

        if (!ClientValidator.validateRut(rut)) {
            JOptionPane.showMessageDialog(this, "Invalid RUT format. Example: 11111111-1", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!ClientValidator.validateEmail(email)) {
            JOptionPane.showMessageDialog(this, "Invalid email format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!ClientValidator.validatePhone(phone)) {
            JOptionPane.showMessageDialog(this, "Invalid phone format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!ClientValidator.validateNotEmpty(name)
                || !ClientValidator.validateNotEmpty(lastName)
                || !ClientValidator.validateNotEmpty(city)
                || !ClientValidator.validateNotEmpty(address)) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Client newClient = new Client();
        newClient.setRut(rut);
        newClient.setName(name);
        newClient.setLastName(lastName);
        newClient.setEmail(email);
        newClient.setPhone(phone);
        newClient.setCity(city);
        newClient.setAddress(address);

        try {
            manager.addClient(newClient);
            JOptionPane.showMessageDialog(this, "Client added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding client: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_addBtnActionPerformed
    
    /**
     * Handles the "Edit" button action.
     * Validates input and updates the client via StoreManager.
     */
    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
        try {
            String rut = rutTF.getText().trim();
            String name = nameTF.getText().trim();
            String lastName = lastNameTF.getText().trim();
            String email = emailTF.getText().trim();
            String phone = phoneTF.getText().trim();
            String city = cityTF.getText().trim();
            String address = addressTF.getText().trim();

            if (!ClientValidator.validateRut(rut)) {
                JOptionPane.showMessageDialog(this, "Invalid RUT format. Example: 11111111-1", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!ClientValidator.validateEmail(email)) {
                JOptionPane.showMessageDialog(this, "Invalid email format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!ClientValidator.validatePhone(phone)) {
                JOptionPane.showMessageDialog(this, "Invalid phone format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!ClientValidator.validateNotEmpty(name)
                    || !ClientValidator.validateNotEmpty(lastName)
                    || !ClientValidator.validateNotEmpty(city)
                    || !ClientValidator.validateNotEmpty(address)) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            client.setRut(rut);
            client.setName(name);
            client.setLastName(lastName);
            client.setEmail(email);
            client.setPhone(phone);
            client.setCity(city);
            client.setAddress(address);

            manager.updateClient(client);

            JOptionPane.showMessageDialog(this, "Client updated successfully!");
            this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating client: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_editBtnActionPerformed
    
    /**
     * Handles the "Delete" button action.
     * Confirms deletion and attempts to delete the client via StoreManager.
     */
    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        if (client != null) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this client?");
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    manager.deleteClient(client.getId());
                    JOptionPane.showMessageDialog(this, "Client deleted successfully!");
                    this.dispose();
                } catch (RuntimeException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof java.sql.SQLIntegrityConstraintViolationException) {
                        JOptionPane.showMessageDialog(this,
                                "Cannot delete client because they have existing sales.",
                                "Deletion Error",
                                JOptionPane.WARNING_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "An unexpected error occurred: " + e.getMessage(),
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    }//GEN-LAST:event_deleteBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JLabel addressLabel;
    private javax.swing.JTextField addressTF;
    private javax.swing.JLabel cityLabel;
    private javax.swing.JTextField cityTF;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton editBtn;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTF;
    private javax.swing.JLabel lastNameLabel;
    private javax.swing.JTextField lastNameTF;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JTextField nameTF;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JTextField phoneTF;
    private javax.swing.JLabel rutLabel;
    private javax.swing.JTextField rutTF;
    // End of variables declaration//GEN-END:variables
}
