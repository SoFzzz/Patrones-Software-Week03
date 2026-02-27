package pharmacy.factories;

import pharmacy.products.medicine.Medicine;
import pharmacy.products.medicine.PhysicalMedicine;
import pharmacy.products.payment.CashPayment;
import pharmacy.products.payment.Payment;
import pharmacy.products.prescription.PaperPrescription;
import pharmacy.products.prescription.Prescription;

public class PhysicalPharmacyFactory implements PharmacyFactory {
    @Override
    public Medicine createMedicine() {
        return new PhysicalMedicine();
    }

    @Override
    public Prescription createPrescription() {
        return new PaperPrescription();
    }

    @Override
    public Payment createPayment() {
        return new CashPayment();
    }
}
