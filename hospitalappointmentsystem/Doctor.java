package Hospital;

public class Doctor {


	    private String name;
	    private String specialization;

	    public Doctor(String name, String specialization) {

	        this.name = name;
	        this.specialization = specialization;
	    }

	    public String getName() {
	        return name;
	    }

	    void displayDetails() {

	        System.out.println("\nDoctor Name: " + name);
	        System.out.println("Specialization: " + specialization);
	    }
	}


