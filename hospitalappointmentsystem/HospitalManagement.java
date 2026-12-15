package Hospital;
import java.util.ArrayList;


import java.util.Scanner;


public class HospitalManagement {
	Scanner sc = new Scanner(System.in);

	    ArrayList<Patient> patients = new ArrayList<>();
	    ArrayList<Appointment> appointments = new ArrayList<>();

	    int patientId = 1;
	    int appointmentId = 1;

	    // Add Patient
	    void addPatient() {

	        System.out.print("Enter Patient Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Age: ");
	        int age = Integer.parseInt(sc.nextLine());

	        System.out.print("Enter Gender: ");
	        String gender = sc.nextLine();

	        System.out.print("Enter Contact: ");
	        String contact = sc.nextLine();

	        Patient p = new Patient(
	            patientId++, name, age, gender, contact
	        );

	        patients.add(p);

	        System.out.println("Patient Added Successfully!");
	    }

	    // View Patients
	    void viewPatients() {

	        if (patients.isEmpty()) {
	            System.out.println("No Patients Found!");
	            return;
	        }

	        for (Patient p : patients) {
	            p.displayDetails();
	        }
	    }

	    // Book Appointment
	    void bookAppointment() {

	        if (patients.isEmpty()) {
	            System.out.println("Please Add Patient First!");
	            return;
	        }

	        System.out.print("Enter Patient ID: ");
	        int id = Integer.parseInt(sc.nextLine());

	        Patient p = null;

	        for (Patient patient : patients) {

	            if (patient.getPatientId() == id) {
	                p = patient;
	                break;
	            }
	        }

	        if (p == null) {
	            System.out.println("Patient Not Found!");
	            return;
	        }

	        System.out.print("Enter Doctor Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Specialization: ");
	        String specialization = sc.nextLine();

	        System.out.print("Enter Appointment Date: ");
	        String date = sc.nextLine();

	        System.out.print("Enter Appointment Time: ");
	        String time = sc.nextLine();

	        Doctor d = new Doctor(name, specialization);

	        Appointment a = new Appointment(
	            appointmentId++, p, d, date, time
	        );

	        appointments.add(a);

	        System.out.println("Appointment Booked Successfully!");
	    }

	    // View Appointments
	    void viewAppointments() {

	        if (appointments.isEmpty()) {
	            System.out.println("No Appointments Found!");
	            return;
	        }

	        for (Appointment a : appointments) {
	            a.displayAppointment();
	        }
	    }

	    // Cancel Appointment
	    void cancelAppointment() {

	        if (appointments.isEmpty()) {
	            System.out.println("No Appointments Found!");
	            return;
	        }

	        System.out.print("Enter Appointment ID: ");
	        int id = Integer.parseInt(sc.nextLine());

	        for (Appointment a : appointments) {

	            if (a.getAppointmentId() == id) {

	                appointments.remove(a);

	                System.out.println("Appointment Cancelled Successfully!");
	                return;
	            }
	        }

	        System.out.println("Appointment Not Found!");
	    }
	}


