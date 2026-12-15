package Hospital;

public class HospitalMain {


	    public static void main(String[] args) {

	        HospitalManagement hm = new HospitalManagement();

	        int choice;

	        do {

	            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
	            System.out.println("1. Add Patient");
	            System.out.println("2. View Patients");
	            System.out.println("3. Book Appointment");
	            System.out.println("4. View Appointments");
	            System.out.println("5. Cancel Appointment");
	            System.out.println("6. Exit");

	            System.out.print("Enter Your Choice: ");

	            choice = Integer.parseInt(hm.sc.nextLine());

	            switch (choice) {

	                case 1:
	                    hm.addPatient();
	                    break;

	                case 2:
	                    hm.viewPatients();
	                    break;

	                case 3:
	                    hm.bookAppointment();
	                    break;

	                case 4:
	                    hm.viewAppointments();
	                    break;

	                case 5:
	                    hm.cancelAppointment();
	                    break;

	                case 6:
	                    System.out.println("Thank You!");
	                    System.out.println("Hospital System Closed.");
	                    break;

	                default:
	                    System.out.println("Invalid Choice!");
	            }

	        } while (choice != 6);
	    }
	}
	


