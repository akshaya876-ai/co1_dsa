import java.util.PriorityQueue;

class Patient {
    int patientId;
    String patientName;
    String disease;
    int priority;

    public Patient(int patientId, String patientName, String disease, int priority) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.disease = disease;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientId +
                ", Name: " + patientName +
                ", Disease: " + disease +
                ", Priority: " + priority;
    }
}

public class HospitalPatientManagement {

    PriorityQueue<Patient> patientQueue;

    public HospitalPatientManagement() {

        patientQueue = new PriorityQueue<>(
                (p1, p2) -> p2.priority - p1.priority
        );
    }

    public void addPatient(int id, String name, String disease, int priority) {

        Patient patient = new Patient(id, name, disease, priority);

        patientQueue.add(patient);

        System.out.println("Patient Added Successfully");
    }

    public void searchPatient(int id) {

        boolean found = false;

        for (Patient p : patientQueue) {

            if (p.patientId == id) {

                System.out.println("\nPatient Found:");
                System.out.println(p);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found");
        }
    }

    public void processPatient() {

        if (patientQueue.isEmpty()) {

            System.out.println("No Patients Available");
            return;
        }

        Patient patient = patientQueue.poll();

        System.out.println("\nPatient Treated:");
        System.out.println(patient);
    }

    public void displayPatients() {

        if (patientQueue.isEmpty()) {

            System.out.println("No Patient Records");
            return;
        }

        System.out.println("\nAll Patient Records:");

        for (Patient p : patientQueue) {

            System.out.println(p);
        }
    }

    public static void main(String[] args) {

        HospitalPatientManagement hospital =
                new HospitalPatientManagement();

        hospital.addPatient(101, "Rahul", "Fever", 2);
        hospital.addPatient(102, "Priya", "Accident", 9);
        hospital.addPatient(103, "Arjun", "Heart Attack", 10);
        hospital.addPatient(104, "Sneha", "Cold", 1);
        hospital.addPatient(105, "Kiran", "Fracture", 8);

        hospital.displayPatients();

        hospital.searchPatient(103);

        hospital.processPatient();

        hospital.displayPatients();
    }
}