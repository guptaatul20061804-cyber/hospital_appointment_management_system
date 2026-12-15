package Hospital;

public class Appointment {

	    private int appointmentId;
	    private Patient patient;
	    private Doctor doctor;
	    private String date;
	    private String time;

	    public Appointment(int appointmentId, Patient patient,
	                       Doctor doctor, String date, String time) {

	        this.appointmentId = appointmentId;
	        this.patient = patient;
	        this.doctor = doctor;
	        this.date = date;
	        this.time = time;
	    }

	    public int getAppointmentId() {
	        return appointmentId;
	    }

	    void displayAppointment() {

	        System.out.println("\nAppointment ID: " + appointmentId);
	        System.out.println("Patient Name: " + patient.getName());
	        System.out.println("Doctor Name: " + doctor.getName());
	        System.out.println("Date: " + date);
	        System.out.println("Time: " + time);
	    }
	}

