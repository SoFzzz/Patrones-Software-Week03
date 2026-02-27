package pharmacy.gui;

import pharmacy.factories.PharmacyFactory;
import pharmacy.products.medicine.Medicine;
import pharmacy.products.payment.CashPayment;
import pharmacy.products.payment.Payment;
import pharmacy.products.prescription.PaperPrescription;
import pharmacy.products.prescription.Prescription;

import javax.swing.*;
import java.awt.*;

public class PharmacyGUI extends JFrame {
    private PharmacyFactory factory;

    // Abstract Factory Products
    private Medicine currentMedicine;
    private Prescription currentPrescription;
    private Payment currentPayment;

    // GUI Components
    private JTextArea displayArea;
    private JTextField patientNameField;
    private JTextField doctorNameField;

    public PharmacyGUI(PharmacyFactory factory) {
        this.factory = factory;

        // Initialize products using the Factory
        this.currentMedicine = factory.createMedicine();
        this.currentPrescription = factory.createPrescription();
        this.currentPayment = factory.createPayment();

        setupUI();
    }

    private void setupUI() {
        setTitle("Pharmacy System (Abstract Factory Pattern)");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel: Actions
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(4, 2, 5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topPanel.add(new JLabel("Patient Name:"));
        patientNameField = new JTextField();
        topPanel.add(patientNameField);

        topPanel.add(new JLabel("Doctor Name:"));
        doctorNameField = new JTextField();
        topPanel.add(doctorNameField);

        JButton viewMedicineBtn = new JButton("View Medicine Info");
        JButton printPrescriptionBtn = new JButton("Generate Prescription");
        JButton payBtn = new JButton("Process Cash Payment");
        JButton clearBtn = new JButton("Clear Console");

        topPanel.add(viewMedicineBtn);
        topPanel.add(printPrescriptionBtn);
        topPanel.add(payBtn);
        topPanel.add(clearBtn);

        add(topPanel, BorderLayout.NORTH);

        // Center Panel: Display
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Console Output"));

        add(scrollPane, BorderLayout.CENTER);

        // Action Listeners
        viewMedicineBtn.addActionListener(e -> {
            displayArea.append(">> Fetching Medicine Details...\n");
            displayArea.append(currentMedicine.toString() + "\n\n");
        });

        printPrescriptionBtn.addActionListener(e -> {
            String patient = patientNameField.getText().trim();
            String doctor = doctorNameField.getText().trim();

            if (patient.isEmpty() || doctor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Patient and Doctor names.", "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            displayArea.append(">> Generating Prescription...\n");

            // Check if it's the paper prescription to use our graphical output method
            if (currentPrescription instanceof PaperPrescription) {
                PaperPrescription paper = (PaperPrescription) currentPrescription;
                displayArea.append(paper.generatePrescriptionText(patient, doctor, currentMedicine) + "\n");
            } else {
                // Fallback to console print if not paper
                currentPrescription.printPrescription(patient, doctor, currentMedicine);
                displayArea.append("Prescription printed to standard output.\n\n");
            }
        });

        payBtn.addActionListener(e -> {
            displayArea.append(">> Processing Payment...\n");
            double amount = currentMedicine.getPrice();

            if (currentPayment instanceof CashPayment) {
                CashPayment cash = (CashPayment) currentPayment;
                displayArea.append(cash.getPaymentConfirmation(amount) + "\n\n");
            } else {
                currentPayment.processPayment(amount);
                displayArea.append("Payment processed via standard output.\n\n");
            }
        });

        clearBtn.addActionListener(e -> displayArea.setText(""));
    }
}
