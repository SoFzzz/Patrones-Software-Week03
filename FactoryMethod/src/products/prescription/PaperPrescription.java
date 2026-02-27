package pharmacy.products.prescription;

import pharmacy.products.medicine.Medicine;

public class PaperPrescription implements Prescription {
    @Override
    public void printPrescription(String patientName, String doctorName, Medicine medicine) {
        System.out.println("=========================================");
        System.out.println("          PHARMACY PRESCRIPTION          ");
        System.out.println("=========================================");
        System.out.println("Patient: " + patientName);
        System.out.println("Doctor:  " + doctorName);
        System.out.println("Medicine: " + medicine.getName());
        System.out.println("-----------------------------------------");
        System.out.println("Doctor's Signature: _____________________");
        System.out.println("=========================================");
    }
    
    // Alternative method returning string to allow GUI integration instead of just console output
    public String generatePrescriptionText(String patientName, String doctorName, Medicine medicine) {
        return "=========================================\n" +
               "          PHARMACY PRESCRIPTION          \n" +
               "=========================================\n" +
               "Patient: " + patientName + "\n" +
               "Doctor:  " + doctorName + "\n" +
               "Medicine: " + medicine.getName() + "\n" +
               "-----------------------------------------\n" +
               "Doctor's Signature: _____________________\n" +
               "=========================================\n";
    }
}
