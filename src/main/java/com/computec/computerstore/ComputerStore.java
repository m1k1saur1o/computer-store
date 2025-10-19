package com.computec.computerstore;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.view.MainFrame;
import java.sql.SQLException;
import javax.swing.SwingUtilities;

/**
 * Entry point for the Computer Store application.
 * Initializes the StoreManager and launches the main GUI frame.
 */
public class ComputerStore {
    
    /**
     * Main method that starts the application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StoreManager manager = new StoreManager();
            MainFrame mainFrame;
            try {
                mainFrame = new MainFrame(manager);
                mainFrame.setVisible(true);
            } catch (SQLException ex) {
                System.getLogger(ComputerStore.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
        });
    }
}
