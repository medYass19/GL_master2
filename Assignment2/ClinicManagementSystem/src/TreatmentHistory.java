import java.time.LocalDate;

public class TreatmentHistory {

    private int id;
    private Patient patient;
    private Appointment appointment;
    private String treatmentDescription;
    private String notes;
    private LocalDate treatmentDate;

    public TreatmentHistory(int id, Patient patient,
                            Appointment appointment,
                            String treatmentDescription,
                            String notes,
                            LocalDate treatmentDate) {

        if (id <= 0)
            throw new IllegalArgumentException("Invalid treatment ID");

        if (patient == null)
            throw new IllegalArgumentException("Patient cannot be null");

        if (appointment == null)
            throw new IllegalArgumentException("Appointment cannot be null");

        if (appointment.getPatient() != patient)
            throw new IllegalArgumentException(
                "Appointment does not belong to this patient");

        if (appointment.getStatus() != Appointment.Status.COMPLETED)
            throw new IllegalArgumentException(
                "Appointment must be completed");

        if (treatmentDescription == null ||
            treatmentDescription.trim().isEmpty())
            throw new IllegalArgumentException(
                "Treatment description cannot be empty");

        if (treatmentDate == null)
            throw new IllegalArgumentException(
                "Treatment date cannot be null");

        this.id = id;
        this.patient = patient;
        this.appointment = appointment;
        this.treatmentDescription = treatmentDescription;
        this.notes = notes;
        this.treatmentDate = treatmentDate;
    }

    public String getTreatmentSummary() {

        return "Patient: " + patient.getName()
             + " | Treatment: " + treatmentDescription
             + " | Date: " + treatmentDate;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public String getTreatmentDescription() {
        return treatmentDescription;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDate getTreatmentDate() {
        return treatmentDate;
    }
}