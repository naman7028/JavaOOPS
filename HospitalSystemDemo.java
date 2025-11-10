class Patient {
    private String name;

    public Patient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Doctor {
    private String name;

    public Doctor(String name) {
        this.name = name;
    }

    // Communication method
    public void consult(Patient p) {
        System.out.println("Doctor " + this.name + " is consulting Patient " + p.getName());
    }

    public String getName() {
        return name;
    }
}

class Hospital {
    private String hospitalName;

    Doctor[] doctors;
    int doctorCount = 0;

    Patient[] patients;
    int patientCount = 0;

    public Hospital(String hospitalName, int maxDoctors, int maxPatients) {
        this.hospitalName = hospitalName;
        doctors = new Doctor[maxDoctors];
        patients = new Patient[maxPatients];
    }

    public void addDoctor(String name) {
        doctors[doctorCount++] = new Doctor(name);
    }

    public void addPatient(String name) {
        patients[patientCount++] = new Patient(name);
    }

    public void showDoctors() {
        System.out.println("\nDoctors in " + hospitalName + ":");
        for (int i = 0; i < doctorCount; i++) {
            System.out.println(" - " + doctors[i].getName());
        }
    }

    public void showPatients() {
        System.out.println("\nPatients in " + hospitalName + ":");
        for (int i = 0; i < patientCount; i++) {
            System.out.println(" - " + patients[i].getName());
        }
    }
}

public class HospitalSystemDemo {
    public static void main(String[] args) {

        // Create Hospital
        Hospital h = new Hospital("City Hospital", 5, 10);

        // Add Doctors
        h.addDoctor("Dr. Gupta");
        h.addDoctor("Dr. Sinha");

        // Add Patients
        h.addPatient("Ravi");
        h.addPatient("Meena");
        h.addPatient("Amit");

        // Display doctors & patients
        h.showDoctors();
        h.showPatients();

        System.out.println("\n--- Consultation Start ---");

        // Demonstrate many-to-many relationships
        // Doctor 1 sees Patient 1 and 2
        h.doctors[0].consult(h.patients[0]);  // Dr. Gupta – Ravi
        h.doctors[0].consult(h.patients[1]);  // Dr. Gupta – Meena

        // Doctor 2 sees Patient 2 and 3
        h.doctors[1].consult(h.patients[1]);  // Dr. Sinha – Meena
        h.doctors[1].consult(h.patients[2]);  // Dr. Sinha – Amit

        System.out.println("--- Consultation End ---");
    }
}
