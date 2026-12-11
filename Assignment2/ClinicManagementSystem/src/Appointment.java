import java.time.LocalDateTime;

public class Appointment {

    public enum Status {
        SCHEDULED,
        CANCELLED,
        COMPLETED
    }

    private int id;
    private Patient patient;
    private LocalDateTime date;
    private String reason;
    private Status status;

    public Appointment(int id, Patient patient,
                       LocalDateTime date, String reason) {

        if (id <= 0)
            throw new IllegalArgumentException("Invalid appointment ID");

        if (patient == null)
            throw new IllegalArgumentException("Patient cannot be null");

        if (date == null)
            throw new IllegalArgumentException("Date cannot be null");

        if (reason == null || reason.trim().isEmpty())
            throw new IllegalArgumentException("Reason cannot be empty");

        this.id = id;
        this.patient = patient;
        this.date = date;
        this.reason = reason;
        this.status = Status.SCHEDULED;
    }

    public void cancel() {

        if (status != Status.SCHEDULED)
            throw new IllegalStateException(
                "Only scheduled appointments can be cancelled");

        status = Status.CANCELLED;
    }

    public void complete() {

        if (status != Status.SCHEDULED)
            throw new IllegalStateException(
                "Only scheduled appointments can be completed");

        status = Status.COMPLETED;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getReason() {
        return reason;
    }

    public Status getStatus() {
        return status;
    }
}