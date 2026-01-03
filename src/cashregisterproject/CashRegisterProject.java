package cashregisterproject;

import cashregisterproject.ui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Main entry point for the Fish & Chips Tuck Shop application.
 * 
 * @author TITUS_M (Refactored by Senior Dev)
 */
public class CashRegisterProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Set Look and Feel to System standard for better aesthetics
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        // Launch Application
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
