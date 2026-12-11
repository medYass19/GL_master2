import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // Create an administrator
        Admin admin = new Admin(
            1, "Ahmed Benali", "admin", "admin123"
        );

        // Register a patient
        Patient patient = new Patient(
            "P001",
            "Mohamed Ali",
            "Constantine",
            "0550123456",
            "mohamed@gmail.com",
            "15/05/2000"
        );

        // Schedule an appointment
        Appointment appointment = admin.scheduleAppointment(
            101,
            patient,
            LocalDateTime.of(2026, 12, 15, 10, 30),
            "General consultation"
        );

        System.out.println("Appointment created successfully!");
        System.out.println("Patient: " + patient.getName());
        System.out.println("Date: " + appointment.getDate());
        System.out.println("Status: " + appointment.getStatus());

        // Complete the appointment
        appointment.complete();

        // Record treatment history
        TreatmentHistory treatment = new TreatmentHistory(
            201,
            patient,
            appointment,
            "Medical consultation",
            "Patient is in good condition",
            LocalDate.now()
        );

        System.out.println("\nTreatment History:");
        System.out.println(treatment.getTreatmentSummary());
    }
}