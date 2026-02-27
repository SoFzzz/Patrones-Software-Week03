package pharmacy;

import pharmacy.factories.PharmacyFactory;
import pharmacy.factories.PhysicalPharmacyFactory;
import pharmacy.gui.PharmacyGUI;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Here we choose which concrete factory to use.
        // If we decided to have an OnlinePharmacyFactory later, we would just change this line.
        PharmacyFactory factory = new PhysicalPharmacyFactory();

        System.out.println("Starting Pharmacy System with: " + factory.getClass().getSimpleName());

        // Run GUI
        SwingUtilities.invokeLater(() -> {
            PharmacyGUI application = new PharmacyGUI(factory);
            application.setVisible(true);
        });
    }
}
