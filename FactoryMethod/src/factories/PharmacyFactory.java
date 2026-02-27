package pharmacy.factories;

import pharmacy.products.medicine.Medicine;
import pharmacy.products.payment.Payment;
import pharmacy.products.prescription.Prescription;

public interface PharmacyFactory {
    Medicine createMedicine();
    Prescription createPrescription();
    Payment createPayment();
}
