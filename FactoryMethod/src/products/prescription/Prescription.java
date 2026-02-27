package pharmacy.products.prescription;

import pharmacy.products.medicine.Medicine;

public interface Prescription {
    void printPrescription(String patientName, String doctorName, Medicine medicine);
}
