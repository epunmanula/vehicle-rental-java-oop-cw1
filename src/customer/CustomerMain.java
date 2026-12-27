package customer;

import shared.DataStorage;
import shared.StorageException;
import shared.StorageFactory;
import shared.Theme;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;


public class CustomerMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Theme.install();
                try {
                    DataStorage storage = StorageFactory.open("db-customer.properties");
                    new CustomerGUI(new BookingManager(storage)).setVisible(true);
                } catch (StorageException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Cannot start", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
