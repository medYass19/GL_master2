import java.time.LocalDateTime;

public class Admin {
    private int id;
    private String name;
    private String username;
    private String password;

    public Admin(int id, String name,
                 String username, String password) {

        if (id <= 0)
            throw new IllegalArgumentException("Invalid admin ID");

        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");

        if (username == null || username.trim().isEmpty())
            throw new IllegalArgumentException("Username cannot be empty");

        if (password == null || password.isEmpty())
            throw new IllegalArgumentException("Password cannot be empty");

        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public Appointment scheduleAppointment(
            int appointmentId,
            Patient patient,
            LocalDateTime date,
            String reason) {

        return new Appointment(
            appointmentId, patient, date, reason);
    }

    public void cancelAppointment(Appointment appointment) {

        if (appointment == null)
            throw new IllegalArgumentException(
                "Appointment cannot be null");

        appointment.cancel();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }
}